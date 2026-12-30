import com.starkcore.error.InputErrors;
import com.starkcore.user.User;
import com.starkinfra.Settings;
import com.starkinfra.StrTedRequest;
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
public class TestStrTedRequest {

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

        StrTedRequest.Page page = StrTedRequest.page(params);

        Assert.assertTrue(page.requests.size() <= 2);
    }

    @Test
    public void testPageAndGet() throws Exception {
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 1);
        StrTedRequest.Page page = StrTedRequest.page(params);
        Assume.assumeFalse("no TED request in the sandbox", page.requests.isEmpty());

        StrTedRequest request = StrTedRequest.get(page.requests.get(0).id);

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
        HashMap<String, Object> data = exampleData(bankCode, "str-ted-request-test-" + runId);
        if (findSent(data) != null) {
            return;
        }

        List<StrTedRequest> requests;
        try {
            requests = StrTedRequest.create(Arrays.asList(data));
        } catch (InputErrors e) {
            if (e.errors.stream().noneMatch(error -> "repeatedExternalId".equals(error.code))) {
                throw e;
            }
            Assert.assertNotNull("a repeatedExternalId must leave the TED request findable", findSent(data));
            return;
        }

        Assert.assertEquals(1, requests.size());
        Assert.assertEquals("created", requests.get(0).status);
        Assert.assertEquals(data.get("externalId"), requests.get(0).externalId);
    }

    // Looks the request up with page, following the cursor, because a query ends silently on a network failure.
    private static StrTedRequest findSent(HashMap<String, Object> data) throws Exception {
        HashMap<String, Object> params = new HashMap<>();
        params.put("externalIds", Arrays.asList(data.get("externalId")));
        List<StrTedRequest> found = new ArrayList<>();
        String cursor = null;
        do {
            if (cursor != null) {
                params.put("cursor", cursor);
            }
            StrTedRequest.Page page = StrTedRequest.page(params);
            found.addAll(page.requests);
            Assert.assertTrue("one TED request per externalId", found.size() <= 1);
            cursor = page.cursor;
        } while (cursor != null && !cursor.isEmpty());
        if (found.isEmpty()) {
            return null;
        }
        StrTedRequest request = found.get(0);
        Assert.assertEquals(data.get("externalId"), request.externalId);
        Assert.assertEquals(data.get("amount"), request.amount);
        Assert.assertEquals(((String) data.get("senderAccountNumber")).replaceAll("\\D", ""), request.senderAccountNumber.replaceAll("\\D", ""));
        Assert.assertEquals(data.get("senderBranchCode"), request.senderBranchCode);
        Assert.assertEquals(data.get("senderAccountType"), request.senderAccountType);
        Assert.assertEquals(((String) data.get("receiverAccountNumber")).replaceAll("\\D", ""), request.receiverAccountNumber.replaceAll("\\D", ""));
        Assert.assertEquals(data.get("receiverBranchCode"), request.receiverBranchCode);
        Assert.assertEquals(data.get("receiverAccountType"), request.receiverAccountType);
        Assert.assertEquals(data.get("description"), request.description);
        return request;
    }

    static HashMap<String, Object> exampleData(String bankCode, String externalId) {
        HashMap<String, Object> data = new HashMap<>();
        data.put("amount", 100L);
        data.put("externalId", externalId);
        data.put("senderAccountNumber", "76543-8");
        data.put("senderBranchCode", "1234");
        data.put("senderAccountType", "checking");
        data.put("senderName", "Jamie Lannister");
        data.put("senderTaxId", "012.345.678-90");
        data.put("receiverBankCode", bankCode);
        data.put("receiverAccountNumber", "12345-6");
        data.put("receiverBranchCode", "0001");
        data.put("receiverAccountType", "checking");
        data.put("receiverName", "Arya Stark");
        data.put("receiverTaxId", "123.456.789-09");
        data.put("description", "Invoice 1234");
        data.put("tags", new String[] {"invoice-1234"});
        return data;
    }
}
