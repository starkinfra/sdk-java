import com.starkcore.user.User;
import com.starkinfra.Settings;
import com.starkinfra.StrInternalRequest;
import org.junit.After;
import org.junit.Assert;
import org.junit.Assume;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;


// Sandbox tests: they do nothing unless STR_SANDBOX=1, and create entities only with STR_SANDBOX_WRITES=1 as well.
public class TestStrInternalRequest {

    private User previousUser;

    @Before
    public void setUp() throws Exception {
        previousUser = Settings.user;
        Assume.assumeTrue("set STR_SANDBOX=1 to call the STR sandbox", "1".equals(System.getenv("STR_SANDBOX")));
        Settings.user = utils.User.defaultProject();
    }

    @After
    public void tearDown() {
        Settings.user = previousUser;
    }

    // These tests read with page: unlike query, it throws on a network failure instead of ending the iteration.
    @Test
    public void testPage() throws Exception {
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 2);

        StrInternalRequest.Page page = StrInternalRequest.page(params);

        Assert.assertTrue(page.requests.size() <= 2);
    }

    @Test
    public void testPageAndGet() throws Exception {
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 1);
        StrInternalRequest.Page page = StrInternalRequest.page(params);
        Assume.assumeFalse("no internal request in the sandbox", page.requests.isEmpty());

        StrInternalRequest request = StrInternalRequest.get(page.requests.get(0).id);

        Assert.assertEquals(page.requests.get(0).id, request.id);
    }

    @Test
    public void testCreate() throws Exception {
        Assume.assumeTrue("set STR_SANDBOX_WRITES=1 to create entities in the STR sandbox", "1".equals(System.getenv("STR_SANDBOX_WRITES")));

        List<StrInternalRequest> requests = StrInternalRequest.create(Arrays.asList(exampleData()));

        Assert.assertEquals(1, requests.size());
        Assert.assertEquals("created", requests.get(0).status);
    }

    static HashMap<String, Object> exampleData() throws Exception {
        HashMap<String, Object> data = new HashMap<>();
        data.put("amount", 100);
        data.put("externalId", UUID.randomUUID().toString());
        data.put("senderAccountType", "settlement");
        data.put("receiverAccountType", "instant");
        data.put("description", "Fund instant account");
        data.put("tags", new String[] {"treasury"});
        return data;
    }
}
