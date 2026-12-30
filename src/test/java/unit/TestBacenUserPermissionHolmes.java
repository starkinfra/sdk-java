package unit;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.starkcore.error.InputErrors;
import com.starkinfra.BacenUserPermissionHolmes;
import com.starkinfra.User;
import com.starkinfra.utils.Generator;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;


// Runs against FakeApi: no real network, no environment variables.
public class TestBacenUserPermissionHolmes {

    private static final String slug = "bacen-user-permission-holmes";
    private static final String entityId = "5203062548709376";
    private static final String logId = "5718398139318272";

    private User user;
    private FakeApi api;

    @Before
    public void setUp() throws Exception {
        user = FakeApi.exampleUser();
        api = FakeApi.start(FakeApi.Reply.ok("{}"));
    }

    @After
    public void tearDown() throws Exception {
        api.close();
    }

    @Test
    public void testCreateSendsTheEnvelopeAndParsesTheReply() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "POST /v2/bacen-user-permission-holmes")));
        BacenUserPermissionHolmes input = new BacenUserPermissionHolmes(
            "012.345.678-90", new String[] {"check-1"}, null, null, null, null, null, null, null
        );

        List<BacenUserPermissionHolmes> holmes = BacenUserPermissionHolmes.create(Arrays.asList(input), user);

        Assert.assertEquals(1, api.requestCount());
        FakeApi.Recorded sent = api.request(0);
        Assert.assertEquals("POST", sent.method);
        Assert.assertEquals("/v2/bacen-user-permission-holmes", sent.path);
        FakeApi.assertSigned(user, sent);
        Assert.assertEquals(new JsonParser().parse("{\"holmes\": [" + expectedElement() + "]}"), new JsonParser().parse(sent.body));
        Assert.assertEquals(1, holmes.size());
        BacenUserPermissionHolmes created = holmes.get(0);
        Assert.assertEquals(entityId, created.id);
        Assert.assertEquals("created", created.status);
        Assert.assertEquals("", created.result);
        Assert.assertTrue(created.permissions.isEmpty());
        Assert.assertEquals("012.345.678-90", created.taxId);
        Assert.assertEquals("20018183", created.bankCode);
        Assert.assertEquals(0, created.tags.length);
    }

    @Test
    public void testCreateSendsABatchFromObjectsAndMaps() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "POST /v2/bacen-user-permission-holmes")));
        BacenUserPermissionHolmes object = new BacenUserPermissionHolmes(
            "012.345.678-90", new String[] {"check-1"}, null, null, null, null, null, null, null
        );

        BacenUserPermissionHolmes.create(Arrays.asList(object, inputMap()), user);

        JsonArray sent = new JsonParser().parse(api.request(0).body).getAsJsonObject().get("holmes").getAsJsonArray();
        Assert.assertEquals(2, sent.size());
        for (JsonElement element : sent) {
            Assert.assertEquals(new JsonParser().parse(expectedElement()), element);
        }
    }

    @Test
    public void testMapWithAnUnknownKeyIsRefusedBeforeAnyRequest() throws Exception {
        Map<String, Object> data = inputMap();
        data.put("reason", "audit");

        Throwable error = Outcomes.thrownBy(() -> BacenUserPermissionHolmes.create(Arrays.asList(data), user));

        Assert.assertEquals("Unknown parameters used in constructor: [reason]", error.getMessage());
        Assert.assertEquals(0, api.requestCount());
    }

    @Test
    public void testCreateRefusesAnUnknownType() throws Exception {
        Throwable error = Outcomes.thrownBy(() -> BacenUserPermissionHolmes.create(Arrays.asList("text"), user));

        Assert.assertTrue(error.getMessage().contains("use BacenUserPermissionHolmes or HashMap"));
        Assert.assertEquals(0, api.requestCount());
    }

    @Test
    public void testCreateFailuresAreNotRefusals() throws Exception {
        Outcomes.assertCallFailures(api, () -> BacenUserPermissionHolmes.create(Arrays.asList(inputMap()), user), true);
    }

    @Test
    public void testGet() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/bacen-user-permission-holmes/:id")));

        BacenUserPermissionHolmes holmes = BacenUserPermissionHolmes.get(entityId, user);

        Assert.assertEquals(1, api.requestCount());
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/bacen-user-permission-holmes/" + entityId, api.request(0).path);
        Assert.assertEquals(new TreeMap<String, String>(), api.request(0).query);
        FakeApi.assertSigned(user, api.request(0));
        assertSolved(holmes);
    }

    @Test
    public void testQuerySendsEveryFilter() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/bacen-user-permission-holmes")));
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 3);
        params.put("after", "2022-01-01");
        params.put("before", "2022-01-02");
        params.put("status", Arrays.asList("solved", "failed"));
        params.put("ids", Arrays.asList(entityId));
        params.put("tags", Arrays.asList("check-1"));

        List<BacenUserPermissionHolmes> holmes = drain(BacenUserPermissionHolmes.query(params, user));

        Assert.assertEquals(1, api.requestCount());
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/bacen-user-permission-holmes", api.request(0).path);
        FakeApi.assertSigned(user, api.request(0));
        Map<String, String> expected = new TreeMap<>();
        expected.put("limit", "3");
        expected.put("after", "2022-01-01");
        expected.put("before", "2022-01-02");
        expected.put("status", "solved,failed");
        expected.put("ids", entityId);
        expected.put("tags", "check-1");
        Assert.assertEquals(expected, api.request(0).query);
        Assert.assertEquals(1, holmes.size());
        assertSolved(holmes.get(0));
    }

    @Test
    public void testQueryWithALongLimitFailsWhenTheIterationStarts() throws Exception {
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 5L);

        Generator<BacenUserPermissionHolmes> holmes = BacenUserPermissionHolmes.query(params, user);

        Assert.assertEquals(0, api.requestCount());
        Throwable error = Outcomes.thrownBy(() -> drain(holmes));
        Assert.assertTrue(error instanceof ClassCastException);
        Assert.assertEquals(0, api.requestCount());
    }

    @Test
    public void testPageReturnsTheCursor() throws Exception {
        api.reset(FakeApi.Reply.ok(listBody("next-1", entityJson())));
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 2);
        params.put("cursor", "previous-0");

        BacenUserPermissionHolmes.Page page = BacenUserPermissionHolmes.page(params, user);

        Assert.assertEquals("next-1", page.cursor);
        Assert.assertEquals(1, page.holmes.size());
        assertSolved(page.holmes.get(0));
        Map<String, String> expected = new TreeMap<>();
        expected.put("limit", "2");
        expected.put("cursor", "previous-0");
        Assert.assertEquals(expected, api.request(0).query);
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/bacen-user-permission-holmes", api.request(0).path);
        FakeApi.assertSigned(user, api.request(0));
    }

    @Test
    public void testPageOfTheLastPageHasNoCursor() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/bacen-user-permission-holmes")));

        BacenUserPermissionHolmes.Page page = BacenUserPermissionHolmes.page(new HashMap<String, Object>(), user);

        Assert.assertNull(page.cursor);
        Assert.assertEquals(1, page.holmes.size());
        Assert.assertEquals(new TreeMap<String, String>(), api.request(0).query);
    }

    @Test
    public void testGetFailuresAreNotRefusals() throws Exception {
        Outcomes.assertCallFailures(api, () -> BacenUserPermissionHolmes.get(entityId, user), false);
    }

    @Test
    public void testPageFailuresAreNotRefusals() throws Exception {
        Outcomes.assertCallFailures(api, () -> BacenUserPermissionHolmes.page(new HashMap<String, Object>(), user), false);
    }

    @Test
    public void testQueryFailuresEndTheIterationOnlyOnTheNetwork() throws Exception {
        Outcomes.assertStreamFailures(api, () -> BacenUserPermissionHolmes.query(new HashMap<String, Object>(), user));
    }

    // ---- Log ----

    @Test
    public void testLogGet() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/bacen-user-permission-holmes/log/:id")));

        BacenUserPermissionHolmes.Log log = BacenUserPermissionHolmes.Log.get(logId, user);

        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/bacen-user-permission-holmes/log/" + logId, api.request(0).path);
        FakeApi.assertSigned(user, api.request(0));
        assertSolvedLog(log);
    }

    @Test
    public void testLogQuerySendsEveryFilter() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/bacen-user-permission-holmes/log")));
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 2);
        params.put("after", "2022-01-01");
        params.put("before", "2022-01-02");
        params.put("types", Arrays.asList("solved", "failed"));
        params.put("holmesIds", Arrays.asList(entityId));

        List<BacenUserPermissionHolmes.Log> logs = drain(BacenUserPermissionHolmes.Log.query(params, user));

        Assert.assertEquals("/v2/bacen-user-permission-holmes/log", api.request(0).path);
        Assert.assertEquals("GET", api.request(0).method);
        Map<String, String> expected = new TreeMap<>();
        expected.put("limit", "2");
        expected.put("after", "2022-01-01");
        expected.put("before", "2022-01-02");
        expected.put("types", "solved,failed");
        expected.put("holmesIds", entityId);
        Assert.assertEquals(expected, api.request(0).query);
        FakeApi.assertSigned(user, api.request(0));
        Assert.assertEquals(1, logs.size());
        assertSolvedLog(logs.get(0));
    }

    @Test
    public void testLogPageReturnsTheCursor() throws Exception {
        JsonObject body = new JsonParser().parse(FakeApi.fixture(slug, "GET /v2/bacen-user-permission-holmes/log")).getAsJsonObject();
        body.addProperty("cursor", "next-1");
        api.reset(FakeApi.Reply.ok(body.toString()));
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 1);
        params.put("cursor", "previous-0");

        BacenUserPermissionHolmes.Log.Page page = BacenUserPermissionHolmes.Log.page(params, user);

        Assert.assertEquals("next-1", page.cursor);
        Assert.assertEquals(1, page.logs.size());
        assertSolvedLog(page.logs.get(0));
        Map<String, String> expected = new TreeMap<>();
        expected.put("limit", "1");
        expected.put("cursor", "previous-0");
        Assert.assertEquals(expected, api.request(0).query);
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/bacen-user-permission-holmes/log", api.request(0).path);
        FakeApi.assertSigned(user, api.request(0));
    }

    @Test
    public void testLogErrorsDecodeCodeAndMessage() throws Exception {
        api.reset(FakeApi.Reply.ok(logWithErrors("[{\"code\": \"invalidTaxId\", \"message\": \"bad tax id\"}]")));

        BacenUserPermissionHolmes.Log log = BacenUserPermissionHolmes.Log.get(logId, user);

        Assert.assertEquals(1, log.errors.size());
        Assert.assertEquals("invalidTaxId", log.errors.get(0).code);
        Assert.assertEquals("bad tax id", log.errors.get(0).message);
    }

    // The format of the errors in a real log is not confirmed yet: the contract says objects with a code and a
    // message, and the fixtures only carry an empty list. An element of another shape makes the whole read fail.
    @Test
    public void testLogErrorsThatAreNotObjectsMakeTheReadFail() throws Exception {
        api.reset(FakeApi.Reply.ok(logWithErrors("[\"invalidTaxId\"]")));

        Throwable error = Outcomes.thrownBy(() -> BacenUserPermissionHolmes.Log.get(logId, user));

        Assert.assertTrue(error instanceof RuntimeException);
        Assert.assertFalse(error instanceof InputErrors);
    }

    @Test
    public void testLogGetFailuresAreNotRefusals() throws Exception {
        Outcomes.assertCallFailures(api, () -> BacenUserPermissionHolmes.Log.get(logId, user), false);
    }

    @Test
    public void testLogPageFailuresAreNotRefusals() throws Exception {
        Outcomes.assertCallFailures(api, () -> BacenUserPermissionHolmes.Log.page(new HashMap<String, Object>(), user), false);
    }

    @Test
    public void testLogQueryFailuresEndTheIterationOnlyOnTheNetwork() throws Exception {
        Outcomes.assertStreamFailures(api, () -> BacenUserPermissionHolmes.Log.query(new HashMap<String, Object>(), user));
    }

    private static String expectedElement() {
        return "{\"taxId\": \"012.345.678-90\", \"tags\": [\"check-1\"]}";
    }

    private static Map<String, Object> inputMap() {
        Map<String, Object> data = new HashMap<>();
        data.put("taxId", "012.345.678-90");
        data.put("tags", new String[] {"check-1"});
        return data;
    }

    private static String entityJson() throws Exception {
        return new JsonParser().parse(FakeApi.fixture(slug, "GET /v2/bacen-user-permission-holmes/:id")).getAsJsonObject()
            .get("holmes").toString();
    }

    private static String listBody(String cursor, String... items) {
        JsonObject body = new JsonObject();
        if (cursor == null) {
            body.add("cursor", JsonNull.INSTANCE);
        } else {
            body.addProperty("cursor", cursor);
        }
        JsonArray array = new JsonArray();
        for (String item : items) {
            array.add(new JsonParser().parse(item));
        }
        body.add("holmes", array);
        return body.toString();
    }

    private static String logWithErrors(String errors) throws Exception {
        JsonObject body = new JsonParser().parse(FakeApi.fixture(slug, "GET /v2/bacen-user-permission-holmes/log/:id")).getAsJsonObject();
        body.get("log").getAsJsonObject().add("errors", new JsonParser().parse(errors));
        return body.toString();
    }

    private static <T> List<T> drain(Iterable<T> items) {
        List<T> list = new ArrayList<>();
        for (T item : items) {
            list.add(item);
        }
        return list;
    }

    private static void assertSolved(BacenUserPermissionHolmes holmes) {
        Assert.assertEquals(entityId, holmes.id);
        Assert.assertEquals("012.345.678-90", holmes.taxId);
        Assert.assertEquals("20018183", holmes.bankCode);
        Assert.assertEquals("solved", holmes.status);
        Assert.assertEquals("found", holmes.result);
        Assert.assertEquals(0, holmes.tags.length);
        Assert.assertEquals(2, holmes.permissions.size());
        Assert.assertEquals("account", holmes.permissions.get(0).get("type"));
        Assert.assertEquals("allowed", holmes.permissions.get(0).get("result"));
        Assert.assertEquals("representative", holmes.permissions.get(1).get("type"));
        Assert.assertEquals("notAllowed", holmes.permissions.get(1).get("result"));
        Assert.assertEquals("2022-01-01T00:00:00.000000+00:00", holmes.created);
        Assert.assertEquals("2022-01-01T00:00:02.000000+00:00", holmes.updated);
    }

    private static void assertSolvedLog(BacenUserPermissionHolmes.Log log) {
        Assert.assertEquals(logId, log.id);
        Assert.assertEquals("solved", log.type);
        Assert.assertEquals("2022-01-01T00:00:02.000000+00:00", log.created);
        Assert.assertTrue(log.errors.isEmpty());
        assertSolved(log.holmes);
    }
}
