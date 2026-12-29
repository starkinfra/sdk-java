package unit;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.starkinfra.StrNotification;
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
public class TestStrNotification {

    private static final String slug = "str-notification";
    private static final String entityId = "4644337115725824";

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
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/str-notification/:id")));

        StrNotification notification = StrNotification.get(entityId, user);

        Assert.assertEquals(1, api.requestCount());
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-notification/" + entityId, api.request(0).path);
        Assert.assertEquals(new TreeMap<String, String>(), api.request(0).query);
        FakeApi.assertSigned(user, api.request(0));
        assertOpened(notification);
    }

    @Test
    public void testTheClassDeclaresNoCreate() throws Exception {
        for (Method method : StrNotification.class.getDeclaredMethods()) {
            Assert.assertFalse(method.getName(), method.getName().toLowerCase().contains("create"));
        }
    }

    @Test
    public void testQuerySendsEveryFilter() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/str-notification")));
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 3);
        params.put("after", "2022-01-01");
        params.put("before", "2022-01-02");
        params.put("ids", new String[] {entityId, "5981626624917504"});
        params.put("referenceDate", "2022-01-01");
        params.put("types", Arrays.asList("strOpen", "strClose"));

        List<StrNotification> notifications = drain(StrNotification.query(params, user));

        Assert.assertEquals(1, api.requestCount());
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-notification", api.request(0).path);
        FakeApi.assertSigned(user, api.request(0));
        Map<String, String> expected = new TreeMap<>();
        expected.put("limit", "3");
        expected.put("after", "2022-01-01");
        expected.put("before", "2022-01-02");
        expected.put("ids", entityId + ",5981626624917504");
        expected.put("referenceDate", "2022-01-01");
        expected.put("types", "strOpen,strClose");
        Assert.assertEquals(expected, api.request(0).query);
        Assert.assertEquals(1, notifications.size());
        assertOpened(notifications.get(0));
    }

    @Test
    public void testQueryFollowsTheCursorInPagesOfAtMost100() throws Exception {
        api.reset(
            FakeApi.Reply.ok(listBody("next-1", entityJson())),
            FakeApi.Reply.ok(listBody(null, entityJson()))
        );
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 150);

        List<StrNotification> notifications = drain(StrNotification.query(params, user));

        Assert.assertEquals(2, notifications.size());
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

        Generator<StrNotification> notifications = StrNotification.query(params, user);

        Assert.assertEquals(0, api.requestCount());
        Throwable error = Outcomes.thrownBy(() -> drain(notifications));
        Assert.assertTrue(error instanceof ClassCastException);
        Assert.assertEquals(0, api.requestCount());
    }

    @Test
    public void testPageReturnsTheCursor() throws Exception {
        api.reset(FakeApi.Reply.ok(listBody("next-1", entityJson())));
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 2);
        params.put("cursor", "previous-0");
        params.put("types", Arrays.asList("strOpen"));

        StrNotification.Page page = StrNotification.page(params, user);

        Assert.assertEquals("next-1", page.cursor);
        Assert.assertEquals(1, page.notifications.size());
        assertOpened(page.notifications.get(0));
        Map<String, String> expected = new TreeMap<>();
        expected.put("limit", "2");
        expected.put("cursor", "previous-0");
        expected.put("types", "strOpen");
        Assert.assertEquals(expected, api.request(0).query);
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-notification", api.request(0).path);
        FakeApi.assertSigned(user, api.request(0));
    }

    @Test
    public void testPageOfTheLastPageHasNoCursor() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, "GET /v2/str-notification")));

        StrNotification.Page page = StrNotification.page(new HashMap<String, Object>(), user);

        Assert.assertNull(page.cursor);
        Assert.assertEquals(1, page.notifications.size());
        Assert.assertEquals(new TreeMap<String, String>(), api.request(0).query);
    }

    // A strBalance notification publishes a balance in metadata: Gson reads every JSON number of an untyped map as a Double.
    @Test
    public void testANumberInMetadataArrivesAsADouble() throws Exception {
        JsonObject body = new JsonParser().parse(FakeApi.fixture(slug, "GET /v2/str-notification/:id")).getAsJsonObject();
        JsonObject notification = body.get("notification").getAsJsonObject();
        notification.addProperty("type", "strBalance");
        JsonObject metadata = new JsonObject();
        metadata.addProperty("balance", 1234);
        metadata.addProperty("account", "settlement");
        notification.add("metadata", metadata);
        api.reset(FakeApi.Reply.ok(body.toString()));

        StrNotification result = StrNotification.get(entityId, user);

        Assert.assertEquals("strBalance", result.type);
        Assert.assertEquals(Double.valueOf(1234), result.metadata.get("balance"));
        Assert.assertTrue(result.metadata.get("balance") instanceof Double);
        Assert.assertEquals("settlement", result.metadata.get("account"));
    }

    @Test
    public void testGetFailuresAreNotRefusals() throws Exception {
        Outcomes.assertCallFailures(api, () -> StrNotification.get(entityId, user), false);
    }

    @Test
    public void testPageFailuresAreNotRefusals() throws Exception {
        Outcomes.assertCallFailures(api, () -> StrNotification.page(new HashMap<String, Object>(), user), false);
    }

    @Test
    public void testQueryFailuresEndTheIterationOnlyOnTheNetwork() throws Exception {
        Outcomes.assertStreamFailures(api, () -> StrNotification.query(new HashMap<String, Object>(), user));
    }

    private static String entityJson() throws Exception {
        return new JsonParser().parse(FakeApi.fixture(slug, "GET /v2/str-notification/:id")).getAsJsonObject()
            .get("notification").toString();
    }

    private static String listBody(String cursor, String... items) {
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
        body.add("notifications", array);
        return body.toString();
    }

    private static <T> List<T> drain(Iterable<T> items) {
        List<T> list = new ArrayList<>();
        for (T item : items) {
            list.add(item);
        }
        return list;
    }

    private static void assertOpened(StrNotification notification) {
        Assert.assertEquals("4644337115725824", notification.id);
        Assert.assertEquals("20018183", notification.bankCode);
        Assert.assertEquals("strOpen", notification.type);
        Assert.assertEquals("STR session opened", notification.description);
        Assert.assertNotNull(notification.metadata);
        Assert.assertTrue(notification.metadata.isEmpty());
        Assert.assertEquals("2022-01-01", notification.referenceDate);
        Assert.assertEquals("2022-01-01T00:00:00.000000+00:00", notification.created);
        Assert.assertEquals("2022-01-01T00:00:00.000000+00:00", notification.updated);
    }
}
