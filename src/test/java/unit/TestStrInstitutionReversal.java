package unit;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.starkcore.error.InputErrors;
import com.starkinfra.StrInstitutionReversal;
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
public class TestStrInstitutionReversal {

    private static final String slug = "str-institution-reversal";
    private static final String entityId = "4876913460117504";
    private static final String logId = "6052271184347136";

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
    public void testGet() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/str-institution-reversal/:id")));

        StrInstitutionReversal reversal = StrInstitutionReversal.get(entityId, user);

        Assert.assertEquals(1, api.requestCount());
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-institution-reversal/" + entityId, api.request(0).path);
        Assert.assertEquals(new TreeMap<String, String>(), api.request(0).query);
        FakeApi.assertSigned(user, api.request(0));
        assertSettled(reversal);
    }

    @Test
    public void testCreateSendsTheEnvelopeAndParsesTheReply() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "POST /v2/str-institution-reversal")));
        StrInstitutionReversal input = new StrInstitutionReversal(
            1000000L, "my-institution-reversal-1", "STR20220101000000011", "duplicatedAmount", "Duplicated transfer",
            new String[] {"reversals"}, null, null, null, null, null, null, null, null, null, null
        );

        List<StrInstitutionReversal> reversals = StrInstitutionReversal.create(Arrays.asList(input), user);

        Assert.assertEquals(1, api.requestCount());
        FakeApi.Recorded sent = api.request(0);
        Assert.assertEquals("POST", sent.method);
        Assert.assertEquals("/v2/str-institution-reversal", sent.path);
        FakeApi.assertSigned(user, sent);
        Assert.assertEquals(new JsonParser().parse("{\"reversals\": [" + expectedElement() + "]}"), new JsonParser().parse(sent.body));
        Assert.assertEquals(1, reversals.size());
        StrInstitutionReversal created = reversals.get(0);
        Assert.assertEquals("created", created.status);
        Assert.assertEquals(entityId, created.id);
        Assert.assertEquals("my-institution-reversal-1", created.externalId);
    }

    @Test
    public void testCreateFromMapsConvertsAnIntegerAmountToLong() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "POST /v2/str-institution-reversal")));
        Map<String, Object> asInteger = inputMap();
        asInteger.put("amount", 1000000);
        Map<String, Object> asLong = inputMap();
        asLong.put("amount", 1000000L);

        StrInstitutionReversal.create(Arrays.asList(asInteger, asLong), user);

        Assert.assertEquals("/v2/str-institution-reversal", api.request(0).path);
        FakeApi.assertSigned(user, api.request(0));
        JsonArray sent = new JsonParser().parse(api.request(0).body).getAsJsonObject().get("reversals").getAsJsonArray();
        Assert.assertEquals(2, sent.size());
        for (JsonElement element : sent) {
            Assert.assertEquals(new JsonParser().parse(expectedElement()), element);
        }
    }

    @Test
    public void testMapWithAnUnknownKeyIsRefusedBeforeAnyRequest() throws Exception {
        Map<String, Object> data = inputMap();
        data.put("unknownField", "x");

        Throwable error = Outcomes.thrownBy(() -> StrInstitutionReversal.create(Arrays.asList(data), user));

        Assert.assertEquals("Unknown parameters used in constructor: [unknownField]", error.getMessage());
        Assert.assertEquals(0, api.requestCount());
    }

    @Test
    public void testMapWithADoubleAmountFailsInsteadOfTruncating() throws Exception {
        Map<String, Object> data = inputMap();
        data.put("amount", 100.5);

        Throwable error = Outcomes.thrownBy(() -> StrInstitutionReversal.create(Arrays.asList(data), user));

        Assert.assertTrue(error instanceof ClassCastException);
        Assert.assertEquals(0, api.requestCount());
    }

    @Test
    public void testCreateRefusesAnUnknownType() throws Exception {
        Throwable error = Outcomes.thrownBy(() -> StrInstitutionReversal.create(Arrays.asList("text"), user));

        Assert.assertTrue(error.getMessage().contains("use StrInstitutionReversal or HashMap"));
        Assert.assertEquals(0, api.requestCount());
    }

    @Test
    public void testQuerySendsEveryFilter() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/str-institution-reversal")));
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 3);
        params.put("after", "2022-01-01");
        params.put("before", "2022-01-02");
        params.put("status", Arrays.asList("success", "failed"));
        params.put("ids", new String[] {entityId, "5718398139318272"});
        params.put("endToEndIds", Arrays.asList("STR20220101000000001"));
        params.put("externalIds", Arrays.asList("my-institution-reversal-1", "other-1"));
        params.put("tags", Arrays.asList("reversals"));

        List<StrInstitutionReversal> reversals = drain(StrInstitutionReversal.query(params, user));

        Assert.assertEquals(1, api.requestCount());
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-institution-reversal", api.request(0).path);
        FakeApi.assertSigned(user, api.request(0));
        Map<String, String> expected = new TreeMap<>();
        expected.put("limit", "3");
        expected.put("after", "2022-01-01");
        expected.put("before", "2022-01-02");
        expected.put("status", "success,failed");
        expected.put("ids", entityId + ",5718398139318272");
        expected.put("endToEndIds", "STR20220101000000001");
        expected.put("externalIds", "my-institution-reversal-1" + ",other-1");
        expected.put("tags", "reversals");
        Assert.assertEquals(expected, api.request(0).query);
        Assert.assertEquals(1, reversals.size());
        assertSettled(reversals.get(0));
    }

    @Test
    public void testQueryFollowsTheCursorInPagesOfAtMost100() throws Exception {
        api.reset(
            FakeApi.Reply.ok(listBody("reversals", "next-1", entityJson())),
            FakeApi.Reply.ok(listBody("reversals", null, entityJson()))
        );
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 150);

        List<StrInstitutionReversal> reversals = drain(StrInstitutionReversal.query(params, user));

        Assert.assertEquals(2, reversals.size());
        Assert.assertEquals(2, api.requestCount());
        Map<String, String> first = new TreeMap<>();
        first.put("limit", "100");
        Assert.assertEquals(first, api.request(0).query);
        Map<String, String> second = new TreeMap<>();
        second.put("limit", "50");
        second.put("cursor", "next-1");
        Assert.assertEquals(second, api.request(1).query);
    }

    @Test
    public void testQueryWithALongLimitFailsWhenTheIterationStarts() throws Exception {
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 5L);

        Generator<StrInstitutionReversal> reversals = StrInstitutionReversal.query(params, user);

        Assert.assertEquals(0, api.requestCount());
        Throwable error = Outcomes.thrownBy(() -> drain(reversals));
        Assert.assertTrue(error instanceof ClassCastException);
        Assert.assertEquals(0, api.requestCount());
    }

    @Test
    public void testPageReturnsTheCursor() throws Exception {
        api.reset(FakeApi.Reply.ok(listBody("reversals", "next-1", entityJson())));
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 2);
        params.put("cursor", "previous-0");
        params.put("externalIds", Arrays.asList("my-institution-reversal-1"));

        StrInstitutionReversal.Page page = StrInstitutionReversal.page(params, user);

        Assert.assertEquals("next-1", page.cursor);
        Assert.assertEquals(1, page.reversals.size());
        assertSettled(page.reversals.get(0));
        Map<String, String> expected = new TreeMap<>();
        expected.put("limit", "2");
        expected.put("cursor", "previous-0");
        expected.put("externalIds", "my-institution-reversal-1");
        Assert.assertEquals(expected, api.request(0).query);
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-institution-reversal", api.request(0).path);
        FakeApi.assertSigned(user, api.request(0));
    }

    @Test
    public void testPageOfTheLastPageHasNoCursor() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/str-institution-reversal")));

        StrInstitutionReversal.Page page = StrInstitutionReversal.page(new HashMap<String, Object>(), user);

        Assert.assertNull(page.cursor);
        Assert.assertEquals(1, page.reversals.size());
        Assert.assertEquals(new TreeMap<String, String>(), api.request(0).query);
    }

    @Test
    public void testCreateFailuresAreNotRefusals() throws Exception {
        Outcomes.assertCallFailures(api, () -> StrInstitutionReversal.create(Arrays.asList(inputMap()), user), true);
    }

    @Test
    public void testCreateRepeatedExternalIdIsARefusalThatMeansTheEntityExists() throws Exception {
        api.reset(FakeApi.Reply.status(400, "{\"errors\": [{\"code\": \"repeatedExternalId\", \"message\": \"exists\"}]}"));

        Throwable error = Outcomes.thrownBy(() -> StrInstitutionReversal.create(Arrays.asList(inputMap()), user));

        Assert.assertTrue(error instanceof InputErrors);
        Assert.assertEquals("repeatedExternalId", ((InputErrors) error).errors.get(0).code);
        Assert.assertEquals(1, api.requestCount());
    }

    @Test
    public void testGetFailuresAreNotRefusals() throws Exception {
        Outcomes.assertCallFailures(api, () -> StrInstitutionReversal.get(entityId, user), false);
    }

    @Test
    public void testPageFailuresAreNotRefusals() throws Exception {
        Outcomes.assertCallFailures(api, () -> StrInstitutionReversal.page(new HashMap<String, Object>(), user), false);
    }

    @Test
    public void testQueryFailuresEndTheIterationOnlyOnTheNetwork() throws Exception {
        Outcomes.assertStreamFailures(api, () -> StrInstitutionReversal.query(new HashMap<String, Object>(), user));
    }

    @Test
    public void testAGzipResponseIsDecoded() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/str-institution-reversal/:id")).gzip());

        StrInstitutionReversal reversal = StrInstitutionReversal.get(entityId, user);

        assertSettled(reversal);
        Assert.assertEquals("gzip", api.request(0).header("accept-encoding"));
    }

    // ---- Log ----

    @Test
    public void testLogGet() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/str-institution-reversal/log/:id")));

        StrInstitutionReversal.Log log = StrInstitutionReversal.Log.get(logId, user);

        Assert.assertEquals(1, api.requestCount());
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-institution-reversal/log/" + logId, api.request(0).path);
        FakeApi.assertSigned(user, api.request(0));
        assertSuccessLog(log);
    }

    @Test
    public void testLogQuerySendsEveryFilter() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/str-institution-reversal/log")));
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 2);
        params.put("after", "2022-01-01");
        params.put("before", "2022-01-02");
        params.put("types", Arrays.asList("success", "failed"));
        params.put("reversalIds", Arrays.asList(entityId));

        List<StrInstitutionReversal.Log> logs = drain(StrInstitutionReversal.Log.query(params, user));

        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-institution-reversal/log", api.request(0).path);
        Map<String, String> expected = new TreeMap<>();
        expected.put("limit", "2");
        expected.put("after", "2022-01-01");
        expected.put("before", "2022-01-02");
        expected.put("types", "success,failed");
        expected.put("reversalIds", entityId);
        Assert.assertEquals(expected, api.request(0).query);
        FakeApi.assertSigned(user, api.request(0));
        Assert.assertEquals(1, logs.size());
        assertSuccessLog(logs.get(0));
    }

    @Test
    public void testLogPageReturnsTheCursor() throws Exception {
        JsonObject body = new JsonParser().parse(FakeApi.fixture(slug, "GET /v2/str-institution-reversal/log")).getAsJsonObject();
        body.addProperty("cursor", "next-1");
        api.reset(FakeApi.Reply.ok(body.toString()));
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 1);
        params.put("cursor", "previous-0");

        StrInstitutionReversal.Log.Page page = StrInstitutionReversal.Log.page(params, user);

        Assert.assertEquals("next-1", page.cursor);
        Assert.assertEquals(1, page.logs.size());
        assertSuccessLog(page.logs.get(0));
        Map<String, String> expected = new TreeMap<>();
        expected.put("limit", "1");
        expected.put("cursor", "previous-0");
        Assert.assertEquals(expected, api.request(0).query);
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-institution-reversal/log", api.request(0).path);
        FakeApi.assertSigned(user, api.request(0));
    }

    @Test
    public void testLogErrorsDecodeCodeAndMessage() throws Exception {
        api.reset(FakeApi.Reply.ok(logWithErrors("[{\"code\": \"invalidAccountNumber\", \"message\": \"bad account\"}]")));

        StrInstitutionReversal.Log log = StrInstitutionReversal.Log.get(logId, user);

        Assert.assertEquals(1, log.errors.size());
        Assert.assertEquals("invalidAccountNumber", log.errors.get(0).code);
        Assert.assertEquals("bad account", log.errors.get(0).message);
    }

    // The format of the errors in a real log is not confirmed yet: the contract says objects with a code and a
    // message, and the fixtures only carry an empty list. An element of another shape makes the whole read fail.
    @Test
    public void testLogErrorsThatAreNotObjectsMakeTheReadFail() throws Exception {
        api.reset(FakeApi.Reply.ok(logWithErrors("[\"invalidAccountNumber\"]")));

        Throwable error = Outcomes.thrownBy(() -> StrInstitutionReversal.Log.get(logId, user));

        Assert.assertTrue(error instanceof RuntimeException);
        Assert.assertFalse(error instanceof InputErrors);
    }

    @Test
    public void testLogGetFailuresAreNotRefusals() throws Exception {
        Outcomes.assertCallFailures(api, () -> StrInstitutionReversal.Log.get(logId, user), false);
    }

    @Test
    public void testLogPageFailuresAreNotRefusals() throws Exception {
        Outcomes.assertCallFailures(api, () -> StrInstitutionReversal.Log.page(new HashMap<String, Object>(), user), false);
    }

    @Test
    public void testLogQueryFailuresEndTheIterationOnlyOnTheNetwork() throws Exception {
        Outcomes.assertStreamFailures(api, () -> StrInstitutionReversal.Log.query(new HashMap<String, Object>(), user));
    }

    // ---- helpers ----

    private static String expectedElement() {
        return
            "{\"amount\": 1000000, \"externalId\": \"my-institution-reversal-1\","
                + " \"endToEndId\": \"STR20220101000000011\", \"reason\": \"duplicatedAmount\","
                + " \"description\": \"Duplicated transfer\", \"tags\": [\"reversals\"]}";
    }

    private static Map<String, Object> inputMap() {
        Map<String, Object> data = new HashMap<>();
        data.put("amount", 1000000L);
        data.put("externalId", "my-institution-reversal-1");
        data.put("endToEndId", "STR20220101000000011");
        data.put("reason", "duplicatedAmount");
        data.put("description", "Duplicated transfer");
        data.put("tags", new String[] {"reversals"});
        return data;
    }

    private static String entityJson() throws Exception {
        return new JsonParser().parse(FakeApi.fixture(slug, "GET /v2/str-institution-reversal/:id")).getAsJsonObject()
            .get("reversal").toString();
    }

    private static String listBody(String key, String cursor, String... items) {
        JsonObject body = new JsonObject();
        if (cursor == null) {
            body.add("cursor", com.google.gson.JsonNull.INSTANCE);
        } else {
            body.addProperty("cursor", cursor);
        }
        JsonArray array = new JsonArray();
        for (String item : items) {
            array.add(new JsonParser().parse(item));
        }
        body.add(key, array);
        return body.toString();
    }

    private static String logWithErrors(String errors) throws Exception {
        JsonObject body = new JsonParser().parse(FakeApi.fixture(slug, "GET /v2/str-institution-reversal/log/:id")).getAsJsonObject();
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

    private static void assertSettled(StrInstitutionReversal reversal) {
        Assert.assertEquals(Long.valueOf(1000000), reversal.amount);
        Assert.assertEquals("my-institution-reversal-1", reversal.externalId);
        Assert.assertEquals("STR20220101000000011", reversal.endToEndId);
        Assert.assertEquals("duplicatedAmount", reversal.reason);
        Assert.assertEquals("Duplicated transfer", reversal.description);
        Assert.assertArrayEquals(new String[] {}, reversal.tags);
        Assert.assertEquals("success", reversal.status);
        Assert.assertEquals("20018183", reversal.senderBankCode);
        Assert.assertEquals("60746948", reversal.receiverBankCode);
        Assert.assertEquals("20018183202201010000011", reversal.bacenId);
        Assert.assertEquals("STR20220101000000012", reversal.returnId);
        Assert.assertEquals("out", reversal.flow);
        Assert.assertEquals("20018183", reversal.bankCode);
        Assert.assertEquals("2022-01-01T00:00:00.000000+00:00", reversal.created);
        Assert.assertEquals("2022-01-01T00:00:02.000000+00:00", reversal.updated);
        Assert.assertEquals("4876913460117504", reversal.id);
    }

    private static void assertSuccessLog(StrInstitutionReversal.Log log) {
        Assert.assertEquals(logId, log.id);
        Assert.assertEquals("success", log.type);
        Assert.assertEquals("2022-01-01T00:00:02.000000+00:00", log.created);
        Assert.assertTrue(log.errors.isEmpty());
        assertSettled(log.reversal);
    }
}
