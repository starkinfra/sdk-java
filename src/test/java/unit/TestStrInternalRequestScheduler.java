package unit;

import com.google.gson.JsonArray;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.starkcore.error.InputErrors;
import com.starkinfra.StrInternalRequestScheduler;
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
public class TestStrInternalRequestScheduler {

    private static final String slug = "str-internal-request-scheduler";
    private static final String entityId = "5629499534213120";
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
    public void testCreateSendsTheObjectAsReceivedAndParsesTheReply() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "POST /v2/str-internal-request-scheduler")));
        StrInternalRequestScheduler input = new StrInternalRequestScheduler(
            "80", null, null, 1000000L, null, null, null, null, null
        );

        StrInternalRequestScheduler scheduler = StrInternalRequestScheduler.create(input, user);

        Assert.assertEquals(1, api.requestCount());
        FakeApi.Recorded sent = api.request(0);
        Assert.assertEquals("POST", sent.method);
        Assert.assertEquals("/v2/str-internal-request-scheduler", sent.path);
        FakeApi.assertSigned(user, sent);
        Assert.assertEquals(new JsonParser().parse(expectedBody()), new JsonParser().parse(sent.body));
        assertScheduler(scheduler, "created", "2022-01-01T00:00:00.000000+00:00");
    }

    @Test
    public void testCreateFromAMapSendsTheSameBody() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "POST /v2/str-internal-request-scheduler")));

        StrInternalRequestScheduler.create(new StrInternalRequestScheduler(inputMap()), user);

        Assert.assertEquals(new JsonParser().parse(expectedBody()), new JsonParser().parse(api.request(0).body));
    }

    @Test
    public void testCreateFromAMapConvertsIntegerAmountsToLong() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "POST /v2/str-internal-request-scheduler")));
        Map<String, Object> data = new HashMap<>();
        data.put("settlementAmount", 500);
        data.put("electronicAmount", 700L);

        StrInternalRequestScheduler scheduler = new StrInternalRequestScheduler(data);
        Assert.assertEquals(Long.valueOf(500), scheduler.settlementAmount);
        Assert.assertEquals(Long.valueOf(700), scheduler.electronicAmount);
        StrInternalRequestScheduler.create(scheduler, user);

        JsonObject sent = new JsonParser().parse(api.request(0).body).getAsJsonObject();
        Assert.assertEquals(2, sent.entrySet().size());
        Assert.assertEquals(500, sent.get("settlementAmount").getAsLong());
        Assert.assertEquals(700, sent.get("electronicAmount").getAsLong());
    }

    @Test
    public void testMapWithAnUnknownKeyIsRefusedBeforeAnyRequest() throws Exception {
        Map<String, Object> data = inputMap();
        data.put("reason", "audit");

        Throwable error = Outcomes.thrownBy(() -> StrInternalRequestScheduler.create(new StrInternalRequestScheduler(data), user));

        Assert.assertEquals("Unknown parameters used in constructor: [reason]", error.getMessage());
        Assert.assertEquals(0, api.requestCount());
    }

    @Test
    public void testMapWithADoubleAmountFailsInsteadOfTruncating() throws Exception {
        for (String key : new String[] {"settlementAmount", "electronicAmount"}) {
            Map<String, Object> data = new HashMap<>();
            data.put(key, 100.5);

            Throwable error = Outcomes.thrownBy(() -> StrInternalRequestScheduler.create(new StrInternalRequestScheduler(data), user));

            Assert.assertTrue(key, error instanceof ClassCastException);
        }
        Assert.assertEquals(0, api.requestCount());
    }

    @Test
    public void testMapWithANonStringPercentageFailsBeforeAnyRequest() throws Exception {
        for (String key : new String[] {"settlementPercentage", "electronicPercentage"}) {
            Map<String, Object> data = new HashMap<>();
            data.put(key, 80);

            Throwable error = Outcomes.thrownBy(() -> StrInternalRequestScheduler.create(new StrInternalRequestScheduler(data), user));

            Assert.assertTrue(key, error instanceof ClassCastException);
        }
        Assert.assertEquals(0, api.requestCount());
    }

    @Test
    public void testCreateFailuresAreNotRefusals() throws Exception {
        Outcomes.assertCallFailures(api, () -> StrInternalRequestScheduler.create(new StrInternalRequestScheduler(inputMap()), user), true);
    }

    @Test
    public void testGet() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/str-internal-request-scheduler/:id")));

        StrInternalRequestScheduler scheduler = StrInternalRequestScheduler.get(entityId, user);

        Assert.assertEquals(1, api.requestCount());
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-internal-request-scheduler/" + entityId, api.request(0).path);
        Assert.assertEquals(new TreeMap<String, String>(), api.request(0).query);
        FakeApi.assertSigned(user, api.request(0));
        assertScheduler(scheduler, "active", "2022-01-01T00:00:02.000000+00:00");
    }

    @Test
    public void testQuerySendsEveryFilter() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/str-internal-request-scheduler")));
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 3);
        params.put("after", "2022-01-01");
        params.put("before", "2022-01-02");
        params.put("status", Arrays.asList("active", "failed"));

        List<StrInternalRequestScheduler> schedulers = drain(StrInternalRequestScheduler.query(params, user));

        Assert.assertEquals(1, api.requestCount());
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-internal-request-scheduler", api.request(0).path);
        FakeApi.assertSigned(user, api.request(0));
        Map<String, String> expected = new TreeMap<>();
        expected.put("limit", "3");
        expected.put("after", "2022-01-01");
        expected.put("before", "2022-01-02");
        expected.put("status", "active,failed");
        Assert.assertEquals(expected, api.request(0).query);
        Assert.assertEquals(1, schedulers.size());
        assertScheduler(schedulers.get(0), "active", "2022-01-01T00:00:02.000000+00:00");
    }

    @Test
    public void testQueryWithALongLimitFailsWhenTheIterationStarts() throws Exception {
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 5L);

        Generator<StrInternalRequestScheduler> schedulers = StrInternalRequestScheduler.query(params, user);

        Assert.assertEquals(0, api.requestCount());
        Throwable error = Outcomes.thrownBy(() -> drain(schedulers));
        Assert.assertTrue(error instanceof ClassCastException);
        Assert.assertEquals(0, api.requestCount());
    }

    @Test
    public void testPageReturnsTheCursor() throws Exception {
        api.reset(FakeApi.Reply.ok(listBody("schedulers", "next-1", entityJson())));
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 2);
        params.put("cursor", "previous-0");

        StrInternalRequestScheduler.Page page = StrInternalRequestScheduler.page(params, user);

        Assert.assertEquals("next-1", page.cursor);
        Assert.assertEquals(1, page.schedulers.size());
        assertScheduler(page.schedulers.get(0), "active", "2022-01-01T00:00:02.000000+00:00");
        Map<String, String> expected = new TreeMap<>();
        expected.put("limit", "2");
        expected.put("cursor", "previous-0");
        Assert.assertEquals(expected, api.request(0).query);
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-internal-request-scheduler", api.request(0).path);
        FakeApi.assertSigned(user, api.request(0));
    }

    @Test
    public void testPageOfTheLastPageHasNoCursor() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/str-internal-request-scheduler")));

        StrInternalRequestScheduler.Page page = StrInternalRequestScheduler.page(new HashMap<String, Object>(), user);

        Assert.assertNull(page.cursor);
        Assert.assertEquals(1, page.schedulers.size());
        Assert.assertEquals(new TreeMap<String, String>(), api.request(0).query);
    }

    @Test
    public void testGetFailuresAreNotRefusals() throws Exception {
        Outcomes.assertCallFailures(api, () -> StrInternalRequestScheduler.get(entityId, user), false);
    }

    @Test
    public void testPageFailuresAreNotRefusals() throws Exception {
        Outcomes.assertCallFailures(api, () -> StrInternalRequestScheduler.page(new HashMap<String, Object>(), user), false);
    }

    @Test
    public void testQueryFailuresEndTheIterationOnlyOnTheNetwork() throws Exception {
        Outcomes.assertStreamFailures(api, () -> StrInternalRequestScheduler.query(new HashMap<String, Object>(), user));
    }

    // ---- update ----

    @Test
    public void testUpdateSendsThePatchDataAsReceived() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "PATCH /v2/str-internal-request-scheduler/:id")));
        Map<String, Object> patchData = new HashMap<>();
        patchData.put("settlementPercentage", "50");
        patchData.put("electronicPercentage", "");
        patchData.put("settlementAmount", 0);
        patchData.put("electronicAmount", 1000000L);

        StrInternalRequestScheduler scheduler = StrInternalRequestScheduler.update(entityId, patchData, user);

        Assert.assertEquals(1, api.requestCount());
        FakeApi.Recorded sent = api.request(0);
        Assert.assertEquals("PATCH", sent.method);
        Assert.assertEquals("/v2/str-internal-request-scheduler/" + entityId, sent.path);
        Assert.assertEquals(new TreeMap<String, String>(), sent.query);
        FakeApi.assertSigned(user, sent);
        JsonObject expected = new JsonObject();
        expected.addProperty("settlementPercentage", "50");
        expected.addProperty("electronicPercentage", "");
        expected.addProperty("settlementAmount", 0);
        expected.addProperty("electronicAmount", 1000000);
        Assert.assertEquals(expected, new JsonParser().parse(sent.body));
        Assert.assertEquals("50", scheduler.settlementPercentage);
        Assert.assertEquals(entityId, scheduler.id);
        Assert.assertEquals("active", scheduler.status);
    }

    // The Gson of the Core leaves out a null value: null does not clear a field, and the other keys go as they are.
    @Test
    public void testUpdateDropsAKeyWithANullValue() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "PATCH /v2/str-internal-request-scheduler/:id")));
        Map<String, Object> patchData = new HashMap<>();
        patchData.put("settlementPercentage", "50");
        patchData.put("electronicAmount", null);

        StrInternalRequestScheduler.update(entityId, patchData, user);

        JsonObject expected = new JsonObject();
        expected.addProperty("settlementPercentage", "50");
        Assert.assertEquals(expected, new JsonParser().parse(api.request(0).body));
    }

    @Test
    public void testUpdateWithAnEmptyMapSendsAnEmptyBody() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "PATCH /v2/str-internal-request-scheduler/:id")));

        StrInternalRequestScheduler.update(entityId, new HashMap<String, Object>(), user);

        Assert.assertEquals(1, api.requestCount());
        Assert.assertEquals("PATCH", api.request(0).method);
        Assert.assertEquals("/v2/str-internal-request-scheduler/" + entityId, api.request(0).path);
        Assert.assertEquals(new JsonObject(), new JsonParser().parse(api.request(0).body));
    }

    // Outcomes fits the PATCH as it is: a 400 with a code is a refusal, every other outcome is not, and a dropped
    // connection or a timeout reaches the server exactly once.
    @Test
    public void testUpdateFailuresAreNotRefusals() throws Exception {
        Map<String, Object> patchData = new HashMap<>();
        patchData.put("settlementPercentage", "50");

        Outcomes.assertCallFailures(api, () -> StrInternalRequestScheduler.update(entityId, patchData, user), true);
    }

    // ---- Log ----

    @Test
    public void testLogGet() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/str-internal-request-scheduler/log/:id")));

        StrInternalRequestScheduler.Log log = StrInternalRequestScheduler.Log.get(logId, user);

        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-internal-request-scheduler/log/" + logId, api.request(0).path);
        FakeApi.assertSigned(user, api.request(0));
        assertActiveLog(log);
    }

    @Test
    public void testLogQuerySendsEveryFilter() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/str-internal-request-scheduler/log")));
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 2);
        params.put("after", "2022-01-01");
        params.put("before", "2022-01-02");
        params.put("types", Arrays.asList("updating", "failed"));
        params.put("schedulerIds", Arrays.asList(entityId));

        List<StrInternalRequestScheduler.Log> logs = drain(StrInternalRequestScheduler.Log.query(params, user));

        Assert.assertEquals("/v2/str-internal-request-scheduler/log", api.request(0).path);
        Assert.assertEquals("GET", api.request(0).method);
        Map<String, String> expected = new TreeMap<>();
        expected.put("limit", "2");
        expected.put("after", "2022-01-01");
        expected.put("before", "2022-01-02");
        expected.put("types", "updating,failed");
        expected.put("schedulerIds", entityId);
        Assert.assertEquals(expected, api.request(0).query);
        FakeApi.assertSigned(user, api.request(0));
        Assert.assertEquals(1, logs.size());
        assertActiveLog(logs.get(0));
    }

    @Test
    public void testLogPageReturnsTheCursor() throws Exception {
        JsonObject body = new JsonParser().parse(FakeApi.fixture(slug, "GET /v2/str-internal-request-scheduler/log")).getAsJsonObject();
        body.addProperty("cursor", "next-1");
        api.reset(FakeApi.Reply.ok(body.toString()));
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 1);
        params.put("cursor", "previous-0");

        StrInternalRequestScheduler.Log.Page page = StrInternalRequestScheduler.Log.page(params, user);

        Assert.assertEquals("next-1", page.cursor);
        Assert.assertEquals(1, page.logs.size());
        assertActiveLog(page.logs.get(0));
        Map<String, String> expected = new TreeMap<>();
        expected.put("limit", "1");
        expected.put("cursor", "previous-0");
        Assert.assertEquals(expected, api.request(0).query);
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-internal-request-scheduler/log", api.request(0).path);
        FakeApi.assertSigned(user, api.request(0));
    }

    @Test
    public void testLogErrorsDecodeCodeAndMessage() throws Exception {
        api.reset(FakeApi.Reply.ok(logWithErrors("[{\"code\": \"invalidPercentage\", \"message\": \"bad value\"}]")));

        StrInternalRequestScheduler.Log log = StrInternalRequestScheduler.Log.get(logId, user);

        Assert.assertEquals(1, log.errors.size());
        Assert.assertEquals("invalidPercentage", log.errors.get(0).code);
        Assert.assertEquals("bad value", log.errors.get(0).message);
    }

    // The format of the errors in a real log is not confirmed yet: the contract says objects with a code and a
    // message, and the fixtures only carry an empty list. An element of another shape makes the whole read fail.
    @Test
    public void testLogErrorsThatAreNotObjectsMakeTheReadFail() throws Exception {
        api.reset(FakeApi.Reply.ok(logWithErrors("[\"invalidPercentage\"]")));

        Throwable error = Outcomes.thrownBy(() -> StrInternalRequestScheduler.Log.get(logId, user));

        Assert.assertTrue(error instanceof RuntimeException);
        Assert.assertFalse(error instanceof InputErrors);
    }

    @Test
    public void testLogGetFailuresAreNotRefusals() throws Exception {
        Outcomes.assertCallFailures(api, () -> StrInternalRequestScheduler.Log.get(logId, user), false);
    }

    @Test
    public void testLogPageFailuresAreNotRefusals() throws Exception {
        Outcomes.assertCallFailures(api, () -> StrInternalRequestScheduler.Log.page(new HashMap<String, Object>(), user), false);
    }

    @Test
    public void testLogQueryFailuresEndTheIterationOnlyOnTheNetwork() throws Exception {
        Outcomes.assertStreamFailures(api, () -> StrInternalRequestScheduler.Log.query(new HashMap<String, Object>(), user));
    }

    private static Map<String, Object> inputMap() {
        Map<String, Object> data = new HashMap<>();
        data.put("settlementPercentage", "80");
        data.put("electronicAmount", 1000000L);
        return data;
    }

    private static String expectedBody() {
        return "{\"settlementPercentage\": \"80\", \"electronicAmount\": 1000000}";
    }

    private static String entityJson() throws Exception {
        return new JsonParser().parse(FakeApi.fixture(slug, "GET /v2/str-internal-request-scheduler/:id")).getAsJsonObject()
            .get("scheduler").toString();
    }

    private static String listBody(String key, String cursor, String... items) {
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
        body.add(key, array);
        return body.toString();
    }

    private static String logWithErrors(String errors) throws Exception {
        JsonObject body = new JsonParser().parse(FakeApi.fixture(slug, "GET /v2/str-internal-request-scheduler/log/:id")).getAsJsonObject();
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

    private static void assertScheduler(StrInternalRequestScheduler scheduler, String status, String updated) {
        Assert.assertEquals(entityId, scheduler.id);
        Assert.assertEquals("20018183", scheduler.bankCode);
        Assert.assertEquals(status, scheduler.status);
        Assert.assertEquals("80", scheduler.settlementPercentage);
        Assert.assertEquals(Long.valueOf(0), scheduler.settlementAmount);
        Assert.assertEquals("", scheduler.electronicPercentage);
        Assert.assertEquals(Long.valueOf(1000000), scheduler.electronicAmount);
        Assert.assertEquals("2022-01-01T00:00:00.000000+00:00", scheduler.created);
        Assert.assertEquals(updated, scheduler.updated);
    }

    private static void assertActiveLog(StrInternalRequestScheduler.Log log) {
        Assert.assertEquals(logId, log.id);
        Assert.assertEquals("active", log.type);
        Assert.assertEquals("2022-01-01T00:00:02.000000+00:00", log.created);
        Assert.assertTrue(log.errors.isEmpty());
        assertScheduler(log.scheduler, "active", "2022-01-01T00:00:02.000000+00:00");
    }
}
