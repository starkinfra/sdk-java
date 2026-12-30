import com.starkcore.error.InputErrors;
import com.starkcore.user.User;
import com.starkinfra.Settings;
import com.starkinfra.StrExternalRequest;
import org.junit.After;
import org.junit.Assert;
import org.junit.Assume;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


// Sandbox tests: they do nothing unless STR_SANDBOX=1, and create entities only with STR_SANDBOX_WRITES=1 as well.
// The creation's externalId carries STR_SANDBOX_RUN_ID: repeat the value to resume an interrupted run, change it for a new one.
public class TestStrExternalRequest {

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

        StrExternalRequest.Page page = StrExternalRequest.page(params);

        Assert.assertTrue(page.requests.size() <= 2);
    }

    @Test
    public void testPageAndGet() throws Exception {
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 1);
        StrExternalRequest.Page page = StrExternalRequest.page(params);
        Assume.assumeFalse("no external request in the sandbox", page.requests.isEmpty());

        StrExternalRequest request = StrExternalRequest.get(page.requests.get(0).id);

        Assert.assertEquals(page.requests.get(0).id, request.id);
    }

    // A repeated run finds the request by its externalId and checks it instead of sending it again.
    @Test
    public void testCreate() throws Exception {
        Assume.assumeTrue("set STR_SANDBOX_WRITES=1 to create entities in the STR sandbox", "1".equals(System.getenv("STR_SANDBOX_WRITES")));
        String bankCode = utils.User.bankCode();
        Assume.assumeTrue("set SANDBOX_BANK_CODE to the bank code of the sandbox participant", bankCode != null && !bankCode.isEmpty());
        String runId = System.getenv("STR_SANDBOX_RUN_ID");
        Assume.assumeTrue("set STR_SANDBOX_RUN_ID to an id of this run, the same one to resume it", runId != null && !runId.isEmpty());
        HashMap<String, Object> data = exampleData(bankCode, "str-external-request-test-" + runId);
        if (findSent(data) != null) {
            return;
        }

        List<StrExternalRequest> requests;
        try {
            requests = StrExternalRequest.create(Arrays.asList(data));
        } catch (InputErrors e) {
            if (e.errors.stream().noneMatch(error -> "repeatedExternalId".equals(error.code))) {
                throw e;
            }
            Assert.assertNotNull("a repeatedExternalId must leave the external request findable", findSent(data));
            return;
        }

        Assert.assertEquals(1, requests.size());
        Assert.assertEquals("created", requests.get(0).status);
        Assert.assertEquals(data.get("externalId"), requests.get(0).externalId);
    }

    // Looks the request up with page, following the cursor, because a query ends silently on a network failure.
    private static StrExternalRequest findSent(HashMap<String, Object> data) throws Exception {
        HashMap<String, Object> params = new HashMap<>();
        params.put("externalIds", Arrays.asList(data.get("externalId")));
        List<StrExternalRequest> found = new ArrayList<>();
        String cursor = null;
        do {
            if (cursor != null) {
                params.put("cursor", cursor);
            }
            StrExternalRequest.Page page = StrExternalRequest.page(params);
            found.addAll(page.requests);
            Assert.assertTrue("one external request per externalId", found.size() <= 1);
            cursor = page.cursor;
        } while (cursor != null && !cursor.isEmpty());
        if (found.isEmpty()) {
            return null;
        }
        StrExternalRequest request = found.get(0);
        Assert.assertEquals(data.get("externalId"), request.externalId);
        Assert.assertEquals(data.get("amount"), request.amount);
        Assert.assertEquals(((String) data.get("accountNumber")).replaceAll("\\D", ""), request.accountNumber.replaceAll("\\D", ""));
        Assert.assertEquals(data.get("branchCode"), request.branchCode);
        Assert.assertEquals(data.get("accountType"), request.accountType);
        Assert.assertEquals(data.get("description"), request.description);
        return request;
    }

    static HashMap<String, Object> exampleData(String bankCode, String externalId) throws Exception {
        HashMap<String, Object> data = new HashMap<>();
        data.put("amount", 100L);
        data.put("externalId", externalId);
        data.put("bankCode", bankCode);
        data.put("accountNumber", "12345-6");
        data.put("branchCode", "0001");
        data.put("accountType", "checking");
        data.put("name", "Stark Bank S.A.");
        data.put("taxId", "20.018.183/0001-80");
        data.put("description", "Treasury withdrawal");
        data.put("tags", new String[] {"treasury"});
        return data;
    }
}
