import org.junit.Test;
import org.junit.Assert;

import com.starkinfra.Key;
import com.starkinfra.Settings;
import com.starkinfra.ApiClient;
import com.starkinfra.PublicKey;


// Offline: no network, no credentials.
public class TestApiClient {

    @Test
    public void testAccessIdWithoutWorkspace() throws Exception {
        ApiClient apiClient = new ApiClient("sandbox", "5656565656565656", Key.create().privatePem);

        Assert.assertEquals("api-client/5656565656565656", apiClient.accessId());
    }

    @Test
    public void testAccessIdWithWorkspace() throws Exception {
        Assert.assertEquals(
            "api-client/5656565656565656/workspace/4848484848484848",
            newApiClient("4848484848484848").accessId()
        );
    }

    @Test
    public void testAccessIdWithEmptyWorkspace() throws Exception {
        Assert.assertEquals("api-client/5656565656565656", newApiClient(null).accessId());
        Assert.assertEquals("api-client/5656565656565656", newApiClient("").accessId());
    }

    @Test
    public void testReplace() throws Exception {
        ApiClient apiClient = newApiClient("4848484848484848");

        ApiClient replaced = ApiClient.replace(apiClient, "1212121212121212");

        Assert.assertNotSame(apiClient, replaced);
        Assert.assertEquals(ApiClient.class, replaced.getClass());
        Assert.assertEquals("1212121212121212", replaced.workspaceId);
        Assert.assertEquals("api-client/5656565656565656/workspace/1212121212121212", replaced.accessId());
        Assert.assertEquals(apiClient.environment, replaced.environment);
        Assert.assertEquals(apiClient.id, replaced.id);
        Assert.assertEquals(apiClient.pem, replaced.pem);
        Assert.assertEquals("4848484848484848", apiClient.workspaceId);
        Assert.assertEquals("api-client/5656565656565656/workspace/4848484848484848", apiClient.accessId());
    }

    @Test
    public void testAcceptedAsUserParameter() throws Exception {
        Assert.assertNotNull(PublicKey.query(1, newApiClient(null)));
    }

    @Test
    public void testAcceptedAsDefaultUser() throws Exception {
        ApiClient apiClient = newApiClient(null);
        com.starkcore.user.User previousUser = Settings.user;
        try {
            Settings.user = apiClient;
            Assert.assertSame(apiClient, Settings.user);
        } finally {
            Settings.user = previousUser;
        }
    }

    private static ApiClient newApiClient(String workspaceId) throws Exception {
        return new ApiClient("sandbox", "5656565656565656", Key.create().privatePem, workspaceId);
    }
}
