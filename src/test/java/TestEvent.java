import org.junit.Test;
import org.junit.Assert;
import org.junit.AssumptionViolatedException;

import com.starkinfra.Event;
import com.starkinfra.Settings;
import com.starkinfra.PixRequest;
import com.starkinfra.PixReversal;
import com.starkinfra.utils.Generator;
import com.starkcore.error.InvalidSignatureError;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import java.util.List;


public class TestEvent {

    private void assertFalseForInconclusive(boolean condition) {
        if(!condition)
            throw new AssumptionViolatedException("Inconclusive");
    }

    @Test
    public void testEventQuery() throws Exception{
        Settings.user = utils.User.defaultProject();
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 5);
        params.put("after", "2019-04-01");
        params.put("before", "2030-04-30");
        Generator<Event> events = Event.query(params);

        int i = 0;
        for (Event event : events) {
            i += 1;
            Assert.assertNotNull(event.id);
            Assert.assertNotNull(event.workspaceId);
            System.out.println(event);

            HashMap<String, Object> attemptParams = new HashMap<>();
            attemptParams.put("limit", 1);
            attemptParams.put("eventIds", event.id);
            Generator<Event.Attempt> attempts = Event.Attempt.query(attemptParams);
            for (Event.Attempt attempt : attempts) {
                Event.Attempt a = Event.Attempt.get(attempt.id);
                Assert.assertNotNull(a);
                System.out.println(a);
            }
        }
        assertFalseForInconclusive(i > 0);
    }

    @Test
    public void testEventQueryGetAndUpdate() throws Exception{
        Settings.user = utils.User.defaultProject();
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 100);
        params.put("isDelivered", false);
        Generator<Event> events = Event.query(params);
        HashMap<String, Object> data = new HashMap<>();
        data.put("isDelivered", true);

        int index = new Random().nextInt(100);
        int i = 0;
        for (Event event : events) {
            i ++;
            if (i != index) {
                continue;
            }
            System.out.println(event);
            Assert.assertFalse(event.isDelivered);
            event = Event.get(event.id);
            event = Event.update(event.id, data);
            Assert.assertTrue(event.isDelivered);
        }
        assertFalseForInconclusive(i > 0);
    }

    @Test
    public void testEventQueryAndDelete() throws Exception{
        Settings.user = utils.User.defaultProject();
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 100);
        int i = 0;
        int index = new Random().nextInt(100);
        for (Event event : Event.query(params)) {
            i ++;
            if (i != index) {
                continue;
            }
            event = Event.delete(event.id);
            System.out.println(event);
        }
    }

    @Test
    public void testPage() throws Exception {
        Settings.user = utils.User.defaultProject();

        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 2);
        params.put("after", "2019-04-01");
        params.put("before", "2030-04-30");
        params.put("cursor", null);

        List<String> ids = new ArrayList<>();
        for (int i = 0; i < 2; i++) {
            Event.Page page = Event.page(params);
            for (Event event: page.events) {
                System.out.println(event);
                if (ids.contains(event.id)) {
                    throw new Exception("repeated id");
                }
                ids.add(event.id);
            }
            if (page.cursor == null) {
                break;
            }
            params.put("cursor", page.cursor);
        }

        if (ids.size() != 4) {
            throw new Exception("ids.size() != 4");
        }
    }

    @Test
    public void testEventParse() throws Exception{
        String content = "{\"event\": {\"attempt\": 0, \"created\": \"2026-12-18T19:57:40.294792+00:00\", \"delivered\": null, \"deliveredTo\": [], \"dependencyId\": null, \"id\": \"5228530168758272\", \"log\": {\"created\": \"2026-12-18T19:57:38.282416+00:00\", \"errors\": [], \"id\": \"6633057161314304\", \"request\": {\"amount\": 10000, \"cashAmount\": 100, \"cashierBankCode\": \"32160637\", \"cashierType\": \"merchant\", \"created\": \"2026-12-18T19:57:38.247288+00:00\", \"description\": \"A Lannister always pays his debts\", \"disputeId\": \"\", \"endToEndId\": \"E321606372025121822467iUGqgo0011\", \"externalId\": \"\", \"fee\": 0, \"flow\": \"in\", \"id\": \"4963650352709632\", \"initiatorTaxId\": \"\", \"method\": \"manual\", \"priority\": \"high\", \"reason\": null, \"receiverAccountNumber\": \"00000\", \"receiverAccountType\": \"checking\", \"receiverBankCode\": \"32160637\", \"receiverBranchCode\": \"0001\", \"receiverKeyId\": \"\", \"receiverName\": \"Arya Stark\", \"receiverTaxId\": \"012.345.678-90\", \"reconciliationId\": \"\", \"requested\": \"\", \"senderAccountNumber\": \"00000\", \"senderAccountType\": \"checking\", \"senderBankCode\": \"32160637\", \"senderBranchCode\": \"0000\", \"senderName\": \"jamie Lannister\", \"senderTaxId\": \"114.126.049-23\", \"status\": \"processing\", \"tags\": [], \"updated\": \"2026-12-18T19:57:38.282444+00:00\"}, \"type\": \"processing\"}, \"nextAttemptTime\": \"2026-12-18T19:57:40.294792+00:00\", \"subscription\": \"pix-request.in\", \"workspaceId\": \"4828094443552768\"}}";
        String validSignature = "MEQCIDtq/CWQ2krbcfXEGtUBxRFXYav7BrfirVKh7QXTQaHkAiByxS/LmHyLFHBDsmbFz+v6qbIZYgSAcCkrU4I/WYZ36g==";

        Settings.user = utils.User.defaultProject();
        Event event = Event.parse(content, validSignature);
        System.out.println(event);

        if (event.subscription.contains("pix-request")) {
            PixRequest.Log log = ((Event.PixRequestEvent) event).log;
            System.out.println(log.request);
        }
        else if (event.subscription.contains("pix-reversal")) {
            PixReversal.Log log = ((Event.PixReversalEvent) event).log;
            System.out.println(log.reversal);
        }
    }

    @Test
    public void testEventParseInvalidSignature() throws Exception{
        String content = "{\"event\": {\"attempt\": 0, \"created\": \"2026-12-18T19:57:40.294792+00:00\", \"delivered\": null, \"deliveredTo\": [], \"dependencyId\": null, \"id\": \"5228530168758272\", \"log\": {\"created\": \"2026-12-18T19:57:38.282416+00:00\", \"errors\": [], \"id\": \"6633057161314304\", \"request\": {\"amount\": 10000, \"cashAmount\": 100, \"cashierBankCode\": \"32160637\", \"cashierType\": \"merchant\", \"created\": \"2026-12-18T19:57:38.247288+00:00\", \"description\": \"A Lannister always pays his debts\", \"disputeId\": \"\", \"endToEndId\": \"E321606372025121822467iUGqgo0011\", \"externalId\": \"\", \"fee\": 0, \"flow\": \"in\", \"id\": \"4963650352709632\", \"initiatorTaxId\": \"\", \"method\": \"manual\", \"priority\": \"high\", \"reason\": null, \"receiverAccountNumber\": \"00000\", \"receiverAccountType\": \"checking\", \"receiverBankCode\": \"32160637\", \"receiverBranchCode\": \"0001\", \"receiverKeyId\": \"\", \"receiverName\": \"Arya Stark\", \"receiverTaxId\": \"012.345.678-90\", \"reconciliationId\": \"\", \"requested\": \"\", \"senderAccountNumber\": \"00000\", \"senderAccountType\": \"checking\", \"senderBankCode\": \"32160637\", \"senderBranchCode\": \"0000\", \"senderName\": \"jamie Lannister\", \"senderTaxId\": \"114.126.049-23\", \"status\": \"processing\", \"tags\": [], \"updated\": \"2026-12-18T19:57:38.282444+00:00\"}, \"type\": \"processing\"}, \"nextAttemptTime\": \"2026-12-18T19:57:40.294792+00:00\", \"subscription\": \"pix-request.in\", \"workspaceId\": \"4828094443552768\"}}";
        String invalidSignature = "MEUCIQDOpo1j+V40DNZK2URL2786UQK/8mDXon9ayEd8U0/l7AIgYXtIZJBTs8zCRR3vmted6Ehz/qfw1GRut/eYyvf1yOk=";

        Settings.user = utils.User.defaultProject();
        try{
            Event.parse(content, invalidSignature);
            throw new Error("Signature incorrectly validated");
        } catch (InvalidSignatureError e){
            System.out.println("Signature correctly rejected");
        }
    }

    @Test
    public void testEventParseMalformedSignature() throws Exception{
        String content = "{\"event\": {\"attempt\": 0, \"created\": \"2026-12-18T19:57:40.294792+00:00\", \"delivered\": null, \"deliveredTo\": [], \"dependencyId\": null, \"id\": \"5228530168758272\", \"log\": {\"created\": \"2026-12-18T19:57:38.282416+00:00\", \"errors\": [], \"id\": \"6633057161314304\", \"request\": {\"amount\": 10000, \"cashAmount\": 100, \"cashierBankCode\": \"32160637\", \"cashierType\": \"merchant\", \"created\": \"2026-12-18T19:57:38.247288+00:00\", \"description\": \"A Lannister always pays his debts\", \"disputeId\": \"\", \"endToEndId\": \"E321606372025121822467iUGqgo0011\", \"externalId\": \"\", \"fee\": 0, \"flow\": \"in\", \"id\": \"4963650352709632\", \"initiatorTaxId\": \"\", \"method\": \"manual\", \"priority\": \"high\", \"reason\": null, \"receiverAccountNumber\": \"00000\", \"receiverAccountType\": \"checking\", \"receiverBankCode\": \"32160637\", \"receiverBranchCode\": \"0001\", \"receiverKeyId\": \"\", \"receiverName\": \"Arya Stark\", \"receiverTaxId\": \"012.345.678-90\", \"reconciliationId\": \"\", \"requested\": \"\", \"senderAccountNumber\": \"00000\", \"senderAccountType\": \"checking\", \"senderBankCode\": \"32160637\", \"senderBranchCode\": \"0000\", \"senderName\": \"jamie Lannister\", \"senderTaxId\": \"114.126.049-23\", \"status\": \"processing\", \"tags\": [], \"updated\": \"2026-12-18T19:57:38.282444+00:00\"}, \"type\": \"processing\"}, \"nextAttemptTime\": \"2026-12-18T19:57:40.294792+00:00\", \"subscription\": \"pix-request.in\", \"workspaceId\": \"4828094443552768\"}}";
        String malformedSignature = "something is definitely wrong";

        Settings.user = utils.User.defaultProject();
        try{
            Event.parse(content, malformedSignature);
            throw new Error("Signature incorrectly validated");
        } catch (InvalidSignatureError e){
            System.out.println("Signature correctly rejected");
        }
    }
}
