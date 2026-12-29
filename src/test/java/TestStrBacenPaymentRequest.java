import com.starkcore.user.User;
import com.starkinfra.Settings;
import com.starkinfra.StrBacenPaymentRequest;
import org.junit.After;
import org.junit.Assert;
import org.junit.Assume;
import org.junit.Before;
import org.junit.Test;

import java.util.HashMap;


// Sandbox tests: they do nothing unless STR_SANDBOX=1. The resource is read only.
public class TestStrBacenPaymentRequest {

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

        StrBacenPaymentRequest.Page page = StrBacenPaymentRequest.page(params);

        Assert.assertTrue(page.requests.size() <= 2);
    }

    @Test
    public void testPageAndGet() throws Exception {
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 1);
        StrBacenPaymentRequest.Page page = StrBacenPaymentRequest.page(params);
        Assume.assumeFalse("no Bacen payment request in the sandbox", page.requests.isEmpty());

        StrBacenPaymentRequest request = StrBacenPaymentRequest.get(page.requests.get(0).id);

        Assert.assertEquals(page.requests.get(0).id, request.id);
    }
}
