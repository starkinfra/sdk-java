import com.starkcore.error.InputErrors;
import com.starkcore.user.User;
import com.starkinfra.Settings;
import com.starkinfra.StrTedRequest;
import com.starkinfra.StrTedReversal;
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

    // A repeated run finds the reversal by its externalId, derived from the TED, and checks it instead of sending it
    // again. That lookup comes before the checks on the TED, whose status may change once it is reversed.
    @Test
    public void testCreate() throws Exception {
        Assume.assumeTrue("set STR_SANDBOX_WRITES=1 to create entities in the STR sandbox", "1".equals(System.getenv("STR_SANDBOX_WRITES")));
        String tedId = System.getenv("STR_SANDBOX_RECEIVED_TED_ID");
        Assume.assumeTrue("set STR_SANDBOX_RECEIVED_TED_ID to the id of a TED the sandbox participant received", tedId != null && !tedId.isEmpty());
        StrTedRequest ted = StrTedRequest.get(tedId);
        String externalId = "str-ted-reversal-test-" + ted.id;
        HashMap<String, Object> data = exampleData(externalId, ted.endToEndId, reversalAmount);
        if (findSent(data) != null) {
            return;
        }
        Assert.assertEquals("the TED must be received by the institution", "in", ted.flow);
        Assert.assertEquals("the TED must be settled", "success", ted.status);
        Assert.assertTrue("the TED must cover the reversal", ted.amount >= reversalAmount);
        HashMap<String, Object> filter = new HashMap<>();
        filter.put("endToEndIds", Arrays.asList(ted.endToEndId));
        filter.put("limit", 1);
        Assert.assertTrue("the TED must not be reversed yet", StrTedReversal.page(filter).reversals.isEmpty());

        List<StrTedReversal> reversals;
        try {
            reversals = StrTedReversal.create(Arrays.asList(data));
        } catch (InputErrors e) {
            if (e.errors.stream().noneMatch(error -> "repeatedExternalId".equals(error.code))) {
                throw e;
            }
            Assert.assertNotNull("a repeatedExternalId must leave the TED reversal findable", findSent(data));
            return;
        }

        Assert.assertEquals(1, reversals.size());
        Assert.assertEquals("created", reversals.get(0).status);
        Assert.assertEquals(Long.valueOf(reversalAmount), reversals.get(0).amount);
        Assert.assertEquals(ted.endToEndId, reversals.get(0).endToEndId);
        Assert.assertEquals(externalId, reversals.get(0).externalId);
    }

    // Looks the reversal up with page, following the cursor, because a query ends silently on a network failure.
    private static StrTedReversal findSent(HashMap<String, Object> data) throws Exception {
        HashMap<String, Object> params = new HashMap<>();
        params.put("externalIds", Arrays.asList(data.get("externalId")));
        List<StrTedReversal> found = new ArrayList<>();
        String cursor = null;
        do {
            if (cursor != null) {
                params.put("cursor", cursor);
            }
            StrTedReversal.Page page = StrTedReversal.page(params);
            found.addAll(page.reversals);
            Assert.assertTrue("one TED reversal per externalId", found.size() <= 1);
            cursor = page.cursor;
        } while (cursor != null && !cursor.isEmpty());
        if (found.isEmpty()) {
            return null;
        }
        StrTedReversal reversal = found.get(0);
        Assert.assertEquals(data.get("externalId"), reversal.externalId);
        Assert.assertEquals(data.get("endToEndId"), reversal.endToEndId);
        Assert.assertEquals(data.get("amount"), reversal.amount);
        Assert.assertEquals(data.get("reason"), reversal.reason);
        Assert.assertEquals(data.get("description"), reversal.description);
        return reversal;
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
