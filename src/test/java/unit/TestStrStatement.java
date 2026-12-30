package unit;

import com.google.gson.JsonArray;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.starkcore.error.InputErrors;
import com.starkcore.error.InternalServerError;
import com.starkcore.error.StarkError;
import com.starkcore.error.UnknownError;
import com.starkinfra.StrStatement;
import com.starkinfra.User;
import com.starkinfra.utils.Generator;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;


// Runs against FakeApi: no real network, no environment variables.
public class TestStrStatement {

    private static final String slug = "str-statement";
    private static final String entityId = "9902000000000001";
    private static final String csvText = "id,amount\n1,100\n2,200\n";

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
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "POST /v2/str-statement")));
        StrStatement input = new StrStatement(
            "settlement", "2022-01-01T00:00:00+00:00", "2022-01-01T23:59:59+00:00",
            null, null, null, null, null, null, null, null
        );

        StrStatement statement = StrStatement.create(input, user);

        Assert.assertEquals(1, api.requestCount());
        FakeApi.Recorded sent = api.request(0);
        Assert.assertEquals("POST", sent.method);
        Assert.assertEquals("/v2/str-statement", sent.path);
        FakeApi.assertSigned(user, sent);
        Assert.assertEquals(new JsonParser().parse(expectedBody()), new JsonParser().parse(sent.body));
        Assert.assertEquals("9902000000000001", statement.id);
        Assert.assertEquals("settlement", statement.type);
        Assert.assertEquals("created", statement.status);
        Assert.assertNull(statement.initialBalance);
        Assert.assertNull(statement.finalBalance);
        Assert.assertEquals(Integer.valueOf(0), statement.transactionCount);
        Assert.assertEquals(Integer.valueOf(0), statement.chunkCount);
    }

    @Test
    public void testCreateFromAMapSendsTheSameBody() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "POST /v2/str-statement")));
        Map<String, Object> data = new HashMap<>();
        data.put("type", "settlement");
        data.put("after", "2022-01-01T00:00:00+00:00");
        data.put("before", "2022-01-01T23:59:59+00:00");

        StrStatement.create(new StrStatement(data), user);

        Assert.assertEquals(new JsonParser().parse(expectedBody()), new JsonParser().parse(api.request(0).body));
    }

    // The SDK does not rewrite the window: a date without time reaches the API as written, and the API judges it.
    @Test
    public void testTheWindowIsSentWithTheExactTextReceived() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "POST /v2/str-statement")));

        StrStatement.create(new StrStatement(
            "electronic", "2022-01-01", "2022-01-01 23:59",
            null, null, null, null, null, null, null, null
        ), user);

        JsonObject sent = new JsonParser().parse(api.request(0).body).getAsJsonObject();
        Assert.assertEquals(3, sent.entrySet().size());
        Assert.assertEquals("electronic", sent.get("type").getAsString());
        Assert.assertEquals("2022-01-01", sent.get("after").getAsString());
        Assert.assertEquals("2022-01-01 23:59", sent.get("before").getAsString());
    }

    @Test
    public void testMapWithAnUnknownKeyIsRefusedBeforeAnyRequest() throws Exception {
        Map<String, Object> data = new HashMap<>();
        data.put("type", "settlement");
        data.put("reason", "audit");

        Throwable error = Outcomes.thrownBy(() -> StrStatement.create(new StrStatement(data), user));

        Assert.assertEquals("Unknown parameters used in constructor: [reason]", error.getMessage());
        Assert.assertEquals(0, api.requestCount());
    }

    @Test
    public void testCreateFailuresAreNotRefusals() throws Exception {
        Outcomes.assertCallFailures(api, () -> StrStatement.create(input(), user), true);
    }

    @Test
    public void testGet() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/str-statement/:id")));

        StrStatement statement = StrStatement.get(entityId, user);

        Assert.assertEquals(1, api.requestCount());
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-statement/" + entityId, api.request(0).path);
        Assert.assertEquals(new TreeMap<String, String>(), api.request(0).query);
        FakeApi.assertSigned(user, api.request(0));
        assertSuccessful(statement);
    }

    @Test
    public void testQuerySendsTheLimit() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/str-statement")));
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 3);

        List<StrStatement> statements = drain(StrStatement.query(params, user));

        Assert.assertEquals(1, api.requestCount());
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-statement", api.request(0).path);
        FakeApi.assertSigned(user, api.request(0));
        Map<String, String> expected = new TreeMap<>();
        expected.put("limit", "3");
        Assert.assertEquals(expected, api.request(0).query);
        Assert.assertEquals(1, statements.size());
        assertSuccessful(statements.get(0));
    }

    @Test
    public void testQueryFollowsTheCursorInPagesOfAtMost100() throws Exception {
        api.reset(
            FakeApi.Reply.ok(listBody("next-1", entityJson())),
            FakeApi.Reply.ok(listBody(null, entityJson()))
        );
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 150);

        List<StrStatement> statements = drain(StrStatement.query(params, user));

        Assert.assertEquals(2, statements.size());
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

        Generator<StrStatement> statements = StrStatement.query(params, user);

        Assert.assertEquals(0, api.requestCount());
        Throwable error = Outcomes.thrownBy(() -> drain(statements));
        Assert.assertTrue(error instanceof ClassCastException);
        Assert.assertEquals(0, api.requestCount());
    }

    @Test
    public void testPageReturnsTheCursor() throws Exception {
        api.reset(FakeApi.Reply.ok(listBody("next-1", entityJson())));
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 2);
        params.put("cursor", "previous-0");

        StrStatement.Page page = StrStatement.page(params, user);

        Assert.assertEquals("next-1", page.cursor);
        Assert.assertEquals(1, page.statements.size());
        assertSuccessful(page.statements.get(0));
        Map<String, String> expected = new TreeMap<>();
        expected.put("limit", "2");
        expected.put("cursor", "previous-0");
        Assert.assertEquals(expected, api.request(0).query);
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-statement", api.request(0).path);
        FakeApi.assertSigned(user, api.request(0));
    }

    @Test
    public void testPageOfTheLastPageHasNoCursor() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/str-statement")));

        StrStatement.Page page = StrStatement.page(new HashMap<String, Object>(), user);

        Assert.assertNull(page.cursor);
        Assert.assertEquals(1, page.statements.size());
        Assert.assertEquals(new TreeMap<String, String>(), api.request(0).query);
    }

    @Test
    public void testGetFailuresAreNotRefusals() throws Exception {
        Outcomes.assertCallFailures(api, () -> StrStatement.get(entityId, user), false);
    }

    @Test
    public void testPageFailuresAreNotRefusals() throws Exception {
        Outcomes.assertCallFailures(api, () -> StrStatement.page(new HashMap<String, Object>(), user), false);
    }

    @Test
    public void testQueryFailuresEndTheIterationOnlyOnTheNetwork() throws Exception {
        Outcomes.assertStreamFailures(api, () -> StrStatement.query(new HashMap<String, Object>(), user));
    }

    @Test
    public void testCsvRequestsTheCsvPathAndReturnsTheBytesAsReceived() throws Exception {
        api.reset(FakeApi.Reply.ok(csvText));

        byte[] bytes = readAll(StrStatement.csv(entityId, user));

        Assert.assertEquals(1, api.requestCount());
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-statement/" + entityId + "/csv", api.request(0).path);
        Assert.assertEquals(new TreeMap<String, String>(), api.request(0).query);
        FakeApi.assertSigned(user, api.request(0));
        Assert.assertArrayEquals(csvText.getBytes(StandardCharsets.UTF_8), bytes);
    }

    @Test
    public void testChunkRequestsTheChunkPathAndReturnsTheBytesAsReceived() throws Exception {
        api.reset(FakeApi.Reply.ok(csvText));

        byte[] bytes = readAll(StrStatement.chunk(entityId, 2, user));

        Assert.assertEquals(1, api.requestCount());
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-statement/" + entityId + "/chunk/2", api.request(0).path);
        Assert.assertEquals(new TreeMap<String, String>(), api.request(0).query);
        FakeApi.assertSigned(user, api.request(0));
        Assert.assertArrayEquals(csvText.getBytes(StandardCharsets.UTF_8), bytes);
    }

    // A gzip file served without Content-Encoding is just a body: it reaches the caller still compressed, byte for byte.
    @Test
    public void testGzipBytesWithoutContentEncodingArriveIntact() throws Exception {
        FakeApi.Reply reply = FakeApi.Reply.ok(csvText).gzip();
        reply.headers.remove("Content-Encoding");
        byte[] compressed = reply.body;
        Assert.assertEquals((byte) 0x1f, compressed[0]);
        Assert.assertEquals((byte) 0x8b, compressed[1]);

        api.reset(reply);
        Assert.assertArrayEquals(compressed, readAll(StrStatement.csv(entityId, user)));
        api.reset(reply);
        Assert.assertArrayEquals(compressed, readAll(StrStatement.chunk(entityId, 1, user)));
    }

    // The HTTP client asked for gzip and undoes it by itself when the server says Content-Encoding: gzip.
    @Test
    public void testContentEncodingGzipIsDecompressedByTheHttpClient() throws Exception {
        api.reset(FakeApi.Reply.ok(csvText).gzip());
        Assert.assertArrayEquals(csvText.getBytes(StandardCharsets.UTF_8), readAll(StrStatement.csv(entityId, user)));
        Assert.assertEquals("gzip", api.request(0).header("Accept-Encoding"));

        api.reset(FakeApi.Reply.ok(csvText).gzip());
        Assert.assertArrayEquals(csvText.getBytes(StandardCharsets.UTF_8), readAll(StrStatement.chunk(entityId, 1, user)));
    }

    @Test
    public void testCsvFailuresAreNotRefusals() throws Exception {
        assertDownloadFailures(() -> StrStatement.csv(entityId, user));
    }

    @Test
    public void testChunkFailuresAreNotRefusals() throws Exception {
        assertDownloadFailures(() -> StrStatement.chunk(entityId, 1, user));
    }

    // A download has no JSON envelope, so a 200 is just bytes; every other outcome is the same as in the other calls.
    private void assertDownloadFailures(Outcomes.Call call) throws Exception {
        api.reset(FakeApi.Reply.status(400, "{\"errors\": [{\"code\": \"invalidStatus\", \"message\": \"not ready\"}]}"));
        InputErrors refusal = (InputErrors) Outcomes.thrownBy(call);
        Assert.assertEquals(1, refusal.errors.size());
        Assert.assertEquals("invalidStatus", refusal.errors.get(0).code);

        api.reset(FakeApi.Reply.status(400, "<html>bad request</html>"));
        Outcomes.assertNoCodes((InputErrors) Outcomes.thrownBy(call));
        api.reset(FakeApi.Reply.status(400, "{\"errors\": []}"));
        Outcomes.assertNoCodes((InputErrors) Outcomes.thrownBy(call));
        api.reset(FakeApi.Reply.status(400, ""));
        Outcomes.assertNoCodes((InputErrors) Outcomes.thrownBy(call));

        api.reset(FakeApi.Reply.status(500, "{}"));
        Assert.assertTrue(Outcomes.thrownBy(call) instanceof InternalServerError);
        for (int status : new int[] {502, 503}) {
            api.reset(FakeApi.Reply.status(status, "{}"));
            Assert.assertTrue("status " + status, Outcomes.thrownBy(call) instanceof UnknownError);
        }

        api.reset(FakeApi.Reply.status(201, "{}"));
        Throwable twoXx = Outcomes.thrownBy(call);
        Assert.assertFalse(twoXx instanceof StarkError);
        Assert.assertTrue(twoXx instanceof NullPointerException || twoXx instanceof AssertionError);

        api.reset(FakeApi.Reply.drop());
        Throwable dropped = Outcomes.thrownBy(call);
        Assert.assertTrue(dropped instanceof IOException);
        Assert.assertFalse(dropped instanceof SocketTimeoutException);

        api.setTimeoutSeconds(1);
        api.reset(FakeApi.Reply.delayed(4000, "{}"));
        Assert.assertTrue(Outcomes.thrownBy(call) instanceof SocketTimeoutException);
    }

    private static StrStatement input() throws Exception {
        Map<String, Object> data = new HashMap<>();
        data.put("type", "settlement");
        data.put("after", "2022-01-01T00:00:00+00:00");
        data.put("before", "2022-01-01T23:59:59+00:00");
        return new StrStatement(data);
    }

    private static String expectedBody() {
        return "{\"type\": \"settlement\", \"after\": \"2022-01-01T00:00:00+00:00\", \"before\": \"2022-01-01T23:59:59+00:00\"}";
    }

    private static String entityJson() throws Exception {
        return new JsonParser().parse(FakeApi.fixture(slug, "GET /v2/str-statement/:id")).getAsJsonObject()
            .get("statement").toString();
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
        body.add("statements", array);
        return body.toString();
    }

    private static byte[] readAll(InputStream stream) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] buffer = new byte[4096];
        int read;
        while ((read = stream.read(buffer)) != -1) {
            out.write(buffer, 0, read);
        }
        stream.close();
        return out.toByteArray();
    }

    private static <T> List<T> drain(Iterable<T> items) {
        List<T> list = new ArrayList<>();
        for (T item : items) {
            list.add(item);
        }
        return list;
    }

    private static void assertSuccessful(StrStatement statement) {
        Assert.assertEquals("9902000000000001", statement.id);
        Assert.assertEquals("settlement", statement.type);
        Assert.assertEquals("2022-01-01T00:00:00+00:00", statement.after);
        Assert.assertEquals("2022-01-01T23:59:59+00:00", statement.before);
        Assert.assertEquals("success", statement.status);
        Assert.assertEquals(Long.valueOf(199998765432L), statement.initialBalance);
        Assert.assertEquals(Long.valueOf(200003838226L), statement.finalBalance);
        Assert.assertEquals(Integer.valueOf(1428), statement.transactionCount);
        Assert.assertEquals(Integer.valueOf(3), statement.chunkCount);
        Assert.assertEquals("2022-01-01T00:00:00.000000+00:00", statement.created);
        Assert.assertEquals("2022-01-01T00:00:02.000000+00:00", statement.updated);
    }
}
