import com.starkcore.user.User;
import com.starkinfra.Settings;
import com.starkinfra.StrInstitutionRequest;
import com.starkinfra.StrInstitutionReversal;
import org.junit.After;
import org.junit.Assert;
import org.junit.Assume;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


// Sandbox tests: they do nothing unless STR_SANDBOX=1, and create entities only with STR_SANDBOX_WRITES=1 as well.
// The creation reverses an institution request the sandbox participant received, whose id is
// STR_SANDBOX_RECEIVED_INSTITUTION_REQUEST_ID.
public class TestStrInstitutionReversal {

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

        StrInstitutionReversal.Page page = StrInstitutionReversal.page(params);

        Assert.assertTrue(page.reversals.size() <= 2);
    }

    @Test
    public void testPageAndGet() throws Exception {
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 1);
        StrInstitutionReversal.Page page = StrInstitutionReversal.page(params);
        Assume.assumeFalse("no institution reversal in the sandbox", page.reversals.isEmpty());

        StrInstitutionReversal reversal = StrInstitutionReversal.get(page.reversals.get(0).id);

        Assert.assertEquals(page.reversals.get(0).id, reversal.id);
    }

    @Test
    public void testCreate() throws Exception {
        Assume.assumeTrue("set STR_SANDBOX_WRITES=1 to create entities in the STR sandbox", "1".equals(System.getenv("STR_SANDBOX_WRITES")));
        String requestId = System.getenv("STR_SANDBOX_RECEIVED_INSTITUTION_REQUEST_ID");
        Assume.assumeTrue("set STR_SANDBOX_RECEIVED_INSTITUTION_REQUEST_ID to the id of an institution request the sandbox participant received", requestId != null && !requestId.isEmpty());
        StrInstitutionRequest request = StrInstitutionRequest.get(requestId);
        Assert.assertEquals("the institution request must be received by the institution", "in", request.flow);
        Assert.assertEquals("the institution request must be settled", "success", request.status);
        Assert.assertTrue("the institution request must cover the reversal", request.amount >= reversalAmount);
        HashMap<String, Object> filter = new HashMap<>();
        filter.put("endToEndIds", Arrays.asList(request.endToEndId));
        filter.put("limit", 1);
        Assert.assertTrue("the institution request must not be reversed yet", StrInstitutionReversal.page(filter).reversals.isEmpty());
        String externalId = "str-institution-reversal-test-" + request.id;

        List<StrInstitutionReversal> reversals = StrInstitutionReversal.create(Arrays.asList(exampleData(externalId, request.endToEndId, reversalAmount)));

        Assert.assertEquals(1, reversals.size());
        Assert.assertEquals("created", reversals.get(0).status);
        Assert.assertEquals(Long.valueOf(reversalAmount), reversals.get(0).amount);
        Assert.assertEquals(request.endToEndId, reversals.get(0).endToEndId);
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
