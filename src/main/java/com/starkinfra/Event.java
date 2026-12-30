package com.starkinfra;


import com.google.gson.*;
import com.starkbank.ellipticcurve.Signature;
import com.starkbank.ellipticcurve.utils.ByteString;
import com.starkinfra.utils.*;
import com.starkcore.utils.SubResource;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

import java.util.*;
import java.lang.reflect.Type;


public class Event extends Resource {
    /**
     * Webhook Event object
     * <p>
     * An Event is the notification received from the subscription to the Webhook.
     * Events cannot be created, but may be retrieved from the Stark Infra API to
     * list all generated updates on entities.
     * <p>
     * Parameters:
     * id [string]: unique id returned when the event is created. ex: "5656565656565656"
     * created [string]: creation datetime for the notification event. ex: "2020-03-10 10:30:00.000000+00:00"
     * isDelivered [bool]: true if the event has been successfully delivered to the user url. ex: false
     * subscription [string]: service that triggered this event. ex: "pix-key". Options: "pix-request.in", "pix-request.out", "pix-reversal.in", "pix-reversal.out", "pix-pull-subscription", "pix-pull-request", "pix-internal-transaction-report", "pix-key", "pix-key-holmes", "pix-claim", "pix-infraction", "pix-chargeback", "pix-dispute", "str-ted-request.in", "str-ted-request.out", "str-ted-reversal.in", "str-ted-reversal.out", "str-external-request.in", "str-external-request.out", "str-institution-request.in", "str-institution-request.out", "str-institution-reversal.in", "str-institution-reversal.out", "str-internal-request.in", "str-internal-request.out", "str-judicial-request.out", "str-bacen-payment", "str-bacen-payment-request", "str-internal-request-scheduler", "bacen-user-permission-holmes", "issuing-card", "issuing-holder", "issuing-purchase", "issuing-invoice", "credit-note", "business-identity", "credit-holmes". Names are matched by containment, in a fixed order, so a subscription whose name contains one of the STR event names above (for example, the name with a suffix) arrives in that name's class, and if its log has another shape the read throws; a subscription whose name contains none of the event names keeps the log as a raw JsonObject, in an Event.UnknownEvent
     * workspaceId [string]: ID of the Workspace that generated this event. Mostly used when multiple Workspaces have Webhooks registered to the same endpoint. ex: "4545454545454545"
     *
     */
    static ClassData data = new ClassData(Event.class, "Event");

    public String created;
    public Boolean isDelivered;
    public String subscription;
    public String workspaceId;

    /**
     * Webhook Event object
     * <p>
     * An Event is the notification received from the subscription to the Webhook.
     * Events cannot be created, but may be retrieved from the Stark Infra API to
     * list all generated updates on entities.
     * <p>
     * Parameters:
     * @param id [string]: unique id returned when the event is created. ex: "5656565656565656"
     * @param created [string]: creation datetime for the notification event. ex: "2020-03-10 10:30:00.000000+00:00"
     * @param isDelivered [bool]: true if the event has been successfully delivered to the user url. ex: false
     * @param subscription [string]: service that triggered this event. ex: "pix-key". Options: "pix-request.in", "pix-request.out", "pix-reversal.in", "pix-reversal.out", "pix-pull-subscription", "pix-pull-request", "pix-internal-transaction-report", "pix-key", "pix-key-holmes", "pix-claim", "pix-infraction", "pix-chargeback", "pix-dispute", "str-ted-request.in", "str-ted-request.out", "str-ted-reversal.in", "str-ted-reversal.out", "str-external-request.in", "str-external-request.out", "str-institution-request.in", "str-institution-request.out", "str-institution-reversal.in", "str-institution-reversal.out", "str-internal-request.in", "str-internal-request.out", "str-judicial-request.out", "str-bacen-payment", "str-bacen-payment-request", "str-internal-request-scheduler", "bacen-user-permission-holmes", "issuing-card", "issuing-holder", "issuing-purchase", "issuing-invoice", "credit-note", "business-identity", "credit-holmes". Names are matched by containment, in a fixed order, so a subscription whose name contains one of the STR event names above (for example, the name with a suffix) arrives in that name's class, and if its log has another shape the read throws; a subscription whose name contains none of the event names keeps the log as a raw JsonObject, in an Event.UnknownEvent
     * @param workspaceId [string]: ID of the Workspace that generated this event. Mostly used when multiple Workspaces have Webhooks registered to the same endpoint. ex: "4545454545454545"
     */
    public Event(String created, Boolean isDelivered, String subscription, String id, String workspaceId
    ) {
        super(id);
        this.created = created;
        this.isDelivered = isDelivered;
        this.subscription = subscription;
        this.workspaceId = workspaceId;
    }

    public static class Deserializer implements JsonDeserializer<Event> {
        @Override
        public Event deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context)
                throws JsonParseException {
            JsonObject jsonObject = json.getAsJsonObject();
            JsonElement type = jsonObject.get("subscription");
            if (type == null) {
                return null;
            }
            String stringType = type.getAsString();
            if (stringType.contains("pix-pull-request")) {
                return context.deserialize(jsonObject, PixPullRequestEvent.class);
            }
            if (stringType.contains("pix-pull-subscription")) {
                return context.deserialize(jsonObject, PixPullSubscriptionEvent.class);
            }
            if (stringType.contains("pix-request")) {
                return context.deserialize(jsonObject, PixRequestEvent.class);
            }
            if (stringType.contains("pix-reversal")) {
                return context.deserialize(jsonObject, PixReversalEvent.class);
            }
            if (stringType.contains("pix-chargeback")) {
                return context.deserialize(jsonObject, PixChargebackEvent.class);
            }
            if (stringType.contains("pix-infraction")) {
                return context.deserialize(jsonObject, PixInfractionEvent.class);
            }
            if (stringType.contains("pix-dispute")) {
                return context.deserialize(jsonObject, PixDisputeEvent.class);
            }
            if (stringType.contains("pix-key")) {
                return context.deserialize(jsonObject, PixKeyEvent.class);
            }
            if (stringType.contains("pix-claim")) {
                return context.deserialize(jsonObject, PixClaimEvent.class);
            }
            if (stringType.contains("issuing-card")) {
                return context.deserialize(jsonObject, IssuingCardEvent.class);
            }
            if (stringType.contains("issuing-invoice")) {
                return context.deserialize(jsonObject, IssuingInvoiceEvent.class);
            }
            if (stringType.contains("issuing-purchase")) {
                return context.deserialize(jsonObject, IssuingPurchaseEvent.class);
            }
            if (stringType.contains("credit-note")) {
                return context.deserialize(jsonObject, CreditNoteEvent.class);
            }
            if (stringType.contains("business-identity")) {
                return context.deserialize(jsonObject, BusinessIdentityEvent.class);
            }
            // Longer names first: contains() would match str-internal-request inside the scheduler name, and str-bacen-payment inside the request name.
            if (stringType.contains("str-ted-request")) {
                return context.deserialize(jsonObject, StrTedRequestEvent.class);
            }
            if (stringType.contains("str-ted-reversal")) {
                return context.deserialize(jsonObject, StrTedReversalEvent.class);
            }
            if (stringType.contains("str-external-request")) {
                return context.deserialize(jsonObject, StrExternalRequestEvent.class);
            }
            if (stringType.contains("str-institution-request")) {
                return context.deserialize(jsonObject, StrInstitutionRequestEvent.class);
            }
            if (stringType.contains("str-institution-reversal")) {
                return context.deserialize(jsonObject, StrInstitutionReversalEvent.class);
            }
            if (stringType.contains("str-internal-request-scheduler")) {
                return context.deserialize(jsonObject, StrInternalRequestSchedulerEvent.class);
            }
            if (stringType.contains("str-internal-request")) {
                return context.deserialize(jsonObject, StrInternalRequestEvent.class);
            }
            if (stringType.contains("str-judicial-request")) {
                return context.deserialize(jsonObject, StrJudicialRequestEvent.class);
            }
            if (stringType.contains("str-bacen-payment-request")) {
                return context.deserialize(jsonObject, StrBacenPaymentRequestEvent.class);
            }
            if (stringType.contains("str-bacen-payment")) {
                return context.deserialize(jsonObject, StrBacenPaymentEvent.class);
            }
            if (stringType.contains("bacen-user-permission-holmes")) {
                return context.deserialize(jsonObject, BacenUserPermissionHolmesEvent.class);
            }
            return context.deserialize(jsonObject, UnknownEvent.class);
        }
    }

    public final static class PixRequestEvent extends Event {
        public PixRequest.Log log;

        public PixRequestEvent(PixRequest.Log log, String created, Boolean isDelivered, String subscription, String id, String workspaceId) {
            super(created, isDelivered, subscription, id, workspaceId);
            this.log = log;
        }
    }

    public final static class PixKeyEvent extends Event {
        public PixKey.Log log;

        public PixKeyEvent(PixKey.Log log, String created, Boolean isDelivered, String subscription, String id, String workspaceId) {
            super(created, isDelivered, subscription, id, workspaceId);
            this.log = log;
        }
    }

    public final static class PixClaimEvent extends Event {
        public PixClaim.Log log;

        public PixClaimEvent(PixClaim.Log log, String created, Boolean isDelivered, String subscription, String id, String workspaceId) {
            super(created, isDelivered, subscription, id, workspaceId);
            this.log = log;
        }
    }

    public final static class PixInfractionEvent extends Event {
        public PixInfraction.Log log;

        public PixInfractionEvent(PixInfraction.Log log, String created, Boolean isDelivered, String subscription, String id, String workspaceId) {
            super(created, isDelivered, subscription, id, workspaceId);
            this.log = log;
        }
    }

    public final static class PixChargebackEvent extends Event {
        public PixChargeback.Log log;

        public PixChargebackEvent(PixChargeback.Log log, String created, Boolean isDelivered, String subscription, String id, String workspaceId) {
            super(created, isDelivered, subscription, id, workspaceId);
            this.log = log;
        }
    }

    public final static class PixDisputeEvent extends Event {
        public PixDispute.Log log;

        public PixDisputeEvent(PixDispute.Log log, String created, Boolean isDelivered, String subscription, String id, String workspaceId) {
            super(created, isDelivered, subscription, id, workspaceId);
            this.log = log;
        }
    }

    public final static class PixReversalEvent extends Event {
        public PixReversal.Log log;

        public PixReversalEvent(PixReversal.Log log, String created, Boolean isDelivered, String subscription, String id, String workspaceId) {
            super(created, isDelivered, subscription, id, workspaceId);
            this.log = log;
        }
    }

    public final static class PixPullRequestEvent extends Event {
        public PixPullRequest.Log log;

        public PixPullRequestEvent(PixPullRequest.Log log, String created, Boolean isDelivered, String subscription, String id, String workspaceId) {
            super(created, isDelivered, subscription, id, workspaceId);
            this.log = log;
        }
    }

    public final static class PixPullSubscriptionEvent extends Event {
        public PixPullSubscription.Log log;

        public PixPullSubscriptionEvent(PixPullSubscription.Log log, String created, Boolean isDelivered, String subscription, String id, String workspaceId) {
            super(created, isDelivered, subscription, id, workspaceId);
            this.log = log;
        }
    }

    public final static class IssuingCardEvent extends Event {
        public IssuingCard.Log log;

        public IssuingCardEvent(IssuingCard.Log log, String created, Boolean isDelivered, String subscription, String id, String workspaceId) {
            super(created, isDelivered, subscription, id, workspaceId);
            this.log = log;
        }
    }

    public final static class IssuingInvoiceEvent extends Event {
        public IssuingInvoice.Log log;

        public IssuingInvoiceEvent(IssuingInvoice.Log log, String created, Boolean isDelivered, String subscription, String id, String workspaceId) {
            super(created, isDelivered, subscription, id, workspaceId);
            this.log = log;
        }
    }

    public final static class IssuingPurchaseEvent extends Event {
        public IssuingPurchase.Log log;

        public IssuingPurchaseEvent(IssuingPurchase.Log log, String created, Boolean isDelivered, String subscription, String id, String workspaceId) {
            super(created, isDelivered, subscription, id, workspaceId);
            this.log = log;
        }
    }

    public final static class CreditNoteEvent extends Event {
        public CreditNote.Log log;

        public CreditNoteEvent(CreditNote.Log log, String created, Boolean isDelivered, String subscription, String id, String workspaceId) {
            super(created, isDelivered, subscription, id, workspaceId);
            this.log = log;
        }
    }

    public final static class BusinessIdentityEvent extends Event {
        public BusinessIdentity.Log log;

        public BusinessIdentityEvent(BusinessIdentity.Log log, String created, Boolean isDelivered, String subscription, String id, String workspaceId) {
            super(created, isDelivered, subscription, id, workspaceId);
            this.log = log;
        }
    }

    public final static class StrTedRequestEvent extends Event {
        public StrTedRequest.Log log;

        public StrTedRequestEvent(StrTedRequest.Log log, String created, Boolean isDelivered, String subscription, String id, String workspaceId) {
            super(created, isDelivered, subscription, id, workspaceId);
            this.log = log;
        }
    }

    public final static class StrTedReversalEvent extends Event {
        public StrTedReversal.Log log;

        public StrTedReversalEvent(StrTedReversal.Log log, String created, Boolean isDelivered, String subscription, String id, String workspaceId) {
            super(created, isDelivered, subscription, id, workspaceId);
            this.log = log;
        }
    }

    public final static class StrExternalRequestEvent extends Event {
        public StrExternalRequest.Log log;

        public StrExternalRequestEvent(StrExternalRequest.Log log, String created, Boolean isDelivered, String subscription, String id, String workspaceId) {
            super(created, isDelivered, subscription, id, workspaceId);
            this.log = log;
        }
    }

    public final static class StrInstitutionRequestEvent extends Event {
        public StrInstitutionRequest.Log log;

        public StrInstitutionRequestEvent(StrInstitutionRequest.Log log, String created, Boolean isDelivered, String subscription, String id, String workspaceId) {
            super(created, isDelivered, subscription, id, workspaceId);
            this.log = log;
        }
    }

    public final static class StrInstitutionReversalEvent extends Event {
        public StrInstitutionReversal.Log log;

        public StrInstitutionReversalEvent(StrInstitutionReversal.Log log, String created, Boolean isDelivered, String subscription, String id, String workspaceId) {
            super(created, isDelivered, subscription, id, workspaceId);
            this.log = log;
        }
    }

    public final static class StrInternalRequestEvent extends Event {
        public StrInternalRequest.Log log;

        public StrInternalRequestEvent(StrInternalRequest.Log log, String created, Boolean isDelivered, String subscription, String id, String workspaceId) {
            super(created, isDelivered, subscription, id, workspaceId);
            this.log = log;
        }
    }

    public final static class StrJudicialRequestEvent extends Event {
        public StrJudicialRequest.Log log;

        public StrJudicialRequestEvent(StrJudicialRequest.Log log, String created, Boolean isDelivered, String subscription, String id, String workspaceId) {
            super(created, isDelivered, subscription, id, workspaceId);
            this.log = log;
        }
    }

    public final static class StrBacenPaymentEvent extends Event {
        public StrBacenPayment.Log log;

        public StrBacenPaymentEvent(StrBacenPayment.Log log, String created, Boolean isDelivered, String subscription, String id, String workspaceId) {
            super(created, isDelivered, subscription, id, workspaceId);
            this.log = log;
        }
    }

    public final static class StrBacenPaymentRequestEvent extends Event {
        public StrBacenPaymentRequest.Log log;

        public StrBacenPaymentRequestEvent(StrBacenPaymentRequest.Log log, String created, Boolean isDelivered, String subscription, String id, String workspaceId) {
            super(created, isDelivered, subscription, id, workspaceId);
            this.log = log;
        }
    }

    public final static class StrInternalRequestSchedulerEvent extends Event {
        public StrInternalRequestScheduler.Log log;

        public StrInternalRequestSchedulerEvent(StrInternalRequestScheduler.Log log, String created, Boolean isDelivered, String subscription, String id, String workspaceId) {
            super(created, isDelivered, subscription, id, workspaceId);
            this.log = log;
        }
    }

    public final static class BacenUserPermissionHolmesEvent extends Event {
        public BacenUserPermissionHolmes.Log log;

        public BacenUserPermissionHolmesEvent(BacenUserPermissionHolmes.Log log, String created, Boolean isDelivered, String subscription, String id, String workspaceId) {
            super(created, isDelivered, subscription, id, workspaceId);
            this.log = log;
        }
    }

    public final static class UnknownEvent extends Event {
        public JsonObject log;

        public UnknownEvent(JsonObject log, String created, Boolean isDelivered, String subscription, String id, String workspaceId) {
            super(created, isDelivered, subscription, id, workspaceId);
            this.log = log;
        }
    }

    /**
     * Retrieve a specific notification Event
     * <p>
     * Receive a single notification Event object previously created in the Stark Infra API by passing its id
     * If the log of a STR or BacenUserPermissionHolmes event cannot be decoded, the method throws; see "Process STR events" in the README.
     * <p>
     * Parameters:
     * @param id [string]: object unique id. ex: "5656565656565656"
     * <p>
     * Return:
     * @return Event object with updated attributes
     * @throws Exception error in the request
     */
    public static Event get(String id) throws Exception {
        return Event.get(id, null);
    }

    /**
     * Retrieve a specific notification Event
     * <p>
     * Receive a single notification Event object previously created in the Stark Infra API by passing its id
     * If the log of a STR or BacenUserPermissionHolmes event cannot be decoded, the method throws; see "Process STR events" in the README.
     * <p>
     * Parameters:
     * @param id [string]: object unique id. ex: "5656565656565656"
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if starkinfra.Settings.user was set before function call
     * <p>
     * Return:
     * @return Event object with updated attributes
     * @throws Exception error in the request
     */
    public static Event get(String id, User user) throws Exception {

        String event = Rest.getRaw("/event/" + id, user).content();

        Gson gson = GsonEvent.getInstance();
        return gson.fromJson(
                new Gson().fromJson(event, JsonObject.class).get("event").getAsJsonObject(),
                Event.class
        );
    }

    /**
     * Retrieve notification Events
     * <p>
     * Receive a generator of notification Event objects previously created in the Stark Infra API.
     * Use this function instead of page if you want to stream the objects without worrying about cursors and pagination.
     * If the log of a STR or BacenUserPermissionHolmes event cannot be decoded, the iteration throws at that event; see "Process STR events" in the README.
     * <p>
     * Parameters:
     * @param params map of parameters for the query
     * limit [integer, default null]: maximum number of objects to be retrieved. Unlimited if null. ex: 35
     * after [string, default null]: date filter for objects created only after specified date. ex: "2020-03-10"
     * before [string, default null]: date filter for objects created only before specified date. ex: "2020-03-10"
     * isDelivered [bool, default null]: bool to filter successfully delivered events. ex: true or false
     * <p>
     * Return:
     * @return generator of Event objects with updated attributes
     * @throws Exception error in the request
     */
    public static Generator<Event> query(Map<String, Object> params) throws Exception {
        return Event.query(params, null);
    }

    /**
     * Retrieve notification Events
     * <p>
     * Receive a generator of notification Event objects previously created in the Stark Infra API.
     * Use this function instead of page if you want to stream the objects without worrying about cursors and pagination.
     * If the log of a STR or BacenUserPermissionHolmes event cannot be decoded, the iteration throws at that event; see "Process STR events" in the README.
     * <p>
     * Parameters:
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if starkinfra.Settings.user was set before function call
     * <p>
     * Return:
     * @return generator of Event objects with updated attributes
     * @throws Exception error in the request
     */
    public static Generator<Event> query(User user) throws Exception {
        return Event.query(new HashMap<>(), user);
    }

    /**
     * Retrieve notification Events
     * <p>
     * Receive a generator of notification Event objects previously created in the Stark Infra API.
     * Use this function instead of page if you want to stream the objects without worrying about cursors and pagination.
     * If the log of a STR or BacenUserPermissionHolmes event cannot be decoded, the iteration throws at that event; see "Process STR events" in the README.
     * <p>
     * Return:
     * @return generator of Event objects with updated attributes
     * @throws Exception error in the request
     */
    public static Generator<Event> query() throws Exception {
        return Event.query(new HashMap<>(), null);
    }

    /**
     * Retrieve notification Events
     * <p>
     * Receive a generator of notification Event objects previously created in the Stark Infra API.
     * Use this function instead of page if you want to stream the objects without worrying about cursors and pagination.
     * If the log of a STR or BacenUserPermissionHolmes event cannot be decoded, the iteration throws at that event; see "Process STR events" in the README.
     * <p>
     * Parameters:
     * @param params map of parameters for the query
     * limit [integer, default null]: maximum number of objects to be retrieved. Unlimited if null. ex: 35
     * after [string, default null]: date filter for objects created only after specified date. ex: "2020-03-10"
     * before [string, default null]: date filter for objects created only before specified date. ex: "2020-03-10"
     * isDelivered [bool, default null]: bool to filter successfully delivered events. ex: true or false
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if starkinfra.Settings.user was set before function call
     * <p>
     * Return:
     * @return generator of Event objects with updated attributes
     * @throws Exception error in the request
     */
    public static Generator<Event> query(Map<String, Object> params, User user) throws Exception {

        return new Generator<Event>() {
            public void run() throws Exception {
                Map<String, Object> paramsCopy = new HashMap();
                Iterator var2 = params.entrySet().iterator();

                while(var2.hasNext()) {
                    Map.Entry<String, Object> entry = (Map.Entry)var2.next();
                    paramsCopy.put((String)entry.getKey(), entry.getValue());
                }

                Integer limit = (Integer)paramsCopy.get("limit");
                String cursor = null;

                do {
                    paramsCopy.put("cursor", cursor);
                    if (limit != null) {
                        paramsCopy.put("limit", limit > 100 ? "100" : limit.toString());
                        limit = limit - 100;
                    }

                    String content = Rest.getRaw("/event", paramsCopy, user).content();
                    Gson gson = GsonEvent.getInstance();
                    JsonObject contentJson = gson.fromJson(content, JsonObject.class).getAsJsonObject();
                    JsonElement cursorJson = contentJson.get("cursor");
                    cursor = cursorJson != null ? (cursorJson.isJsonNull() ? "" : cursorJson.getAsString()) : null;
                    JsonArray jsonArray = contentJson.get("events").getAsJsonArray();
                    Iterator var9 = jsonArray.iterator();

                    while(var9.hasNext()) {
                        JsonElement resourceElement = (JsonElement)var9.next();
                        JsonObject jsonObject = resourceElement.getAsJsonObject();
                        Event element = gson.fromJson(
                                jsonObject,
                                Event.class
                        );
                        if (element == null) {
                            break;
                        }

                        this.yield(element);
                    }
                } while(cursor != null && !cursor.isEmpty() && (limit == null || limit > 0));

            }
        };
    }

    public final static class Page {
        public List<Event> events;
        public String cursor;

        public Page(List<Event> events, String cursor) {
            this.events = events;
            this.cursor = cursor;
        }
    }

    /**
     * Retrieve paged Events
     * <p>
     * Receive a list of up to 100 Event objects previously created in the Stark Infra API and the cursor to the next page.
     * Use this function instead of query if you want to manually page your requests.
     * If the log of a STR or BacenUserPermissionHolmes event cannot be decoded, the method throws and the page and its cursor are lost; see "Process STR events" in the README.
     * <p>
     * Parameters:
     * @param params map of parameters for the query
     * cursor [string, default null]: cursor returned on the previous page function call
     * limit [integer, default 100]: maximum number of objects to be retrieved. It must be an integer between 1 and 100. ex: 50
     * after [string, default null]: date filter for objects created only after specified date. ex: "2020-03-10"
     * before [string, default null]: date filter for objects created only before specified date. ex: "2020-03-10"
     * isDelivered [bool, default null]: bool to filter successfully delivered events. ex: true or false
     * <p>
     * Return:
     * @return Event.Page object:
     * Event.Page.events: list of Event objects with updated attributes
     * Event.Page.cursor: cursor to retrieve the next page of Event objects
     * @throws Exception error in the request
     */
    public static Page page(Map<String, Object> params) throws Exception {
        return page(params, null);
    }

    /**
     * Retrieve paged Events
     * <p>
     * Receive a list of up to 100 Event objects previously created in the Stark Infra API and the cursor to the next page.
     * Use this function instead of query if you want to manually page your requests.
     * If the log of a STR or BacenUserPermissionHolmes event cannot be decoded, the method throws and the page and its cursor are lost; see "Process STR events" in the README.
     * <p>
     * Parameters:
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if starkinfra.Settings.user was set before function call
     * <p>
     * Return:
     * @return Event.Page object:
     * Event.Page.events: list of Event objects with updated attributes
     * Event.Page.cursor: cursor to retrieve the next page of Event objects
     * @throws Exception error in the request
     */
    public static Page page(User user) throws Exception {
        return page(new HashMap<>(), user);
    }

    /**
     * Retrieve paged Events
     * <p>
     * Receive a list of up to 100 Event objects previously created in the Stark Infra API and the cursor to the next page.
     * Use this function instead of query if you want to manually page your requests.
     * If the log of a STR or BacenUserPermissionHolmes event cannot be decoded, the method throws and the page and its cursor are lost; see "Process STR events" in the README.
     * <p>
     * Return:
     * @return Event.Page object:
     * Event.Page.events: list of Event objects with updated attributes
     * Event.Page.cursor: cursor to retrieve the next page of Event objects
     * @throws Exception error in the request
     */
    public static Page page() throws Exception {
        return page(new HashMap<>(), null);
    }

    /**
     * Retrieve paged Events
     * <p>
     * Receive a list of up to 100 Event objects previously created in the Stark Infra API and the cursor to the next page.
     * Use this function instead of query if you want to manually page your requests.
     * If the log of a STR or BacenUserPermissionHolmes event cannot be decoded, the method throws and the page and its cursor are lost; see "Process STR events" in the README.
     * <p>
     * Parameters:
     * @param params map of parameters for the query
     * cursor [string, default null]: cursor returned on the previous page function call
     * limit [integer, default 100]: maximum number of objects to be retrieved. It must be an integer between 1 and 100. ex: 50
     * after [string, default null]: date filter for objects created only after specified date. ex: "2020-03-10"
     * before [string, default null]: date filter for objects created only before specified date. ex: "2020-03-10"
     * isDelivered [bool, default null]: bool to filter successfully delivered events. ex: true or false
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if starkinfra.Settings.user was set before function call
     * <p>
     * Return:
     * @return Event.Page object:
     * Event.Page.events: list of Event objects with updated attributes
     * Event.Page.cursor: cursor to retrieve the next page of Event objects
     * @throws Exception error in the request
     */
    public static Page page(Map<String, Object> params, User user) throws Exception {
        String page = Rest.getRaw("/event", params, user).content();
        Gson gson = GsonEvent.getInstance();
        JsonArray pages = gson.fromJson(page, JsonObject.class).get("events").getAsJsonArray();

        List<Event> events = new ArrayList<>();
        for (JsonElement event: pages) {
            events.add(gson.fromJson(
                    event.getAsJsonObject(),
                    Event.class
            ));
        }
        return new Page(events, gson.fromJson(page, JsonObject.class).get("cursor").getAsString());
    }

    /**
     * Delete notification Events
     * <p>
     * Delete a list of notification Event entities previously created in the Stark Infra API
     * If the log of a STR or BacenUserPermissionHolmes event cannot be decoded, the method throws after the request was sent, so the event may already be deleted. Event.get decodes the same log, so read the event raw with Rest.getRaw and check what was applied before repeating the call; see "Process STR events" in the README.
     * <p>
     * Parameters:
     * @param id [string]: Event unique id. ex: "5656565656565656"
     * <p>
     * Return:
     * @return deleted Event object
     * @throws Exception error in the request
     */
    public static Event delete(String id) throws Exception {
        return Event.delete(id, null);
    }

    /**
     * Delete notification Events
     * <p>
     * Delete a list of notification Event entities previously created in the Stark Infra API
     * If the log of a STR or BacenUserPermissionHolmes event cannot be decoded, the method throws after the request was sent, so the event may already be deleted. Event.get decodes the same log, so read the event raw with Rest.getRaw and check what was applied before repeating the call; see "Process STR events" in the README.
     * <p>
     * Parameters:
     * @param id [string]: Event unique id. ex: "5656565656565656"
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if starkinfra.Settings.user was set before function call
     * <p>
     * Return:
     * @return deleted Event object
     * @throws Exception error in the request
     */
    public static Event delete(String id, User user) throws Exception {
        String event = Rest.deleteRaw("/event/" + id, user).content();

        Gson gson = GsonEvent.getInstance();
        return gson.fromJson(
                new Gson().fromJson(event, JsonObject.class).get("event").getAsJsonObject(),
                Event.class
        );
    }

    /**
     * Update notification Event entity
     * <p>
     * Update notification Event by passing id.
     * If isDelivered is True, the event will no longer be returned on queries with isDelivered=False.
     * If the log of a STR or BacenUserPermissionHolmes event cannot be decoded, the method throws after the request was sent, so the change may already be applied. Event.get decodes the same log, so read the event raw with Rest.getRaw and check what was applied before repeating the call; see "Process STR events" in the README.
     * <p>
     * Parameters:
     * @param id [string]: Event unique ids. ex: "5656565656565656"
     * @param patchData map of parameters to patch
     * isDelivered [bool]: If True and event hasn't been delivered already, event will be set as delivered. ex: true
     * <p>
     * Return:
     * @return Event object with updated attributes
     * @throws Exception error in the request
     */
    public static Event update(String id, Map<String, Object> patchData) throws Exception {
        return Event.update(id, patchData, null);
    }

    /**
     * Update notification Event entity
     * <p>
     * Update notification Event by passing id.
     * If isDelivered is True, the event will no longer be returned on queries with isDelivered=false.
     * If the log of a STR or BacenUserPermissionHolmes event cannot be decoded, the method throws after the request was sent, so the change may already be applied. Event.get decodes the same log, so read the event raw with Rest.getRaw and check what was applied before repeating the call; see "Process STR events" in the README.
     * <p>
     * Parameters:
     * @param id [string]: Event unique ids. ex: "5656565656565656"
     * @param patchData map of properties to patch
     * isDelivered [bool]: If True and event hasn't been delivered already, event will be set as delivered. ex: true
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if starkinfra.Settings.user was set before function call
     * <p>
     * Return:
     * @return Event object with updated attributes
     * @throws Exception error in the request
     */
    public static Event update(String id, Map<String, Object> patchData, User user) throws Exception {
        String event = Rest.patchRaw("/event/" + id, patchData, user).content();

        Gson gson = GsonEvent.getInstance();

        return gson.fromJson(
                new Gson().fromJson(event, JsonObject.class).get("event").getAsJsonObject(),
                Event.class
        );
    }

    /**
     * Create single notification Event from a content string
     * <p>
     * Create a single Event object received from event listening at subscribed user endpoint.
     * If the provided digital signature does not check out with the Stark public key, a
     * com.starkcore.error.InvalidSignatureError will be raised.
     * If the log of a STR or BacenUserPermissionHolmes event cannot be decoded, the method throws; see "Process STR events" in the README.
     * <p>
     * Parameters:
     * @param content [String]: response content from request received at user endpoint (not parsed)
     * @param signature [String]: base-64 digital signature received at response header "digital-signature"
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if starkinfra.Settings.user was set before function call
     * <p>
     * Return:
     * @return Event object with updated attributes
     * @throws Exception error in the request
     */

    public static Event parse(String content, String signature, User user) throws Exception {

        content = Parse.verify(content, signature, user);

        Gson gson = GsonEvent.getInstance();

        return gson.fromJson(
                new Gson().fromJson(content, JsonObject.class).get("event").getAsJsonObject(),
                Event.class
        );
    }

    /**
     * Create single notification Event from a content string
     * <p>
     * Create a single Event object received from event listening at subscribed user endpoint.
     * If the provided digital signature does not check out with the Stark public key, a
     * com.starkcore.error.InvalidSignatureError will be raised.
     * If the log of a STR or BacenUserPermissionHolmes event cannot be decoded, the method throws; see "Process STR events" in the README.
     * <p>
     * Parameters:
     * @param content [String]: response content from request received at user endpoint (not parsed)
     * @param signature [String]: base-64 digital signature received at response header "digital-signature"
     * <p>
     * Return:
     * @return Event object with updated attributes
     * @throws Exception error in the request
     */

    public static Event parse(String content, String signature) throws Exception {

        content = Parse.verify(content, signature, Settings.user);

        Gson gson = GsonEvent.getInstance();

        return gson.fromJson(
                new Gson().fromJson(content, JsonObject.class).get("event").getAsJsonObject(),
                Event.class
        );
    }

    public final static class Attempt extends Resource {

        static ClassData data = new ClassData(Attempt.class, "EventAttempt");

        public String code;
        public String message;
        public String eventId;
        public String webhookId;
        public String created;

        /**
         * Event.Attempt object
         * <p>
         * When an Event delivery fails, an event attempt will be registered.
         * It carries information meant to help you debug event reception issues.
         * <p>
         * Parameters:
         * @param id [string]: unique id that identifies the delivery attempt. ex: "5656565656565656"
         * @param code [string]: delivery error code. ex: badHttpStatus, badConnection, timeout
         * @param message [string]: delivery error full description. ex: "HTTP POST request returned status 404"
         * @param eventId [string]: ID of the Event whose delivery failed. ex: "4848484848484848"
         * @param webhookId [string]: ID of the Webhook that triggered this event. ex: "5656565656565656"
         * @param created [string]: datetime representing the moment when the attempt was made. ex: "2020-03-10 10:30:00.000000+00:00"
         */
        public Attempt(String id, String code, String message, String eventId, String webhookId, String created) {
            super(id);
            this.code = code;
            this.message = message;
            this.eventId = eventId;
            this.webhookId = webhookId;
            this.created = created;
        }

        /**
         * Retrieve a specific Event.Attempt
         * <p>
         * Receive a single Event.Attempt object previously created by the Stark Infra API by its id
         * <p>
         * @param id [string]: object unique id. ex: "5656565656565656"
         * <p>
         * Return:
         * @return Event.Attempt object with updated attributes
         * @throws Exception error in the request
         */
        public static Attempt get(String id) throws Exception {
            return Attempt.get(id, null);
        }

        /**
         * Retrieve a specific Event.Attempt
         * <p>
         * Receive a single Event.Attempt object previously created by the Stark Infra API by its id
         * <p>
         * @param id [string]: object unique id. ex: "5656565656565656"
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if starkinfra.Settings.user was set before function call
         * <p>
         * Return:
         * @return Event.Attempt object with updated attributes
         * @throws Exception error in the request
         */
        public static Attempt get(String id, User user) throws Exception {
            return Rest.getId(data, id, user);
        }

        /**
         * Retrieve Attempts
         * <p>
         * Receive a generator of Event.Attempt objects previously created in the Stark Infra API
         * <p>
         * Parameters:
         * @param params map of parameters for the query
         * limit [integer, default null]: maximum number of objects to be retrieved. Unlimited if null. ex: 35
         * after [string, default null]: date filter for objects created only after specified date. ex: "2020-03-10"
         * before [string, default null]: date filter for objects created only before specified date. ex: "2020-03-10"
         * eventIds [list of strings, default null]: list of Event ids to filter attempts. ex: ["5656565656565656", "4545454545454545"]
         * webhookIds [list of strings, default null]: list of Webhook ids to filter attempts. ex: ["5656565656565656", "4545454545454545"]
         * <p>
         * Return:
         * @return generator of Event.Attempt objects with updated attributes
         * @throws Exception error in the request
         */
        public static Generator<Attempt> query(Map<String, Object> params) throws Exception {
            return Attempt.query(params, null);
        }

        /**
         * Retrieve Attempts
         * <p>
         * Receive a generator of Event.Attempt objects previously created in the Stark Infra API
         * <p>
         * Parameters:
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if starkinfra.Settings.user was set before function call
         * <p>
         * Return:
         * @return generator of Event.Attempt objects with updated attributes
         * @throws Exception error in the request
         */
        public static Generator<Attempt> query(User user) throws Exception {
            return Attempt.query(new HashMap<>(), user);
        }

        /**
         * Retrieve Attempts
         * <p>
         * Receive a generator of Event.Attempt objects previously created in the Stark Infra API
         * <p>
         * Return:
         * @return generator of Event.Attempt objects with updated attributes
         * @throws Exception error in the request
         */
        public static Generator<Attempt> query() throws Exception {
            return Attempt.query(new HashMap<>(), null);
        }

        /**
         * Retrieve Attempts
         * <p>
         * Receive a generator of Event.Attempt objects previously created in the Stark Infra API
         * <p>
         * Parameters:
         * @param params map of parameters for the query
         * limit [integer, default null]: maximum number of objects to be retrieved. Unlimited if null. ex: 35
         * after [string, default null]: date filter for objects created only after specified date. ex: "2020-03-10"
         * before [string, default null]: date filter for objects created only before specified date. ex: "2020-03-10"
         * eventIds [list of strings, default null]: list of Event ids to filter attempts. ex: ["5656565656565656", "4545454545454545"]
         * webhookIds [list of strings, default null]: list of Webhook ids to filter attempts. ex: ["5656565656565656", "4545454545454545"]
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if starkinfra.Settings.user was set before function call
         * <p>
         * Return:
         * @return generator of Event.Attempt objects with updated attributes
         * @throws Exception error in the request
         */
        public static Generator<Attempt> query(Map<String, Object> params, User user) throws Exception {
            return Rest.getStream(data, params, user);
        }

        public final static class Page {
            public List<Attempt> attempts;
            public String cursor;

            public Page(List<Attempt> attempts, String cursor) {
                this.attempts = attempts;
                this.cursor = cursor;
            }
        }

        /**
         * Retrieve paged Attempts
         * <p>
         * Receive a list of up to 100 Event.Attempt objects previously created in the Stark Infra API and the cursor to the next page.
         * Use this function instead of query if you want to manually page your requests.
         * <p>
         * Parameters:
         * @param params map of parameters for the query
         * cursor [string, default null]: cursor returned on the previous page function call
         * limit [integer, default 100]: maximum number of objects to be retrieved. It must be an integer between 1 and 100. ex: 50
         * after [string, default null]: date filter for objects created only after specified date. ex: "2020-03-10"
         * before [string, default null]: date filter for objects created only before specified date. ex: "2020-03-10"
         * eventIds [list of strings, default null]: list of Event ids to filter attempts. ex: ["5656565656565656", "4545454545454545"]
         * webhookIds [list of strings, default null]: list of Webhook ids to filter attempts. ex: ["5656565656565656", "4545454545454545"]
         * <p>
         * Return:
         * @return Event.Attempt.Page object:
         * Event.Attempt.Page.attempts: list of Event.Attempt objects with updated attributes
         * Event.Attempt.Page.cursor: cursor to retrieve the next page of Attempt objects
         * @throws Exception error in the request
         */
        public static Attempt.Page page(Map<String, Object> params) throws Exception {
            return page(params, null);
        }

        /**
         * Retrieve paged Attempts
         * <p>
         * Receive a list of up to 100 event.Attempt objects previously created in the Stark Infra API and the cursor to the next page.
         * Use this function instead of query if you want to manually page your requests.
         * <p>
         * Parameters:
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if starkinfra.Settings.user was set before function call
         * <p>
         * Return:
         * @return Event.Attempt.Page object:
         * Event.Attempt.Page.attempts: list of Event.Attempt objects with updated attributes
         * Event.Attempt.Page.cursor: cursor to retrieve the next page of Attempt objects
         * @throws Exception error in the request
         */
        public static Attempt.Page page(User user) throws Exception {
            return page(new HashMap<>(), user);
        }

        /**
         * Retrieve paged Attempts
         * <p>
         * Receive a list of up to 100 event.Attempt objects previously created in the Stark Infra API and the cursor to the next page.
         * Use this function instead of query if you want to manually page your requests.
         * <p>
         * Return:
         * @return Event.Attempt.Page object:
         * Event.Attempt.Page.attempts: list of Event.Attempt objects with updated attributes
         * Event.Attempt.Page.cursor: cursor to retrieve the next page of Attempt objects
         * @throws Exception error in the request
         */
        public static Attempt.Page page() throws Exception {
            return page(new HashMap<>(), null);
        }

        /**
         * Retrieve paged Attempts
         * <p>
         * Receive a list of up to 100 event.Attempt objects previously created in the Stark Infra API and the cursor to the next page.
         * Use this function instead of query if you want to manually page your requests.
         * <p>
         * Parameters:
         * @param params map of parameters for the query
         * cursor [string, default null]: cursor returned on the previous page function call
         * limit [integer, default 100]: maximum number of objects to be retrieved. It must be an integer between 1 and 100. ex: 50
         * after [string, default null]: date filter for objects created only after specified date. ex: "2020-03-10"
         * before [string, default null]: date filter for objects created only before specified date. ex: "2020-03-10"
         * eventIds [list of strings, default null]: list of Event ids to filter attempts. ex: ["5656565656565656", "4545454545454545"]
         * webhookIds [list of strings, default null]: list of Webhook ids to filter attempts. ex: ["5656565656565656", "4545454545454545"]
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if starkinfra.Settings.user was set before function call
         * <p>
         * Return:
         * @return Event.Attempt.Page object:
         * Event.Attempt.Page.attempts: list of Event.Attempt objects with updated attributes
         * Event.Attempt.Page.cursor: cursor to retrieve the next page of Attempt objects
         * @throws Exception error in the request
         */
        public static Attempt.Page page(Map<String, Object> params, User user) throws Exception {
            com.starkcore.utils.Page page = Rest.getPage(data, params, user);
            List<Attempt> attempts = new ArrayList<>();
            for (SubResource attempt: page.entities) {
                attempts.add((Attempt) attempt);
            }
            return new Attempt.Page(attempts, page.cursor);
        }
    }
}
