import com.starkcore.user.User;
import com.starkinfra.BacenUserPermissionHolmes;
import com.starkinfra.Settings;
import org.junit.After;
import org.junit.Assert;
import org.junit.Assume;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


// Sandbox tests: they do nothing unless STR_SANDBOX=1, and the creation also needs STR_SANDBOX_WRITES=1
// and a sandbox test tax id in STR_SANDBOX_HOLMES_TAX_ID.
public class TestBacenUserPermissionHolmes {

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

        BacenUserPermissionHolmes.Page page = BacenUserPermissionHolmes.page(params);

        Assert.assertTrue(page.holmes.size() <= 2);
    }

    @Test
    public void testPageAndGet() throws Exception {
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 1);
        BacenUserPermissionHolmes.Page page = BacenUserPermissionHolmes.page(params);
        Assume.assumeFalse("no permission query in the sandbox", page.holmes.isEmpty());

        BacenUserPermissionHolmes holmes = BacenUserPermissionHolmes.get(page.holmes.get(0).id);

        Assert.assertEquals(page.holmes.get(0).id, holmes.id);
    }

    // The resource has no externalId: a tag unique to the call is what finds this query again.
    @Test
    public void testCreate() throws Exception {
        Assume.assumeTrue("set STR_SANDBOX_WRITES=1 to create entities in the STR sandbox", "1".equals(System.getenv("STR_SANDBOX_WRITES")));
        String taxId = System.getenv("STR_SANDBOX_HOLMES_TAX_ID");
        Assume.assumeTrue("set STR_SANDBOX_HOLMES_TAX_ID to a sandbox test tax id", taxId != null && !taxId.isEmpty());

        HashMap<String, Object> data = exampleData(taxId);

        List<BacenUserPermissionHolmes> holmes = BacenUserPermissionHolmes.create(Arrays.asList(data));

        Assert.assertEquals(1, holmes.size());
        Assert.assertEquals("created", holmes.get(0).status);
        Assert.assertNotNull(holmes.get(0).id);
        Assert.assertArrayEquals((String[]) data.get("tags"), holmes.get(0).tags);
    }

    private static HashMap<String, Object> exampleData(String taxId) {
        HashMap<String, Object> data = new HashMap<>();
        data.put("taxId", taxId);
        data.put("tags", new String[] {"permission-holmes-" + System.nanoTime()});
        return data;
    }
}
