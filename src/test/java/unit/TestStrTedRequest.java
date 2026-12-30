package unit;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.starkcore.error.InputErrors;
import com.starkinfra.StrTedRequest;
import com.starkinfra.User;
import com.starkinfra.utils.Generator;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;


// Runs against FakeApi: no real network, no environment variables.
public class TestStrTedRequest {

    private static final String slug = "str-ted-request";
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
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/str-ted-request/:id")));

        StrTedRequest request = StrTedRequest.get("5155165527080960", user);

        Assert.assertEquals(1, api.requestCount());
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-ted-request/5155165527080960", api.request(0).path);
        Assert.assertEquals(new TreeMap<String, String>(), api.request(0).query);
        FakeApi.assertSigned(user, api.request(0));
        assertSettledRequest(request);
    }

    @Test
    public void testCreateSendsTheEnvelopeAndParsesTheReply() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "POST /v2/str-ted-request")));
        StrTedRequest input = new StrTedRequest(
            150000L, "my-ted-1", "76543-8", "1234", "checking", "Jamie Lannister", "012.345.678-90", "341",
            "12345-6", "0001", "checking", "Arya Stark", "123.456.789-09", "Invoice 1234",
            new String[] {"invoice-1234"}, null, null, null, null, null, null, null, null, null, null
        );

        List<StrTedRequest> requests = StrTedRequest.create(Arrays.asList(input), user);

        Assert.assertEquals(1, api.requestCount());
        FakeApi.Recorded sent = api.request(0);
        Assert.assertEquals("POST", sent.method);
        Assert.assertEquals("/v2/str-ted-request", sent.path);
        FakeApi.assertSigned(user, sent);
        Assert.assertEquals(new JsonParser().parse("{\"requests\": [" + expectedElement() + "]}"), new JsonParser().parse(sent.body));
        Assert.assertEquals(1, requests.size());
        StrTedRequest created = requests.get(0);
        Assert.assertEquals("created", created.status);
        Assert.assertNull(created.bacenId);
        Assert.assertNull(created.endToEndId);
        Assert.assertEquals("5155165527080960", created.id);
        Assert.assertEquals("out", created.flow);
        Assert.assertEquals("60701190", created.receiverBankCode);
    }

    @Test
    public void testCreateFromMapsConvertsAnIntegerAmountToLong() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "POST /v2/str-ted-request")));
        Map<String, Object> asInteger = inputMap();
        asInteger.put("amount", 150000);
        Map<String, Object> asLong = inputMap();
        asLong.put("amount", 150000L);

        StrTedRequest.create(Arrays.asList(asInteger, asLong), user);

        JsonArray sent = new JsonParser().parse(api.request(0).body).getAsJsonObject().get("requests").getAsJsonArray();
        Assert.assertEquals(2, sent.size());
        for (JsonElement element : sent) {
            Assert.assertEquals(new JsonParser().parse(expectedElement()), element);
        }
    }

    @Test
    public void testMapWithAnUnknownKeyIsRefusedBeforeAnyRequest() throws Exception {
        Map<String, Object> data = inputMap();
        data.put("reason", "customerRequest");

        Throwable error = Outcomes.thrownBy(() -> StrTedRequest.create(Arrays.asList(data), user));

        Assert.assertEquals("Unknown parameters used in constructor: [reason]", error.getMessage());
        Assert.assertEquals(0, api.requestCount());
    }

    @Test
    public void testMapWithADoubleAmountFailsInsteadOfTruncating() throws Exception {
        Map<String, Object> data = inputMap();
        data.put("amount", 100.5);

        Throwable error = Outcomes.thrownBy(() -> StrTedRequest.create(Arrays.asList(data), user));

        Assert.assertTrue(error instanceof ClassCastException);
        Assert.assertEquals(0, api.requestCount());
    }

    @Test
    public void testCreateRefusesAnUnknownType() throws Exception {
        Throwable error = Outcomes.thrownBy(() -> StrTedRequest.create(Arrays.asList("text"), user));

        Assert.assertTrue(error.getMessage().contains("use StrTedRequest or HashMap"));
        Assert.assertEquals(0, api.requestCount());
    }

    @Test
    public void testQuerySendsEveryFilter() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/str-ted-request")));
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 3);
        params.put("after", "2022-01-01");
        params.put("before", "2022-01-02");
        params.put("status", Arrays.asList("success", "failed"));
        params.put("ids", new String[] {"5155165527080960", "5718398139318272"});
        params.put("endToEndIds", Arrays.asList("STR20220101000000001"));
        params.put("externalIds", Arrays.asList("my-ted-1", "my-ted-2"));
        params.put("tags", Arrays.asList("invoice-1234"));

        List<StrTedRequest> requests = drain(StrTedRequest.query(params, user));

        Assert.assertEquals(1, api.requestCount());
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-ted-request", api.request(0).path);
        FakeApi.assertSigned(user, api.request(0));
        Map<String, String> expected = new TreeMap<>();
        expected.put("limit", "3");
        expected.put("after", "2022-01-01");
        expected.put("before", "2022-01-02");
        expected.put("status", "success,failed");
        expected.put("ids", "5155165527080960,5718398139318272");
        expected.put("endToEndIds", "STR20220101000000001");
        expected.put("externalIds", "my-ted-1,my-ted-2");
        expected.put("tags", "invoice-1234");
        Assert.assertEquals(expected, api.request(0).query);
        Assert.assertEquals(1, requests.size());
        assertSettledRequest(requests.get(0));
    }

    @Test
    public void testQueryFollowsTheCursorInPagesOfAtMost100() throws Exception {
        api.reset(
            FakeApi.Reply.ok(listBody("requests", "next-1", requestJson())),
            FakeApi.Reply.ok(listBody("requests", null, requestJson()))
        );
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 150);

        List<StrTedRequest> requests = drain(StrTedRequest.query(params, user));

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

        Generator<StrTedRequest> requests = StrTedRequest.query(params, user);

        Assert.assertEquals(0, api.requestCount());
        Throwable error = Outcomes.thrownBy(() -> drain(requests));
        Assert.assertTrue(error instanceof ClassCastException);
        Assert.assertEquals(0, api.requestCount());
    }

    @Test
    public void testPageReturnsTheCursor() throws Exception {
        api.reset(FakeApi.Reply.ok(listBody("requests", "next-1", requestJson())));
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 2);
        params.put("cursor", "previous-0");
        params.put("externalIds", Arrays.asList("my-ted-1"));

        StrTedRequest.Page page = StrTedRequest.page(params, user);

        Assert.assertEquals("next-1", page.cursor);
        Assert.assertEquals(1, page.requests.size());
        assertSettledRequest(page.requests.get(0));
        Map<String, String> expected = new TreeMap<>();
        expected.put("limit", "2");
        expected.put("cursor", "previous-0");
        expected.put("externalIds", "my-ted-1");
        Assert.assertEquals(expected, api.request(0).query);
        Assert.assertEquals("/v2/str-ted-request", api.request(0).path);
        Assert.assertEquals("GET", api.request(0).method);
        FakeApi.assertSigned(user, api.request(0));
    }

    @Test
    public void testPageOfTheLastPageHasNoCursor() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/str-ted-request")));

        StrTedRequest.Page page = StrTedRequest.page(new HashMap<String, Object>(), user);

        Assert.assertNull(page.cursor);
        Assert.assertEquals(1, page.requests.size());
        Assert.assertEquals(new TreeMap<String, String>(), api.request(0).query);
    }

    @Test
    public void testCreateFailuresAreNotRefusals() throws Exception {
        Outcomes.assertCallFailures(api, () -> StrTedRequest.create(Arrays.asList(inputMap()), user), true);
    }

    @Test
    public void testCreateRepeatedExternalIdIsARefusalThatMeansTheEntityExists() throws Exception {
        api.reset(FakeApi.Reply.status(400, "{\"errors\": [{\"code\": \"repeatedExternalId\", \"message\": \"exists\"}]}"));

        Throwable error = Outcomes.thrownBy(() -> StrTedRequest.create(Arrays.asList(inputMap()), user));

        Assert.assertTrue(error instanceof InputErrors);
        Assert.assertEquals("repeatedExternalId", ((InputErrors) error).errors.get(0).code);
        Assert.assertEquals(1, api.requestCount());
    }

    @Test
    public void testGetFailuresAreNotRefusals() throws Exception {
        Outcomes.assertCallFailures(api, () -> StrTedRequest.get("5155165527080960", user), false);
    }

    @Test
    public void testPageFailuresAreNotRefusals() throws Exception {
        Outcomes.assertCallFailures(api, () -> StrTedRequest.page(new HashMap<String, Object>(), user), false);
    }

    @Test
    public void testQueryFailuresEndTheIterationOnlyOnTheNetwork() throws Exception {
        Outcomes.assertStreamFailures(api, () -> StrTedRequest.query(new HashMap<String, Object>(), user));
    }

    @Test
    public void testAGzipResponseIsDecoded() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/str-ted-request/:id")).gzip());

        StrTedRequest request = StrTedRequest.get("5155165527080960", user);

        assertSettledRequest(request);
        Assert.assertEquals("gzip", api.request(0).header("accept-encoding"));
    }

    @Test
    public void testMetadataNumbersArriveAsDouble() throws Exception {
        JsonObject body = new JsonParser().parse(FakeApi.fixture(slug, "GET /v2/str-ted-request/:id")).getAsJsonObject();
        JsonObject metadata = new JsonObject();
        metadata.addProperty("courtName", "Court 1");
        metadata.addProperty("courtCaseNumber", 1500);
        body.get("request").getAsJsonObject().add("metadata", metadata);
        api.reset(FakeApi.Reply.ok(body.toString()));

        StrTedRequest request = StrTedRequest.get("5155165527080960", user);

        Assert.assertEquals("Court 1", request.metadata.get("courtName"));
        Assert.assertEquals(Double.valueOf(1500), request.metadata.get("courtCaseNumber"));
    }

    // ---- Log ----

    @Test
    public void testLogGet() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/str-ted-request/log/:id")));

        StrTedRequest.Log log = StrTedRequest.Log.get(logId, user);

        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-ted-request/log/" + logId, api.request(0).path);
        FakeApi.assertSigned(user, api.request(0));
        assertSuccessLog(log);
    }

    @Test
    public void testLogQuerySendsEveryFilter() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/str-ted-request/log")));
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 2);
        params.put("after", "2022-01-01");
        params.put("before", "2022-01-02");
        params.put("types", Arrays.asList("success", "failed"));
        params.put("requestIds", Arrays.asList("5155165527080960"));

        List<StrTedRequest.Log> logs = drain(StrTedRequest.Log.query(params, user));

        Assert.assertEquals("/v2/str-ted-request/log", api.request(0).path);
        Assert.assertEquals("GET", api.request(0).method);
        Map<String, String> expected = new TreeMap<>();
        expected.put("limit", "2");
        expected.put("after", "2022-01-01");
        expected.put("before", "2022-01-02");
        expected.put("types", "success,failed");
        expected.put("requestIds", "5155165527080960");
        Assert.assertEquals(expected, api.request(0).query);
        FakeApi.assertSigned(user, api.request(0));
        Assert.assertEquals(1, logs.size());
        assertSuccessLog(logs.get(0));
    }

    @Test
    public void testLogPageReturnsTheCursor() throws Exception {
        JsonObject body = new JsonParser().parse(FakeApi.fixture(slug, "GET /v2/str-ted-request/log")).getAsJsonObject();
        body.addProperty("cursor", "next-1");
        api.reset(FakeApi.Reply.ok(body.toString()));
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 1);
        params.put("cursor", "previous-0");

        StrTedRequest.Log.Page page = StrTedRequest.Log.page(params, user);

        Assert.assertEquals("next-1", page.cursor);
        Assert.assertEquals(1, page.logs.size());
        assertSuccessLog(page.logs.get(0));
        Map<String, String> expected = new TreeMap<>();
        expected.put("limit", "1");
        expected.put("cursor", "previous-0");
        Assert.assertEquals(expected, api.request(0).query);
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-ted-request/log", api.request(0).path);
        FakeApi.assertSigned(user, api.request(0));
    }

    @Test
    public void testLogErrorsDecodeCodeAndMessage() throws Exception {
        api.reset(FakeApi.Reply.ok(logWithErrors("[{\"code\": \"invalidAccountNumber\", \"message\": \"bad account\"}]")));

        StrTedRequest.Log log = StrTedRequest.Log.get(logId, user);

        Assert.assertEquals(1, log.errors.size());
        Assert.assertEquals("invalidAccountNumber", log.errors.get(0).code);
        Assert.assertEquals("bad account", log.errors.get(0).message);
    }

    // The format of the errors in a real log is not confirmed yet: the contract says objects with a code and a
    // message, and the fixtures only carry an empty list. An element of another shape makes the whole read fail.
    @Test
    public void testLogErrorsThatAreNotObjectsMakeTheReadFail() throws Exception {
        api.reset(FakeApi.Reply.ok(logWithErrors("[\"invalidAccountNumber\"]")));

        Throwable error = Outcomes.thrownBy(() -> StrTedRequest.Log.get(logId, user));

        Assert.assertTrue(error instanceof RuntimeException);
        Assert.assertFalse(error instanceof InputErrors);
    }

    @Test
    public void testLogGetFailuresAreNotRefusals() throws Exception {
        Outcomes.assertCallFailures(api, () -> StrTedRequest.Log.get(logId, user), false);
    }

    @Test
    public void testLogPageFailuresAreNotRefusals() throws Exception {
        Outcomes.assertCallFailures(api, () -> StrTedRequest.Log.page(new HashMap<String, Object>(), user), false);
    }

    @Test
    public void testLogQueryFailuresEndTheIterationOnlyOnTheNetwork() throws Exception {
        Outcomes.assertStreamFailures(api, () -> StrTedRequest.Log.query(new HashMap<String, Object>(), user));
    }

    // ---- the simulated transport ----

    @Test
    public void testTheSimulatedTransportInterceptsAndRestoresTheJvmDefaults() throws Exception {
        api.close();
        ProxySelector selectorBefore = ProxySelector.getDefault();
        String trustBefore = System.getProperty("javax.net.ssl.trustStore");
        String passwordBefore = System.getProperty("javax.net.ssl.trustStorePassword");
        String typeBefore = System.getProperty("javax.net.ssl.trustStoreType");
        FakeApi second = FakeApi.start(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/str-ted-request/:id")));
        try {
            assertSettledRequest(StrTedRequest.get("5155165527080960", user));
            Assert.assertEquals(1, second.tunnelCount());
            Assert.assertEquals(1, second.requestCount());
            Assert.assertNotSame(selectorBefore, ProxySelector.getDefault());
            Assert.assertNotNull(System.getProperty("javax.net.ssl.trustStore"));
        } finally {
            second.close();
        }
        Assert.assertSame(selectorBefore, ProxySelector.getDefault());
        Assert.assertEquals(trustBefore, System.getProperty("javax.net.ssl.trustStore"));
        Assert.assertEquals(passwordBefore, System.getProperty("javax.net.ssl.trustStorePassword"));
        Assert.assertEquals(typeBefore, System.getProperty("javax.net.ssl.trustStoreType"));
        api = FakeApi.start(FakeApi.Reply.ok("{}"));
    }

    @Test
    public void testTwoSimulatedTransportsInARowEachWithItsOwnKeystore() throws Exception {
        api.close();
        for (int round = 0; round < 2; round++) {
            FakeApi fresh = FakeApi.startWithNewKeystore(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/str-ted-request/:id")));
            try {
                assertSettledRequest(StrTedRequest.get("5155165527080960", user));
                Assert.assertEquals(1, fresh.requestCount());
            } finally {
                fresh.close();
            }
        }
        api = FakeApi.start(FakeApi.Reply.ok("{}"));
    }

    @Test
    public void testTheTimeoutHookIsRestored() throws Exception {
        api.setTimeoutSeconds(1);
        api.close();

        java.lang.reflect.Field field = Class.forName("com.starkinfra.utils.Rest").getDeclaredField("timeout");
        field.setAccessible(true);
        Assert.assertEquals(Integer.valueOf(15), field.get(null));
        api = FakeApi.start(FakeApi.Reply.ok("{}"));
    }

    // ---- helpers ----

    private static String expectedElement() {
        return
            "{\"amount\": 150000, \"externalId\": \"my-ted-1\", \"senderAccountNumber\": \"76543-8\","
                + " \"senderBranchCode\": \"1234\", \"senderAccountType\": \"checking\","
                + " \"senderName\": \"Jamie Lannister\", \"senderTaxId\": \"012.345.678-90\","
                + " \"receiverBankCode\": \"341\", \"receiverAccountNumber\": \"12345-6\","
                + " \"receiverBranchCode\": \"0001\", \"receiverAccountType\": \"checking\","
                + " \"receiverName\": \"Arya Stark\", \"receiverTaxId\": \"123.456.789-09\","
                + " \"description\": \"Invoice 1234\", \"tags\": [\"invoice-1234\"]}";
    }

    private static Map<String, Object> inputMap() {
        Map<String, Object> data = new HashMap<>();
        data.put("amount", 150000L);
        data.put("externalId", "my-ted-1");
        data.put("senderAccountNumber", "76543-8");
        data.put("senderBranchCode", "1234");
        data.put("senderAccountType", "checking");
        data.put("senderName", "Jamie Lannister");
        data.put("senderTaxId", "012.345.678-90");
        data.put("receiverBankCode", "341");
        data.put("receiverAccountNumber", "12345-6");
        data.put("receiverBranchCode", "0001");
        data.put("receiverAccountType", "checking");
        data.put("receiverName", "Arya Stark");
        data.put("receiverTaxId", "123.456.789-09");
        data.put("description", "Invoice 1234");
        data.put("tags", new String[] {"invoice-1234"});
        return data;
    }

    private static String requestJson() throws Exception {
        return new JsonParser().parse(FakeApi.fixture(slug, "GET /v2/str-ted-request/:id")).getAsJsonObject()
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
        JsonObject body = new JsonParser().parse(FakeApi.fixture(slug, "GET /v2/str-ted-request/log/:id")).getAsJsonObject();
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

    private static void assertSettledRequest(StrTedRequest request) {
        Assert.assertEquals("5155165527080960", request.id);
        Assert.assertEquals(Long.valueOf(150000), request.amount);
        Assert.assertEquals("my-ted-1", request.externalId);
        Assert.assertEquals("success", request.status);
        Assert.assertEquals("Invoice 1234", request.description);
        Assert.assertEquals("765438", request.senderAccountNumber);
        Assert.assertEquals("1234", request.senderBranchCode);
        Assert.assertEquals("checking", request.senderAccountType);
        Assert.assertEquals("Jamie Lannister", request.senderName);
        Assert.assertEquals("012.345.678-90", request.senderTaxId);
        Assert.assertEquals("20018183", request.senderBankCode);
        Assert.assertEquals("123456", request.receiverAccountNumber);
        Assert.assertEquals("0001", request.receiverBranchCode);
        Assert.assertEquals("checking", request.receiverAccountType);
        Assert.assertEquals("Arya Stark", request.receiverName);
        Assert.assertEquals("123.456.789-09", request.receiverTaxId);
        Assert.assertEquals("60701190", request.receiverBankCode);
        Assert.assertEquals("20018183202201010000001", request.bacenId);
        Assert.assertEquals("STR20220101000000001", request.endToEndId);
        Assert.assertEquals("out", request.flow);
        Assert.assertEquals("20018183", request.bankCode);
        Assert.assertArrayEquals(new String[] {"invoice-1234"}, request.tags);
        Assert.assertTrue(request.metadata.isEmpty());
        Assert.assertEquals("2022-01-01T00:00:00.000000+00:00", request.created);
        Assert.assertEquals("2022-01-01T00:00:02.000000+00:00", request.updated);
    }

    private static void assertSuccessLog(StrTedRequest.Log log) {
        Assert.assertEquals(logId, log.id);
        Assert.assertEquals("success", log.type);
        Assert.assertEquals("2022-01-01T00:00:02.000000+00:00", log.created);
        Assert.assertTrue(log.errors.isEmpty());
        assertSettledRequest(log.request);
    }
}
