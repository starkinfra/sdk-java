import com.starkcore.user.User;
import com.starkinfra.Settings;
import com.starkinfra.StrBalance;
import org.junit.After;
import org.junit.Assert;
import org.junit.Assume;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;


// Sandbox tests: they do nothing unless STR_SANDBOX=1. The resource is read only.
public class TestStrBalance {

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

    // The generator is lazy: drain it into a list before asserting, or the assertions would run over nothing.
    @Test
    public void testQuery() throws Exception {
        List<StrBalance> balances = new ArrayList<>();
        for (StrBalance balance : StrBalance.query()) {
            balances.add(balance);
        }

        Assert.assertTrue(balances.size() >= 1);
        for (StrBalance balance : balances) {
            Assert.assertNotNull(balance.type);
        }
    }
}
