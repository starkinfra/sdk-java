import com.starkcore.user.User;
import com.starkinfra.Settings;
import com.starkinfra.StrTedRequest;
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

    @Test
    public void testCreate() throws Exception {
        Assume.assumeTrue("set STR_SANDBOX_WRITES=1 to create entities in the STR sandbox", "1".equals(System.getenv("STR_SANDBOX_WRITES")));
        String bankCode = utils.User.bankCode();
        Assume.assumeTrue("set SANDBOX_BANK_CODE to the bank code of the sandbox participant", bankCode != null && !bankCode.isEmpty());

        List<StrTedRequest> requests = StrTedRequest.create(Arrays.asList(exampleData(bankCode)));

        Assert.assertEquals(1, requests.size());
        Assert.assertEquals("created", requests.get(0).status);
    }

    static HashMap<String, Object> exampleData(String bankCode) {
        HashMap<String, Object> data = new HashMap<>();
        data.put("amount", 100);
        data.put("externalId", UUID.randomUUID().toString());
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
