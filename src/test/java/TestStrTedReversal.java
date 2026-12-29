import com.starkcore.user.User;
import com.starkinfra.Settings;
import com.starkinfra.StrTedRequest;
import com.starkinfra.StrTedReversal;
import org.junit.After;
import org.junit.Assert;
import org.junit.Assume;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


// Sandbox tests: they do nothing unless STR_SANDBOX=1, and create entities only with STR_SANDBOX_WRITES=1 as well.
// The creation reverses a TED the sandbox participant received, whose id is STR_SANDBOX_RECEIVED_TED_ID.
public class TestStrTedReversal {

    private static final long reversalAmount = 100;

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

        StrTedReversal.Page page = StrTedReversal.page(params);

        Assert.assertTrue(page.reversals.size() <= 2);
    }

    @Test
    public void testPageAndGet() throws Exception {
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 1);
        StrTedReversal.Page page = StrTedReversal.page(params);
        Assume.assumeFalse("no TED reversal in the sandbox", page.reversals.isEmpty());

        StrTedReversal reversal = StrTedReversal.get(page.reversals.get(0).id);

        Assert.assertEquals(page.reversals.get(0).id, reversal.id);
    }

    @Test
    public void testCreate() throws Exception {
        Assume.assumeTrue("set STR_SANDBOX_WRITES=1 to create entities in the STR sandbox", "1".equals(System.getenv("STR_SANDBOX_WRITES")));
        String tedId = System.getenv("STR_SANDBOX_RECEIVED_TED_ID");
        Assume.assumeTrue("set STR_SANDBOX_RECEIVED_TED_ID to the id of a TED the sandbox participant received", tedId != null && !tedId.isEmpty());
        StrTedRequest ted = StrTedRequest.get(tedId);
        Assert.assertEquals("the TED must be received by the institution", "in", ted.flow);
        Assert.assertEquals("the TED must be settled", "success", ted.status);
        Assert.assertTrue("the TED must cover the reversal", ted.amount >= reversalAmount);
        HashMap<String, Object> filter = new HashMap<>();
        filter.put("endToEndIds", Arrays.asList(ted.endToEndId));
        filter.put("limit", 1);
        Assert.assertTrue("the TED must not be reversed yet", StrTedReversal.page(filter).reversals.isEmpty());
        String externalId = "str-ted-reversal-test-" + ted.id;

        List<StrTedReversal> reversals = StrTedReversal.create(Arrays.asList(exampleData(externalId, ted.endToEndId, reversalAmount)));

        Assert.assertEquals(1, reversals.size());
        Assert.assertEquals("created", reversals.get(0).status);
        Assert.assertEquals(Long.valueOf(reversalAmount), reversals.get(0).amount);
        Assert.assertEquals(ted.endToEndId, reversals.get(0).endToEndId);
        Assert.assertEquals(externalId, reversals.get(0).externalId);
    }

    static HashMap<String, Object> exampleData(String externalId, String endToEndId, long amount) {
        HashMap<String, Object> data = new HashMap<>();
        data.put("amount", amount);
        data.put("externalId", externalId);
        data.put("endToEndId", endToEndId);
        data.put("reason", "invalidAccount");
        data.put("description", "Wrong account");
        data.put("tags", new String[] {"reversals"});
        return data;
    }
}
