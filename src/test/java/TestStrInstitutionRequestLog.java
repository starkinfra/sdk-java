import com.starkcore.user.User;
import com.starkinfra.Settings;
import com.starkinfra.StrInstitutionRequest;
import org.junit.After;
import org.junit.Assert;
import org.junit.Assume;
import org.junit.Before;
import org.junit.Test;

import java.util.HashMap;


// Sandbox tests: they do nothing unless STR_SANDBOX=1.
public class TestStrInstitutionRequestLog {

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

    @Test
    public void testPage() throws Exception {
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 2);

        StrInstitutionRequest.Log.Page page = StrInstitutionRequest.Log.page(params);

        Assert.assertTrue(page.logs.size() <= 2);
    }

    @Test
    public void testPageAndGet() throws Exception {
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 1);
        StrInstitutionRequest.Log.Page page = StrInstitutionRequest.Log.page(params);
        Assume.assumeFalse("no institution request log in the sandbox", page.logs.isEmpty());

        StrInstitutionRequest.Log log = StrInstitutionRequest.Log.get(page.logs.get(0).id);

        Assert.assertEquals(page.logs.get(0).id, log.id);
    }
}
