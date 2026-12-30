package unit;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.starkcore.error.InputErrors;
import com.starkinfra.StrBacenPaymentRequest;
import com.starkinfra.User;
import com.starkinfra.utils.Generator;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;


// Runs against FakeApi: no real network, no environment variables.
public class TestStrBacenPaymentRequest {

    private static final String slug = "str-bacen-payment-request";
    private static final String entityId = "5981626624917504";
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
    public void testGet() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/str-bacen-payment-request/:id")));

        StrBacenPaymentRequest request = StrBacenPaymentRequest.get(entityId, user);

        Assert.assertEquals(1, api.requestCount());
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-bacen-payment-request/" + entityId, api.request(0).path);
        Assert.assertEquals(new TreeMap<String, String>(), api.request(0).query);
        FakeApi.assertSigned(user, api.request(0));
        assertSettled(request);
    }

    @Test
    public void testTheClassDeclaresNoCreate() throws Exception {
        for (Method method : StrBacenPaymentRequest.class.getDeclaredMethods()) {
            Assert.assertFalse(method.getName(), method.getName().toLowerCase().contains("create"));
        }
    }

    @Test
    public void testQuerySendsEveryFilter() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/str-bacen-payment-request")));
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 3);
        params.put("after", "2022-01-01");
        params.put("before", "2022-01-02");
        params.put("status", Arrays.asList("created", "canceled"));
        params.put("ids", new String[] {entityId, "5718398139318272"});
        params.put("endToEndIds", Arrays.asList("SLB20220101000000007"));

        List<StrBacenPaymentRequest> requests = drain(StrBacenPaymentRequest.query(params, user));

        Assert.assertEquals(1, api.requestCount());
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-bacen-payment-request", api.request(0).path);
        FakeApi.assertSigned(user, api.request(0));
        Map<String, String> expected = new TreeMap<>();
        expected.put("limit", "3");
        expected.put("after", "2022-01-01");
        expected.put("before", "2022-01-02");
        expected.put("status", "created,canceled");
        expected.put("ids", entityId + ",5718398139318272");
        expected.put("endToEndIds", "SLB20220101000000007");
        Assert.assertEquals(expected, api.request(0).query);
        Assert.assertEquals(1, requests.size());
        assertSettled(requests.get(0));
    }

    @Test
    public void testQueryFollowsTheCursorInPagesOfAtMost100() throws Exception {
        api.reset(
            FakeApi.Reply.ok(listBody("requests", "next-1", entityJson())),
            FakeApi.Reply.ok(listBody("requests", null, entityJson()))
        );
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 150);

        List<StrBacenPaymentRequest> requests = drain(StrBacenPaymentRequest.query(params, user));

        Assert.assertEquals(2, requests.size());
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

        Generator<StrBacenPaymentRequest> requests = StrBacenPaymentRequest.query(params, user);

        Assert.assertEquals(0, api.requestCount());
        Throwable error = Outcomes.thrownBy(() -> drain(requests));
        Assert.assertTrue(error instanceof ClassCastException);
        Assert.assertEquals(0, api.requestCount());
    }

    @Test
    public void testPageReturnsTheCursor() throws Exception {
        api.reset(FakeApi.Reply.ok(listBody("requests", "next-1", entityJson())));
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 2);
        params.put("cursor", "previous-0");
        params.put("endToEndIds", Arrays.asList("SLB20220101000000007"));

        StrBacenPaymentRequest.Page page = StrBacenPaymentRequest.page(params, user);

        Assert.assertEquals("next-1", page.cursor);
        Assert.assertEquals(1, page.requests.size());
        assertSettled(page.requests.get(0));
        Map<String, String> expected = new TreeMap<>();
        expected.put("limit", "2");
        expected.put("cursor", "previous-0");
        expected.put("endToEndIds", "SLB20220101000000007");
        Assert.assertEquals(expected, api.request(0).query);
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-bacen-payment-request", api.request(0).path);
        FakeApi.assertSigned(user, api.request(0));
    }

    @Test
    public void testPageOfTheLastPageHasNoCursor() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/str-bacen-payment-request")));

        StrBacenPaymentRequest.Page page = StrBacenPaymentRequest.page(new HashMap<String, Object>(), user);

        Assert.assertNull(page.cursor);
        Assert.assertEquals(1, page.requests.size());
        Assert.assertEquals(new TreeMap<String, String>(), api.request(0).query);
    }

    @Test
    public void testGetFailuresAreNotRefusals() throws Exception {
        Outcomes.assertCallFailures(api, () -> StrBacenPaymentRequest.get(entityId, user), false);
    }

    @Test
    public void testPageFailuresAreNotRefusals() throws Exception {
        Outcomes.assertCallFailures(api, () -> StrBacenPaymentRequest.page(new HashMap<String, Object>(), user), false);
    }

    @Test
    public void testQueryFailuresEndTheIterationOnlyOnTheNetwork() throws Exception {
        Outcomes.assertStreamFailures(api, () -> StrBacenPaymentRequest.query(new HashMap<String, Object>(), user));
    }

    @Test
    public void testAGzipResponseIsDecoded() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/str-bacen-payment-request/:id")).gzip());

        StrBacenPaymentRequest request = StrBacenPaymentRequest.get(entityId, user);

        assertSettled(request);
        Assert.assertEquals("gzip", api.request(0).header("accept-encoding"));
    }

    // ---- Log ----

    @Test
    public void testLogGet() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/str-bacen-payment-request/log/:id")));

        StrBacenPaymentRequest.Log log = StrBacenPaymentRequest.Log.get(logId, user);

        Assert.assertEquals(1, api.requestCount());
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-bacen-payment-request/log/" + logId, api.request(0).path);
        FakeApi.assertSigned(user, api.request(0));
        assertCreatedLog(log);
    }

    @Test
    public void testLogQuerySendsEveryFilter() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/str-bacen-payment-request/log")));
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 2);
        params.put("after", "2022-01-01");
        params.put("before", "2022-01-02");
        params.put("types", Arrays.asList("created", "canceled"));
        params.put("requestIds", Arrays.asList(entityId));

        List<StrBacenPaymentRequest.Log> logs = drain(StrBacenPaymentRequest.Log.query(params, user));

        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-bacen-payment-request/log", api.request(0).path);
        Map<String, String> expected = new TreeMap<>();
        expected.put("limit", "2");
        expected.put("after", "2022-01-01");
        expected.put("before", "2022-01-02");
        expected.put("types", "created,canceled");
        expected.put("requestIds", entityId);
        Assert.assertEquals(expected, api.request(0).query);
        FakeApi.assertSigned(user, api.request(0));
        Assert.assertEquals(1, logs.size());
        assertCreatedLog(logs.get(0));
    }

    @Test
    public void testLogPageReturnsTheCursor() throws Exception {
        JsonObject body = new JsonParser().parse(FakeApi.fixture(slug, "GET /v2/str-bacen-payment-request/log")).getAsJsonObject();
        body.addProperty("cursor", "next-1");
        api.reset(FakeApi.Reply.ok(body.toString()));
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 1);
        params.put("cursor", "previous-0");

        StrBacenPaymentRequest.Log.Page page = StrBacenPaymentRequest.Log.page(params, user);

        Assert.assertEquals("next-1", page.cursor);
        Assert.assertEquals(1, page.logs.size());
        assertCreatedLog(page.logs.get(0));
        Map<String, String> expected = new TreeMap<>();
        expected.put("limit", "1");
        expected.put("cursor", "previous-0");
        Assert.assertEquals(expected, api.request(0).query);
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-bacen-payment-request/log", api.request(0).path);
        FakeApi.assertSigned(user, api.request(0));
    }

    @Test
    public void testLogErrorsDecodeCodeAndMessage() throws Exception {
        api.reset(FakeApi.Reply.ok(logWithErrors("[{\"code\": \"invalidAccountNumber\", \"message\": \"bad account\"}]")));

        StrBacenPaymentRequest.Log log = StrBacenPaymentRequest.Log.get(logId, user);

        Assert.assertEquals(1, log.errors.size());
        Assert.assertEquals("invalidAccountNumber", log.errors.get(0).code);
        Assert.assertEquals("bad account", log.errors.get(0).message);
    }

    // The format of the errors in a real log is not confirmed yet: the contract says objects with a code and a
    // message, and the fixtures only carry an empty list. An element of another shape makes the whole read fail.
    @Test
    public void testLogErrorsThatAreNotObjectsMakeTheReadFail() throws Exception {
        api.reset(FakeApi.Reply.ok(logWithErrors("[\"invalidAccountNumber\"]")));

        Throwable error = Outcomes.thrownBy(() -> StrBacenPaymentRequest.Log.get(logId, user));

        Assert.assertTrue(error instanceof RuntimeException);
        Assert.assertFalse(error instanceof InputErrors);
    }

    @Test
    public void testLogGetFailuresAreNotRefusals() throws Exception {
        Outcomes.assertCallFailures(api, () -> StrBacenPaymentRequest.Log.get(logId, user), false);
    }

    @Test
    public void testLogPageFailuresAreNotRefusals() throws Exception {
        Outcomes.assertCallFailures(api, () -> StrBacenPaymentRequest.Log.page(new HashMap<String, Object>(), user), false);
    }

    @Test
    public void testLogQueryFailuresEndTheIterationOnlyOnTheNetwork() throws Exception {
        Outcomes.assertStreamFailures(api, () -> StrBacenPaymentRequest.Log.query(new HashMap<String, Object>(), user));
    }

    // ---- helpers ----

    private static String entityJson() throws Exception {
        return new JsonParser().parse(FakeApi.fixture(slug, "GET /v2/str-bacen-payment-request/:id")).getAsJsonObject()
            .get("request").toString();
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
        JsonObject body = new JsonParser().parse(FakeApi.fixture(slug, "GET /v2/str-bacen-payment-request/log/:id")).getAsJsonObject();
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

    private static void assertSettled(StrBacenPaymentRequest request) {
        Assert.assertEquals(Long.valueOf(12050), request.amount);
        Assert.assertEquals("20018183202201010000007", request.bacenId);
        Assert.assertEquals("SLB20220101000000007", request.endToEndId);
        Assert.assertNull(request.referenceId);
        Assert.assertNull(request.referenceTaxId);
        Assert.assertEquals("2022-01-10T23:59:59.999999+00:00", request.due);
        Assert.assertEquals("STR fee", request.description);
        Assert.assertEquals("financialStrFee", request.reason);
        Assert.assertNull(request.accountNumber);
        Assert.assertNull(request.accountType);
        Assert.assertNull(request.branchCode);
        Assert.assertEquals("20018183", request.bankCode);
        Assert.assertEquals("20.018.183/0001-80", request.taxId);
        Assert.assertEquals("created", request.status);
        Assert.assertEquals("2022-01-01T00:00:00.000000+00:00", request.created);
        Assert.assertEquals("2022-01-01T00:00:00.000000+00:00", request.updated);
        Assert.assertEquals("5981626624917504", request.id);
    }

    private static void assertCreatedLog(StrBacenPaymentRequest.Log log) {
        Assert.assertEquals(logId, log.id);
        Assert.assertEquals("created", log.type);
        Assert.assertEquals("2022-01-01T00:00:02.000000+00:00", log.created);
        Assert.assertTrue(log.errors.isEmpty());
        assertSettled(log.request);
    }
}
