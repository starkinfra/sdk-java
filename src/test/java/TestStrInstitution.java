import com.starkcore.user.User;
import com.starkinfra.Settings;
import com.starkinfra.StrInstitution;
import org.junit.After;
import org.junit.Assert;
import org.junit.Assume;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


// Sandbox tests: they do nothing unless STR_SANDBOX=1. The resource is read only.
public class TestStrInstitution {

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
    public void testQueryWithALimit() throws Exception {
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 5);

        List<StrInstitution> institutions = new ArrayList<>();
        for (StrInstitution institution : StrInstitution.query(params)) {
            institutions.add(institution);
        }

        // The STR list has far more than five participants: an empty answer means the call failed silently.
        Assert.assertFalse(institutions.isEmpty());
        Assert.assertTrue(institutions.size() <= 5);
    }

    @Test
    public void testQueryByCode() throws Exception {
        HashMap<String, Object> params = new HashMap<>();
        params.put("codes", Arrays.asList("341"));

        List<StrInstitution> institutions = new ArrayList<>();
        for (StrInstitution institution : StrInstitution.query(params)) {
            institutions.add(institution);
        }

        // 341 is a long-standing STR participant: an empty answer means the call failed silently, not that it is absent.
        Assert.assertFalse(institutions.isEmpty());
        for (StrInstitution institution : institutions) {
            Assert.assertEquals("341", institution.code);
        }
    }
}
