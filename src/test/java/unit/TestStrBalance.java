package unit;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.starkinfra.StrBalance;
import com.starkinfra.User;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;


// Runs against FakeApi: no real network, no environment variables.
public class TestStrBalance {

    private static final String slug = "str-balance";
    private static final String operation = "GET /v2/str-balance";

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

    // The fixture has no cursor key: the iteration must end after a single request.
    @Test
    public void testQuerySendsASingleRequest() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, operation)));

        List<StrBalance> balances = drain(StrBalance.query(user));

        Assert.assertEquals(1, api.requestCount());
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-balance", api.request(0).path);
        Assert.assertEquals(new TreeMap<String, String>(), api.request(0).query);
        FakeApi.assertSigned(user, api.request(0));
        assertBalances(balances);
    }

    @Test
    public void testQueryWithANullCursorSendsASingleRequest() throws Exception {
        JsonObject body = new JsonParser().parse(FakeApi.fixture(slug, operation)).getAsJsonObject();
        body.add("cursor", com.google.gson.JsonNull.INSTANCE);
        api.reset(FakeApi.Reply.ok(body.toString()));

        List<StrBalance> balances = drain(StrBalance.query(user));

        Assert.assertEquals(1, api.requestCount());
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-balance", api.request(0).path);
        Assert.assertEquals(new TreeMap<String, String>(), api.request(0).query);
        FakeApi.assertSigned(user, api.request(0));
        assertBalances(balances);
    }

    @Test
    public void testQueryFailuresEndTheIterationOnlyOnTheNetwork() throws Exception {
        Outcomes.assertStreamFailures(api, () -> StrBalance.query(user));
    }

    @Test
    public void testTheClassDeclaresOnlyQuery() throws Exception {
        Method[] methods = StrBalance.class.getDeclaredMethods();
        Assert.assertTrue(methods.length > 0);
        for (Method method : methods) {
            if (method.isSynthetic()) {
                continue;
            }
            Assert.assertEquals("query", method.getName());
        }
    }

    private static <T> List<T> drain(Iterable<T> items) {
        List<T> list = new ArrayList<>();
        for (T item : items) {
            list.add(item);
        }
        return list;
    }

    private static void assertBalances(List<StrBalance> balances) {
        Assert.assertEquals(2, balances.size());

        StrBalance settlement = balances.get(0);
        Assert.assertEquals("9901000000000001", settlement.id);
        Assert.assertEquals(Long.valueOf(200003838226L), settlement.amount);
        Assert.assertEquals("settlement", settlement.type);
        Assert.assertEquals("BRL", settlement.currency);
        Assert.assertEquals("2022-01-01T00:00:00.000000+00:00", settlement.updated);

        StrBalance electronic = balances.get(1);
        Assert.assertEquals("9901000000000002", electronic.id);
        Assert.assertEquals(Long.valueOf(4512900000L), electronic.amount);
        Assert.assertEquals("electronic", electronic.type);
        Assert.assertEquals("BRL", electronic.currency);
        Assert.assertEquals("2022-01-01T00:00:00.000000+00:00", electronic.updated);
    }
}
