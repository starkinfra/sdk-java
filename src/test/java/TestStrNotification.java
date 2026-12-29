import com.starkcore.user.User;
import com.starkinfra.Settings;
import com.starkinfra.StrNotification;
import org.junit.After;
import org.junit.Assert;
import org.junit.Assume;
import org.junit.Before;
import org.junit.Test;

import java.util.HashMap;


// Sandbox tests: they do nothing unless STR_SANDBOX=1. The resource is read only.
public class TestStrNotification {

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

        StrNotification.Page page = StrNotification.page(params);

        Assert.assertTrue(page.notifications.size() <= 2);
    }

    @Test
    public void testPageAndGet() throws Exception {
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 1);
        StrNotification.Page page = StrNotification.page(params);
        Assume.assumeFalse("no notification in the sandbox", page.notifications.isEmpty());

        StrNotification notification = StrNotification.get(page.notifications.get(0).id);

        Assert.assertEquals(page.notifications.get(0).id, notification.id);
    }
}
