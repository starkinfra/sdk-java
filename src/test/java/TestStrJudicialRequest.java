import com.starkcore.user.User;
import com.starkinfra.Settings;
import com.starkinfra.StrJudicialRequest;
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
public class TestStrJudicialRequest {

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

        StrJudicialRequest.Page page = StrJudicialRequest.page(params);

        Assert.assertTrue(page.requests.size() <= 2);
    }

    @Test
    public void testPageAndGet() throws Exception {
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 1);
        StrJudicialRequest.Page page = StrJudicialRequest.page(params);
        Assume.assumeFalse("no judicial request in the sandbox", page.requests.isEmpty());

        StrJudicialRequest request = StrJudicialRequest.get(page.requests.get(0).id);

        Assert.assertEquals(page.requests.get(0).id, request.id);
    }

    @Test
    public void testCreate() throws Exception {
        Assume.assumeTrue("set STR_SANDBOX_WRITES=1 to create entities in the STR sandbox", "1".equals(System.getenv("STR_SANDBOX_WRITES")));
        String bankCode = utils.User.bankCode();
        Assume.assumeTrue("set SANDBOX_BANK_CODE to the bank code of the sandbox participant", bankCode != null && !bankCode.isEmpty());

        List<StrJudicialRequest> requests = StrJudicialRequest.create(Arrays.asList(exampleData(bankCode)));

        Assert.assertEquals(1, requests.size());
        Assert.assertEquals("created", requests.get(0).status);
    }

    static HashMap<String, Object> exampleData(String bankCode) throws Exception {
        HashMap<String, Object> data = new HashMap<>();
        data.put("amount", 100);
        data.put("externalId", UUID.randomUUID().toString());
        data.put("reconciliationId", "0001234567890");
        data.put("senderName", "Jamie Lannister");
        data.put("senderTaxId", "012.345.678-90");
        data.put("receiverBankCode", bankCode);
        data.put("senderAccountNumber", "76543-8");
        data.put("senderBranchCode", "1234");
        data.put("senderAccountType", "checking");
        data.put("description", "Court order 0001234");
        data.put("tags", new String[] {"court-order"});
        return data;
    }
}
