package unit;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.starkbank.ellipticcurve.Ecdsa;
import com.starkbank.ellipticcurve.PrivateKey;
import com.starkbank.ellipticcurve.PublicKey;
import com.starkcore.error.InvalidSignatureError;
import com.starkcore.utils.Cache;
import com.starkinfra.Event;
import com.starkinfra.User;
import com.starkinfra.utils.Generator;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;


// Runs against FakeApi: no real network, no environment variables. The signing keys are generated in each test.
public class TestStrEvent {

    private static final String slug = "events";

    // subscription, event class, name of the snapshot inside the log
    private static final String[][] published = {
        {"str-ted-request.in", "StrTedRequestEvent", "request"},
        {"str-ted-request.out", "StrTedRequestEvent", "request"},
        {"str-ted-reversal.in", "StrTedReversalEvent", "reversal"},
        {"str-ted-reversal.out", "StrTedReversalEvent", "reversal"},
        {"str-external-request.in", "StrExternalRequestEvent", "request"},
        {"str-external-request.out", "StrExternalRequestEvent", "request"},
        {"str-institution-request.in", "StrInstitutionRequestEvent", "request"},
        {"str-institution-request.out", "StrInstitutionRequestEvent", "request"},
        {"str-institution-reversal.in", "StrInstitutionReversalEvent", "reversal"},
        {"str-institution-reversal.out", "StrInstitutionReversalEvent", "reversal"},
        {"str-internal-request.in", "StrInternalRequestEvent", "request"},
        {"str-internal-request.out", "StrInternalRequestEvent", "request"},
        {"str-judicial-request.out", "StrJudicialRequestEvent", "request"},
        {"str-bacen-payment", "StrBacenPaymentEvent", "payment"},
        {"str-bacen-payment-request", "StrBacenPaymentRequestEvent", "request"},
        {"str-internal-request-scheduler", "StrInternalRequestSchedulerEvent", "scheduler"},
        {"bacen-user-permission-holmes", "BacenUserPermissionHolmesEvent", "holmes"}
    };

    private User user;
    private FakeApi api;
    private PublicKey savedKey;

    @Before
    public void setUp() throws Exception {
        user = FakeApi.exampleUser();
        api = FakeApi.start(FakeApi.Reply.ok("{}"));
        savedKey = Cache.starkPublicKey;
        Cache.starkPublicKey = null;
    }

    @After
    public void tearDown() throws Exception {
        Cache.starkPublicKey = savedKey;
        api.close();
    }

    @Test
    public void testTheSeventeenSubscriptionsBecomeTheirEvent() throws Exception {
        Assert.assertEquals(17, published.length);
        for (String[] row : published) {
            api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, row[0])));

            Event event = Event.get("5719405850615801", user);

            Class<?> expected = Class.forName("com.starkinfra.Event$" + row[1]);
            Assert.assertSame(row[0], expected, event.getClass());
            Assert.assertEquals(row[0], event.subscription);
            Assert.assertEquals("4019167990849536", event.workspaceId);
            JsonObject sent = sentEvent(row[0]).getAsJsonObject("log");
            Object log = event.getClass().getField("log").get(event);
            Assert.assertNotNull(row[0], log);
            Assert.assertTrue(row[0], log.getClass().getName().endsWith("$Log"));
            Assert.assertEquals(row[0], sent.get("id").getAsString(), field(log, "id"));
            Assert.assertEquals(row[0], sent.get("type").getAsString(), field(log, "type"));
            Object snapshot = log.getClass().getField(row[2]).get(log);
            Assert.assertNotNull(row[0] + " snapshot", snapshot);
            Assert.assertEquals(row[0], sent.getAsJsonObject(row[2]).get("id").getAsString(), field(snapshot, "id"));
        }
    }

    @Test
    public void testSchedulerWinsOverInternalRequest() throws Exception {
        Assert.assertSame(Event.StrInternalRequestSchedulerEvent.class, get("str-internal-request-scheduler").getClass());
        Assert.assertSame(Event.StrInternalRequestEvent.class, get("str-internal-request.in").getClass());
        Assert.assertSame(Event.StrInternalRequestEvent.class, get("str-internal-request.out").getClass());
    }

    @Test
    public void testBacenPaymentRequestWinsOverBacenPayment() throws Exception {
        Assert.assertSame(Event.StrBacenPaymentRequestEvent.class, get("str-bacen-payment-request").getClass());
        Assert.assertSame(Event.StrBacenPaymentEvent.class, get("str-bacen-payment").getClass());
    }

    @Test
    public void testUnpublishedNeighboursStayUnknown() throws Exception {
        String[] names = {"str-notification", "str-external-reversal.in", "str-external-reversal.out"};
        for (String name : names) {
            api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, name)));
            assertUnknown(name, Event.get("5719405850615801", user));
        }
        JsonObject statement = sentEvent("str-notification");
        statement.addProperty("subscription", "str-statement");
        api.reset(FakeApi.Reply.ok(wrap(statement)));
        assertUnknown("str-statement", Event.get("5719405850615801", user));
    }

    // base fixture subscription, new subscription name, expected event class
    @Test
    public void testANameContainingAStrNameTakesThatClass() throws Exception {
        String[][] rows = {
            {"str-ted-request.in", "str-ted-request-v2", "StrTedRequestEvent"},
            {"str-bacen-payment-request", "str-bacen-payment-request-x", "StrBacenPaymentRequestEvent"},
            {"str-bacen-payment", "str-bacen-payment-x", "StrBacenPaymentEvent"},
            {"str-internal-request-scheduler", "str-internal-request-scheduler-v2", "StrInternalRequestSchedulerEvent"},
            {"str-judicial-request.out", "str-judicial-request.in", "StrJudicialRequestEvent"}
        };
        for (String[] row : rows) {
            JsonObject event = sentEvent(row[0]);
            event.addProperty("subscription", row[1]);
            api.reset(FakeApi.Reply.ok(wrap(event)));

            Event parsed = Event.get("5719405850615801", user);

            Class<?> expected = Class.forName("com.starkinfra.Event$" + row[2]);
            Assert.assertSame(row[1], expected, parsed.getClass());
        }
    }

    // The consequence of the containment: a log with another shape under a name that contains an STR name fails to decode.
    @Test
    public void testANameContainingAStrNameWithAnotherLogShapeThrows() throws Exception {
        JsonObject event = undecodableAmount();
        event.addProperty("subscription", "str-ted-request-v2");
        api.reset(FakeApi.Reply.ok(wrap(event)));

        try {
            Event.get("5719405850615801", user);
            Assert.fail("the event should not be returned");
        } catch (com.google.gson.JsonSyntaxException expected) {
            Assert.assertSame(com.google.gson.JsonSyntaxException.class, expected.getClass());
        }
    }

    @Test
    public void testExistingSubscriptionsKeepTheirClass() throws Exception {
        Object[][] rows = {
            {"pix-request.in", Event.PixRequestEvent.class},
            {"pix-request.out", Event.PixRequestEvent.class},
            {"pix-key", Event.PixKeyEvent.class},
            {"issuing-purchase", Event.IssuingPurchaseEvent.class},
            {"credit-note", Event.CreditNoteEvent.class},
            {"business-identity", Event.BusinessIdentityEvent.class},
            {"some-other-subscription", Event.UnknownEvent.class}
        };
        for (Object[] row : rows) {
            JsonObject event = new JsonObject();
            event.addProperty("id", "5719405850615801");
            event.addProperty("subscription", (String) row[0]);
            JsonObject log = new JsonObject();
            log.addProperty("id", "5718398139318272");
            log.addProperty("type", "created");
            event.add("log", log);
            api.reset(FakeApi.Reply.ok(wrap(event)));

            Event parsed = Event.get("5719405850615801", user);

            Assert.assertSame((String) row[0], row[1], parsed.getClass());
        }
    }

    @Test
    public void testNullLog() throws Exception {
        JsonObject typed = sentEvent("str-ted-request.in");
        typed.add("log", com.google.gson.JsonNull.INSTANCE);
        api.reset(FakeApi.Reply.ok(wrap(typed)));
        Event.StrTedRequestEvent typedEvent = (Event.StrTedRequestEvent) Event.get("5719405850615801", user);
        Assert.assertNull(typedEvent.log);

        JsonObject absent = sentEvent("str-notification");
        absent.remove("log");
        api.reset(FakeApi.Reply.ok(wrap(absent)));
        Event.UnknownEvent absentLog = (Event.UnknownEvent) Event.get("5719405850615801", user);
        Assert.assertNull(absentLog.log);
    }

    // Behaviour that predates the STR events: an explicit null log only decodes into a typed event.
    @Test
    public void testNullLogInAnUnknownEventFailsToDecode() throws Exception {
        JsonObject unknown = sentEvent("str-notification");
        unknown.add("log", com.google.gson.JsonNull.INSTANCE);
        api.reset(FakeApi.Reply.ok(wrap(unknown)));

        try {
            Event.get("5719405850615801", user);
            Assert.fail("the event should not be returned");
        } catch (com.google.gson.JsonSyntaxException expected) {
            Assert.assertSame(com.google.gson.JsonSyntaxException.class, expected.getClass());
            Assert.assertEquals(1, api.requestCount());
        }
    }

    // The event is read through a JSON tree, where Gson truncates a fraction in a Long field instead of failing.
    @Test
    public void testAFractionInALongFieldIsTruncatedNotRefused() throws Exception {
        JsonObject event = sentEvent("str-ted-request.in");
        event.getAsJsonObject("log").getAsJsonObject("request").addProperty("amount", 150.5);
        api.reset(FakeApi.Reply.ok(wrap(event)));

        Event.StrTedRequestEvent parsed = (Event.StrTedRequestEvent) Event.get("5719405850615801", user);

        Assert.assertEquals(Long.valueOf(150), parsed.log.request.amount);
    }

    @Test
    public void testPageKeepsTheCursorAndTypesTheEvents() throws Exception {
        api.reset(FakeApi.Reply.ok(pageBody("cursorA", sentEvent("str-ted-request.in"), sentEvent("str-notification"))));

        Event.Page page = Event.page(user);

        Assert.assertEquals(1, api.requestCount());
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/event", api.request(0).path);
        Assert.assertEquals("cursorA", page.cursor);
        Assert.assertEquals(2, page.events.size());
        Assert.assertSame(Event.StrTedRequestEvent.class, page.events.get(0).getClass());
        Assert.assertSame(Event.UnknownEvent.class, page.events.get(1).getClass());
    }

    @Test
    public void testQueryFollowsTheCursorAndStopsOnTheLastPage() throws Exception {
        api.reset(
            FakeApi.Reply.ok(pageBody("cursorA", sentEvent("str-bacen-payment"))),
            FakeApi.Reply.ok(pageBody(null, sentEvent("str-bacen-payment-request")))
        );

        List<Event> events = drain(Event.query(user));

        Assert.assertEquals(2, api.requestCount());
        Assert.assertEquals(2, events.size());
        Assert.assertSame(Event.StrBacenPaymentEvent.class, events.get(0).getClass());
        Assert.assertSame(Event.StrBacenPaymentRequestEvent.class, events.get(1).getClass());
        Assert.assertEquals("cursorA", api.request(1).query.get("cursor"));
    }

    @Test
    public void testPageWithAnUndecodableLogLosesThePageAndItsCursor() throws Exception {
        api.reset(FakeApi.Reply.ok(pageBody("cursorA", sentEvent("str-ted-request.in"), undecodableAmount())));

        Event.Page page = null;
        try {
            page = Event.page(user);
            Assert.fail("the page should not be returned");
        } catch (com.google.gson.JsonSyntaxException expected) {
            Assert.assertSame(com.google.gson.JsonSyntaxException.class, expected.getClass());
            Assert.assertNull(page);
        }

        Assert.assertEquals(1, api.requestCount());
        Assert.assertEquals("GET", api.request(0).method);
    }

    @Test
    public void testPageWithAnErrorThatIsNotAnObjectFails() throws Exception {
        api.reset(FakeApi.Reply.ok(pageBody("cursorA", notAnObjectError())));

        try {
            Event.page(user);
            Assert.fail("the page should not be returned");
        } catch (com.google.gson.JsonSyntaxException expected) {
            Assert.assertSame(com.google.gson.JsonSyntaxException.class, expected.getClass());
            Assert.assertEquals(1, api.requestCount());
        }
    }

    @Test
    public void testQueryYieldsTheEventsBeforeTheUndecodableOneAndThenThrows() throws Exception {
        api.reset(FakeApi.Reply.ok(pageBody("cursorA", sentEvent("str-ted-request.in"), undecodableAmount())));

        Iterator<Event> events = Event.query(user).iterator();

        Assert.assertTrue(events.hasNext());
        Assert.assertSame(Event.StrTedRequestEvent.class, events.next().getClass());
        try {
            events.hasNext();
            Assert.fail("the iteration should throw at the undecodable event");
        } catch (com.google.gson.JsonSyntaxException expected) {
            Assert.assertSame(com.google.gson.JsonSyntaxException.class, expected.getClass());
            Assert.assertEquals(1, api.requestCount());
        }
    }

    @Test
    public void testGetWithAnUndecodableLogThrows() throws Exception {
        api.reset(FakeApi.Reply.ok(wrap(undecodableAmount())));

        try {
            Event.get("5719405850615801", user);
            Assert.fail("the event should not be returned");
        } catch (com.google.gson.JsonSyntaxException expected) {
            Assert.assertSame(com.google.gson.JsonSyntaxException.class, expected.getClass());
            Assert.assertEquals(1, api.requestCount());
            Assert.assertEquals("GET", api.request(0).method);
            Assert.assertEquals("/v2/event/5719405850615801", api.request(0).path);
        }
    }

    @Test
    public void testUpdateWithAnUndecodableLogThrowsAfterTheRequestWentOut() throws Exception {
        api.reset(FakeApi.Reply.ok(wrap(undecodableAmount())));
        Map<String, Object> patch = new HashMap<>();
        patch.put("isDelivered", true);

        try {
            Event.update("5719405850615801", patch, user);
            Assert.fail("the event should not be returned");
        } catch (com.google.gson.JsonSyntaxException expected) {
            Assert.assertSame(com.google.gson.JsonSyntaxException.class, expected.getClass());
            Assert.assertEquals(1, api.requestCount());
            Assert.assertEquals("PATCH", api.request(0).method);
            Assert.assertEquals("/v2/event/5719405850615801", api.request(0).path);
            Assert.assertEquals("{\"isDelivered\":true}", api.request(0).body);
        }
    }

    @Test
    public void testDeleteWithAnUndecodableLogThrowsAfterTheRequestWentOut() throws Exception {
        api.reset(FakeApi.Reply.ok(wrap(undecodableAmount())));

        try {
            Event.delete("5719405850615801", user);
            Assert.fail("the event should not be returned");
        } catch (com.google.gson.JsonSyntaxException expected) {
            Assert.assertSame(com.google.gson.JsonSyntaxException.class, expected.getClass());
            Assert.assertEquals(1, api.requestCount());
            Assert.assertEquals("DELETE", api.request(0).method);
            Assert.assertEquals("/v2/event/5719405850615801", api.request(0).path);
        }
    }

    @Test
    public void testParseWithAnUndecodableLogThrowsOnTheRead() throws Exception {
        PrivateKey stark = new PrivateKey();
        Cache.starkPublicKey = stark.publicKey();
        String content = wrap(undecodableAmount());

        try {
            Event.parse(content, sign(content, stark), user);
            Assert.fail("the event should not be returned");
        } catch (com.google.gson.JsonSyntaxException expected) {
            Assert.assertSame(com.google.gson.JsonSyntaxException.class, expected.getClass());
            Assert.assertEquals(0, api.requestCount());
        }
    }

    // Event.parse signature scenarios. Requests are those the FakeApi received: only GET /v2/public-key is expected.

    @Test
    public void testParseValidSignatureWithTheRightKeyCached() throws Exception {
        PrivateKey stark = new PrivateKey();
        Cache.starkPublicKey = stark.publicKey();
        String content = FakeApi.fixture(slug, "str-ted-request.in");

        Event event = Event.parse(content, sign(content, stark), user);

        Assert.assertSame(Event.StrTedRequestEvent.class, event.getClass());
        Assert.assertEquals(0, api.requestCount());
    }

    @Test
    public void testParseValidSignatureWithAWrongKeyCachedRefetchesTheKey() throws Exception {
        PrivateKey stark = new PrivateKey();
        Cache.starkPublicKey = new PrivateKey().publicKey();
        api.reset(FakeApi.Reply.ok(publicKeys(stark)));
        String content = FakeApi.fixture(slug, "str-ted-request.in");

        Event event = Event.parse(content, sign(content, stark), user);

        Assert.assertSame(Event.StrTedRequestEvent.class, event.getClass());
        assertPublicKeyRequested(1);
        Assert.assertEquals(stark.publicKey().toPem(), Cache.starkPublicKey.toPem());
    }

    @Test
    public void testParseValidSignatureWithNothingCachedFetchesTheKey() throws Exception {
        PrivateKey stark = new PrivateKey();
        api.reset(FakeApi.Reply.ok(publicKeys(stark)));
        String content = FakeApi.fixture(slug, "str-ted-request.in");

        Event event = Event.parse(content, sign(content, stark), user);

        Assert.assertSame(Event.StrTedRequestEvent.class, event.getClass());
        assertPublicKeyRequested(1);
    }

    @Test
    public void testParseTamperedBodyWithAWrongKeyCached() throws Exception {
        PrivateKey stark = new PrivateKey();
        Cache.starkPublicKey = new PrivateKey().publicKey();
        api.reset(FakeApi.Reply.ok(publicKeys(stark)));
        String content = FakeApi.fixture(slug, "str-ted-request.in");
        String signature = sign(content, stark);

        assertInvalidSignature(tamper(content), signature);

        assertPublicKeyRequested(1);
    }

    @Test
    public void testParseTamperedBodyWithTheRightKeyCached() throws Exception {
        PrivateKey stark = new PrivateKey();
        Cache.starkPublicKey = stark.publicKey();
        api.reset(FakeApi.Reply.ok(publicKeys(stark)));
        String content = FakeApi.fixture(slug, "str-ted-request.in");
        String signature = sign(content, stark);

        assertInvalidSignature(tamper(content), signature);

        assertPublicKeyRequested(1);
    }

    @Test
    public void testParseSignatureFromAnotherKeyWithAWrongKeyCached() throws Exception {
        PrivateKey stark = new PrivateKey();
        PrivateKey other = new PrivateKey();
        Cache.starkPublicKey = new PrivateKey().publicKey();
        api.reset(FakeApi.Reply.ok(publicKeys(stark)));
        String content = FakeApi.fixture(slug, "str-ted-request.in");

        assertInvalidSignature(content, sign(content, other));

        assertPublicKeyRequested(1);
    }

    @Test
    public void testParseSignatureFromAnotherKeyWithTheRightKeyCached() throws Exception {
        PrivateKey stark = new PrivateKey();
        PrivateKey other = new PrivateKey();
        Cache.starkPublicKey = stark.publicKey();
        api.reset(FakeApi.Reply.ok(publicKeys(stark)));
        String content = FakeApi.fixture(slug, "str-ted-request.in");

        assertInvalidSignature(content, sign(content, other));

        assertPublicKeyRequested(1);
    }

    @Test
    public void testParseMalformedSignatureFailsBeforeAnyRequest() throws Exception {
        Cache.starkPublicKey = new PrivateKey().publicKey();
        String content = FakeApi.fixture(slug, "str-ted-request.in");

        assertInvalidSignature(content, "this is not a signature");
        assertInvalidSignature(content, "AAAA");

        Assert.assertEquals(0, api.requestCount());
    }

    @Test
    public void testParseMissingSignatureFailsBeforeAnyRequest() throws Exception {
        Cache.starkPublicKey = new PrivateKey().publicKey();
        String content = FakeApi.fixture(slug, "str-ted-request.in");

        assertInvalidSignature(content, null);
        assertInvalidSignature(content, "");

        Assert.assertEquals(0, api.requestCount());
    }

    private void assertInvalidSignature(String content, String signature) throws Exception {
        try {
            Event.parse(content, signature, user);
            Assert.fail("the signature should be refused");
        } catch (Exception failure) {
            Assert.assertSame(InvalidSignatureError.class, failure.getClass());
        }
    }

    private void assertPublicKeyRequested(int count) {
        Assert.assertEquals(count, api.requestCount());
        Assert.assertEquals("GET", api.request(0).method);
        Assert.assertEquals("/v2/public-key", api.request(0).path);
        Map<String, String> query = new TreeMap<>();
        query.put("limit", "10");
        Assert.assertEquals(query, api.request(0).query);
        FakeApi.assertSigned(user, api.request(0));
    }

    private static String sign(String content, PrivateKey key) {
        return Ecdsa.sign(content, key).toBase64();
    }

    private static String tamper(String content) {
        String tampered = content.replace("150000", "150001");
        Assert.assertNotEquals(content, tampered);
        return tampered;
    }

    private static String publicKeys(PrivateKey key) {
        JsonObject item = new JsonObject();
        item.addProperty("content", key.publicKey().toPem());
        JsonArray list = new JsonArray();
        list.add(item);
        JsonObject body = new JsonObject();
        body.add("publicKeys", list);
        return body.toString();
    }

    private Event get(String subscription) throws Exception {
        api.reset(FakeApi.Reply.ok(FakeApi.fixture(slug, subscription)));
        return Event.get("5719405850615801", user);
    }

    private static void assertUnknown(String subscription, Event event) {
        Assert.assertSame(subscription, Event.UnknownEvent.class, event.getClass());
        Assert.assertNotNull(subscription, ((Event.UnknownEvent) event).log);
    }

    private static List<Event> drain(Generator<Event> generator) {
        List<Event> events = new ArrayList<>();
        for (Event event : generator) {
            events.add(event);
        }
        return events;
    }

    private static String field(Object target, String name) throws Exception {
        Field field = target.getClass().getField(name);
        return (String) field.get(target);
    }

    private static JsonObject sentEvent(String subscription) throws Exception {
        String body = FakeApi.fixture(slug, subscription);
        return new JsonParser().parse(body).getAsJsonObject().getAsJsonObject("event");
    }

    private static String wrap(JsonObject event) {
        JsonObject body = new JsonObject();
        body.add("event", event);
        return body.toString();
    }

    private static String pageBody(String cursor, JsonObject... events) {
        JsonArray list = new JsonArray();
        for (JsonObject event : events) {
            list.add(event);
        }
        JsonObject body = new JsonObject();
        body.add("events", list);
        body.add("cursor", cursor == null ? com.google.gson.JsonNull.INSTANCE : new JsonPrimitive(cursor));
        return body.toString();
    }

    // A text in a Long field: Gson refuses it, so the whole event fails to decode.
    private static JsonObject undecodableAmount() throws Exception {
        JsonObject event = sentEvent("str-ted-request.in");
        event.getAsJsonObject("log").getAsJsonObject("request").addProperty("amount", "not a number");
        return event;
    }

    private static JsonObject notAnObjectError() throws Exception {
        JsonObject event = sentEvent("str-ted-request.in");
        JsonArray errors = new JsonArray();
        errors.add(new JsonPrimitive("rejected"));
        event.getAsJsonObject("log").add("errors", errors);
        return event;
    }
}
