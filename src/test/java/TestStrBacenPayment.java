import com.starkcore.error.InputErrors;
import com.starkcore.user.User;
import com.starkinfra.Settings;
import com.starkinfra.StrBacenPayment;
import com.starkinfra.StrBacenPaymentRequest;
import org.junit.After;
import org.junit.Assert;
import org.junit.Assume;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


// Sandbox tests: they do nothing unless STR_SANDBOX=1, and create entities only with STR_SANDBOX_WRITES=1 as well.
// The creation pays the open Bacen payment request whose id is STR_SANDBOX_BACEN_PAYMENT_REQUEST_ID.
public class TestStrBacenPayment {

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

        StrBacenPayment.Page page = StrBacenPayment.page(params);

        Assert.assertTrue(page.payments.size() <= 2);
    }

    @Test
    public void testPageAndGet() throws Exception {
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 1);
        StrBacenPayment.Page page = StrBacenPayment.page(params);
        Assume.assumeFalse("no Bacen payment in the sandbox", page.payments.isEmpty());

        StrBacenPayment payment = StrBacenPayment.get(page.payments.get(0).id);

        Assert.assertEquals(page.payments.get(0).id, payment.id);
    }

    // A repeated run finds the payment by its externalId, derived from the request, and checks it instead of sending it
    // again. That lookup comes before the checks on the request, whose status may change once it is paid.
    @Test
    public void testCreate() throws Exception {
        Assume.assumeTrue("set STR_SANDBOX_WRITES=1 to create entities in the STR sandbox", "1".equals(System.getenv("STR_SANDBOX_WRITES")));
        String requestId = System.getenv("STR_SANDBOX_BACEN_PAYMENT_REQUEST_ID");
        Assume.assumeTrue("set STR_SANDBOX_BACEN_PAYMENT_REQUEST_ID to the id of a Bacen payment request of the sandbox participant", requestId != null && !requestId.isEmpty());
        StrBacenPaymentRequest request = StrBacenPaymentRequest.get(requestId);
        String externalId = "str-bacen-payment-test-" + request.id;
        HashMap<String, Object> data = exampleData(request, externalId);
        if (findSent(data) != null) {
            return;
        }
        Assert.assertTrue("the Bacen payment request must be open for payment", "created".equals(request.status));
        failIfPaid(request);

        List<StrBacenPayment> payments;
        try {
            payments = StrBacenPayment.create(Arrays.asList(data));
        } catch (InputErrors e) {
            if (e.errors.stream().noneMatch(error -> "repeatedExternalId".equals(error.code))) {
                throw e;
            }
            Assert.assertNotNull("a repeatedExternalId must leave the Bacen payment findable", findSent(data));
            return;
        }

        Assert.assertEquals(1, payments.size());
        Assert.assertEquals("created", payments.get(0).status);
        Assert.assertEquals(request.amount, payments.get(0).amount);
        Assert.assertEquals(request.endToEndId, payments.get(0).originalEndToEndId);
        Assert.assertEquals(externalId, payments.get(0).externalId);
    }

    // Looks the payment up with page, following the cursor, because a query ends silently on a network failure.
    private static StrBacenPayment findSent(HashMap<String, Object> data) throws Exception {
        HashMap<String, Object> params = new HashMap<>();
        params.put("externalIds", Arrays.asList(data.get("externalId")));
        List<StrBacenPayment> found = new ArrayList<>();
        String cursor = null;
        do {
            if (cursor != null) {
                params.put("cursor", cursor);
            }
            StrBacenPayment.Page page = StrBacenPayment.page(params);
            found.addAll(page.payments);
            Assert.assertTrue("one Bacen payment per externalId", found.size() <= 1);
            cursor = page.cursor;
        } while (cursor != null && !cursor.isEmpty());
        if (found.isEmpty()) {
            return null;
        }
        StrBacenPayment payment = found.get(0);
        Assert.assertEquals(data.get("externalId"), payment.externalId);
        Assert.assertEquals(data.get("originalEndToEndId"), payment.originalEndToEndId);
        Assert.assertEquals(data.get("amount"), payment.amount);
        Assert.assertEquals(data.get("description"), payment.description);
        return payment;
    }

    // Fails when the request already has a payment under another externalId. It reads with page, following the cursor,
    // and no filter finds payments by originalEndToEndId, so it scans those created since the request arrived.
    private static void failIfPaid(StrBacenPaymentRequest request) throws Exception {
        HashMap<String, Object> since = new HashMap<>();
        since.put("after", LocalDate.parse(request.created.substring(0, 10)).minusDays(1).toString());
        String cursor = null;
        do {
            if (cursor != null) {
                since.put("cursor", cursor);
            }
            StrBacenPayment.Page page = StrBacenPayment.page(since);
            for (StrBacenPayment payment : page.payments) {
                if (request.endToEndId.equals(payment.originalEndToEndId)) {
                    Assert.fail("the Bacen payment request already has payment " + payment.id + " (" + payment.status + ")");
                }
            }
            cursor = page.cursor;
        } while (cursor != null && !cursor.isEmpty());
    }

    static HashMap<String, Object> exampleData(StrBacenPaymentRequest request, String externalId) {
        HashMap<String, Object> data = new HashMap<>();
        data.put("amount", request.amount);
        data.put("originalEndToEndId", request.endToEndId);
        data.put("externalId", externalId);
        data.put("description", "Bacen payment test");
        data.put("tags", new String[] {"bacen-payments"});
        return data;
    }
}
