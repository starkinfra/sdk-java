import com.starkcore.user.User;
import com.starkinfra.Settings;
import com.starkinfra.StrInternalRequestScheduler;
import org.junit.After;
import org.junit.Assert;
import org.junit.Assume;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.HashMap;


// Sandbox tests: they do nothing unless STR_SANDBOX=1, and the update also needs STR_SANDBOX_WRITES=1.
// No test creates a scheduler: an institution holds a single one.
public class TestStrInternalRequestScheduler {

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

        StrInternalRequestScheduler.Page page = StrInternalRequestScheduler.page(params);

        Assert.assertTrue(page.schedulers.size() <= 2);
    }

    // The API refuses a get while the scheduler is created or an update is pending, so only an active one is read.
    @Test
    public void testPageAndGet() throws Exception {
        StrInternalRequestScheduler active = findActive();
        Assume.assumeNotNull("no active scheduler in the sandbox", active);

        StrInternalRequestScheduler scheduler = StrInternalRequestScheduler.get(active.id);

        Assert.assertEquals(active.id, scheduler.id);
    }

    // Sending the current configuration back changes nothing, but it still queues an update to the BCB.
    @Test
    public void testUpdate() throws Exception {
        Assume.assumeTrue("set STR_SANDBOX_WRITES=1 to write to the STR sandbox", "1".equals(System.getenv("STR_SANDBOX_WRITES")));
        StrInternalRequestScheduler active = findActive();
        Assume.assumeNotNull("no active scheduler in the sandbox", active);
        // An update is accepted only when nothing is pending, so the test must never resend while one may be:
        // it goes on only when the newest log of this scheduler is "active" or "updated".
        HashMap<String, Object> logParams = new HashMap<>();
        logParams.put("schedulerIds", Arrays.asList(active.id));
        logParams.put("limit", 1);
        StrInternalRequestScheduler.Log.Page logs = StrInternalRequestScheduler.Log.page(logParams);
        Assume.assumeFalse("no log for this scheduler", logs.logs.isEmpty());
        String newest = logs.logs.get(0).type;
        Assume.assumeTrue(
            "the newest log is \"" + newest + "\", so an update may be pending",
            "active".equals(newest) || "updated".equals(newest)
        );
        boolean settlementBoth = hasPercentage(active.settlementPercentage) && hasAmount(active.settlementAmount);
        boolean electronicBoth = hasPercentage(active.electronicPercentage) && hasAmount(active.electronicAmount);
        Assume.assumeFalse("an account carries both a percentage and an amount", settlementBoth || electronicBoth);
        HashMap<String, Object> patchData = new HashMap<>();
        if (hasPercentage(active.settlementPercentage)) {
            patchData.put("settlementPercentage", active.settlementPercentage);
        } else if (hasAmount(active.settlementAmount)) {
            patchData.put("settlementAmount", active.settlementAmount);
        }
        if (hasPercentage(active.electronicPercentage)) {
            patchData.put("electronicPercentage", active.electronicPercentage);
        } else if (hasAmount(active.electronicAmount)) {
            patchData.put("electronicAmount", active.electronicAmount);
        }
        Assume.assumeFalse("the active scheduler has no configured value to send back", patchData.isEmpty());

        StrInternalRequestScheduler scheduler = StrInternalRequestScheduler.update(active.id, patchData);

        Assert.assertEquals(active.id, scheduler.id);
        Assert.assertEquals(active.settlementPercentage, scheduler.settlementPercentage);
        Assert.assertEquals(active.settlementAmount, scheduler.settlementAmount);
        Assert.assertEquals(active.electronicPercentage, scheduler.electronicPercentage);
        Assert.assertEquals(active.electronicAmount, scheduler.electronicAmount);
    }

    private static boolean hasPercentage(String percentage) {
        return percentage != null && !percentage.isEmpty();
    }

    private static boolean hasAmount(Long amount) {
        return amount != null && amount != 0;
    }

    private static StrInternalRequestScheduler findActive() throws Exception {
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 5);
        for (StrInternalRequestScheduler scheduler : StrInternalRequestScheduler.page(params).schedulers) {
            if ("active".equals(scheduler.status)) {
                return scheduler;
            }
        }
        return null;
    }
}
