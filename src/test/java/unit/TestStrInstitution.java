package unit;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.starkinfra.StrInstitution;
import com.starkinfra.User;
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
public class TestStrInstitution {

    private static final String slug = "str-institution";
    private static final String operation = "GET /v2/str-institution";
    private static final int bigCount = 10000;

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
    public void testQueryWithoutFilters() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, operation)));

        List<StrInstitution> institutions = drain(StrInstitution.query(user));

        Assert.assertEquals(1, api.requestCount());
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/str-institution", api.request(0).path);
        Assert.assertEquals(new TreeMap<String, String>(), api.request(0).query);
        FakeApi.assertSigned(user, api.request(0));
        Assert.assertEquals(1, institutions.size());
        Assert.assertEquals("341", institutions.get(0).code);
        Assert.assertEquals("60701190", institutions.get(0).ispb);
        Assert.assertEquals("ITA\u00da UNIBANCO S.A.", institutions.get(0).name);
        Assert.assertEquals("ITA\u00da UNIBANCO S.A.", institutions.get(0).fullName);
    }

    @Test
    public void testQuerySendsEveryFilter() throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, operation)));
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 50);
        params.put("codes", Arrays.asList("341", "001"));
        params.put("ispbs", new String[] {"60701190", "00000000"});
        params.put("search", "itau unibanco");

        drain(StrInstitution.query(params, user));

        Assert.assertEquals(1, api.requestCount());
        Assert.assertEquals("/v2/str-institution", api.request(0).path);
        Assert.assertEquals("GET", api.request(0).method);
        Map<String, String> expected = new TreeMap<String, String>();
        expected.put("limit", "50");
        expected.put("codes", "341,001");
        expected.put("ispbs", "60701190,00000000");
        expected.put("search", "itau unibanco");
        Assert.assertEquals(expected, new TreeMap<String, String>(api.request(0).query));
        Assert.assertTrue(api.request(0).rawQuery.contains("search=itau+unibanco"));
        FakeApi.assertSigned(user, api.request(0));
    }

    // One request carries the whole limit; the cursor in the answer is not followed and nothing is cut at 100.
    @Test
    public void testQueryReturnsTenThousandInstitutionsInOneRequest() throws Exception {
        api.reset(FakeApi.Reply.ok(bigBody()));
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", bigCount);

        List<StrInstitution> institutions = drain(StrInstitution.query(params, user));

        Assert.assertEquals(1, api.requestCount());
        Assert.assertEquals("10000", api.request(0).query.get("limit"));
        Assert.assertEquals(bigCount, institutions.size());
        Assert.assertEquals("code0", institutions.get(0).code);
        Assert.assertEquals("code9999", institutions.get(bigCount - 1).code);
    }

    @Test
    public void testQueryFailuresEndTheIterationOnlyOnTheNetwork() throws Exception {
        Outcomes.assertStreamFailures(api, () -> StrInstitution.query(user));
    }

    @Test
    public void testTheClassDeclaresOnlyQuery() throws Exception {
        Method[] methods = StrInstitution.class.getDeclaredMethods();
        Assert.assertTrue(methods.length > 0);
        for (Method method : methods) {
            if (method.isSynthetic()) {
                continue;
            }
            Assert.assertEquals("query", method.getName());
        }
    }

    private static String bigBody() throws Exception {
        JsonObject item = new JsonParser().parse(FakeApi.fixture(slug, operation)).getAsJsonObject()
                .get("institutions").getAsJsonArray().get(0).getAsJsonObject();
        JsonArray institutions = new JsonArray();
        for (int i = 0; i < bigCount; i++) {
            JsonObject copy = item.deepCopy();
            copy.addProperty("code", "code" + i);
            institutions.add(copy);
        }
        JsonObject body = new JsonObject();
        body.addProperty("cursor", "next-page-cursor");
        body.add("institutions", institutions);
        return body.toString();
    }

    private static <T> List<T> drain(Iterable<T> items) {
        List<T> list = new ArrayList<>();
        for (T item : items) {
            list.add(item);
        }
        return list;
    }
}
