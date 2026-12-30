package com.starkinfra;

import com.starkinfra.utils.Rest;
import com.starkinfra.utils.Resource;
import com.starkinfra.utils.Generator;
import com.starkcore.utils.SubResource;
import com.starkinfra.error.ErrorElement;

import java.util.Map;
import java.util.List;
import java.util.HashMap;
import java.util.ArrayList;


/**
 * StrBacenPayment object
 * <p>
 * An STR Bacen Payment pays a charge the BCB issued to your institution, identified by the endToEndId of the corresponding StrBacenPaymentRequest.
 * Pay a charge issued by the BCB and queue the operation for delivery to STR.
 * The externalId must be unique per participant.
 * <p>
 * When you initialize a StrBacenPayment, the entity will not be automatically
 * created in the Stark Infra API. The 'create' function sends the objects
 * to the Stark Infra API and returns the list of created objects.
 * <p>
 * Parameters (required):
 * amount [Long]: amount in cents. ex: 1234 (= R$ 12.34)
 * originalEndToEndId [string]: end-to-end id of the Bacen payment request being paid. ex: "SLB20220101000000007"
 * externalId [string]: unique id of your choice. A repeated externalId is rejected with repeatedExternalId, which makes the call idempotent. See the create function for how to retry after an unknown outcome. ex: "my-bacen-payment-1"
 * <p>
 * Parameters (optional):
 * description [string, default null]: free text describing the operation. Up to 200 characters. ex: "STR fee"
 * tags [list of strings, default null]: list of strings to tag the entity and filter it later. ex: ["fees"]
 * <p>
 * Attributes (return-only):
 * id [string]: unique id of the Bacen payment. ex: "6755684520968192"
 * bacenId [string]: unique operation number (NUOp) of the STR message that carried the operation. ex: "20018183202201010000008"
 * endToEndId [string]: STR control number (NumCtrlSTR) that identifies the operation. ex: "STR20220101000000008"
 * status [string]: current status of the Bacen payment. Options: "created", "processing", "pending", "canceled", "success", "failed"
 * created [string]: creation datetime for the StrBacenPayment. ex: "2022-01-01T00:00:00.000000+00:00"
 * updated [string]: latest update datetime for the StrBacenPayment. ex: "2022-01-01T00:00:02.000000+00:00"
 */
public final class StrBacenPayment extends Resource {

    static ClassData data = new ClassData(StrBacenPayment.class, "StrBacenPayment");

    public Long amount;
    public String originalEndToEndId;
    public String externalId;
    public String description;
    public String[] tags;
    public String bacenId;
    public String endToEndId;
    public String status;
    public String created;
    public String updated;

    public static StrBacenPayment get(String id) throws Exception {
        return StrBacenPayment.get(id, null);
    }

    public static Generator<StrBacenPayment> query(User user) throws Exception {
        return StrBacenPayment.query(new HashMap<>(), user);
    }

    public static Generator<StrBacenPayment> query() throws Exception {
        return StrBacenPayment.query(new HashMap<>(), null);
    }

    public static Page page(User user) throws Exception {
        return page(new HashMap<>(), user);
    }

    public static Page page() throws Exception {
        return page(new HashMap<>(), null);
    }

    /**
     * StrBacenPayment object
     * <p>
     * Parameters (required):
     * @param amount [Long]: amount in cents. ex: 1234 (= R$ 12.34)
     * @param originalEndToEndId [string]: end-to-end id of the Bacen payment request being paid. ex: "SLB20220101000000007"
     * @param externalId [string]: unique id of your choice. ex: "my-bacen-payment-1"
     * <p>
     * Parameters (optional):
     * @param description [string, default null]: free text describing the operation. Up to 200 characters. ex: "STR fee"
     * @param tags [list of strings, default null]: list of strings to tag the entity and filter it later. ex: ["fees"]
     * <p>
     * Attributes (return-only):
     * @param id [string]: unique id of the Bacen payment. ex: "6755684520968192"
     * @param bacenId [string]: unique operation number (NUOp) of the STR message that carried the operation. ex: "20018183202201010000008"
     * @param endToEndId [string]: STR control number (NumCtrlSTR) that identifies the operation. ex: "STR20220101000000008"
     * @param status [string]: current status of the Bacen payment. Options: "created", "processing", "pending", "canceled", "success", "failed"
     * @param created [string]: creation datetime for the StrBacenPayment. ex: "2022-01-01T00:00:00.000000+00:00"
     * @param updated [string]: latest update datetime for the StrBacenPayment. ex: "2022-01-01T00:00:02.000000+00:00"
     */
    public StrBacenPayment(Long amount, String originalEndToEndId, String externalId, String description,
                           String[] tags, String bacenId, String endToEndId, String status,
                           String created, String updated, String id
    ) {
        super(id);
        this.amount = amount;
        this.originalEndToEndId = originalEndToEndId;
        this.externalId = externalId;
        this.description = description;
        this.tags = tags;
        this.bacenId = bacenId;
        this.endToEndId = endToEndId;
        this.status = status;
        this.created = created;
        this.updated = updated;
    }

    /**
     * StrBacenPayment object from a Map
     * <p>
     * Reads only the input fields listed above. An unknown key is refused with an Exception. The amount accepts
     * a Long or an Integer; any other type, such as a Double, fails with a ClassCastException instead of being truncated.
     * @param data [Map]: input fields of the StrBacenPayment
     * @throws Exception if the Map has an unknown key
     */
    public StrBacenPayment(Map<String, Object> data) throws Exception {
        super(null);
        HashMap<String, Object> dataCopy = new HashMap<>(data);

        Object amountRaw = dataCopy.remove("amount");
        this.amount = amountRaw == null ? null : amountRaw instanceof Integer ? Long.valueOf(((Integer) amountRaw).longValue()) : (Long) amountRaw;
        this.originalEndToEndId = (String) dataCopy.remove("originalEndToEndId");
        this.externalId = (String) dataCopy.remove("externalId");
        this.description = (String) dataCopy.remove("description");
        this.tags = (String[]) dataCopy.remove("tags");

        if (!dataCopy.isEmpty()) {
            throw new Exception("Unknown parameters used in constructor: [" + String.join(", ", dataCopy.keySet()) + "]");
        }
    }

    /**
     * Retrieve a specific StrBacenPayment
     * <p>
     * Receive a single StrBacenPayment object previously created in the Stark Infra API by its id
     * <p>
     * Parameters (required):
     * @param id [string]: object unique id. ex: "6755684520968192"
     * <p>
     * Parameters (optional):
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return StrBacenPayment object with updated attributes
     * @throws Exception error in the request
     */
    public static StrBacenPayment get(String id, User user) throws Exception {
        return Rest.getId(data, id, user);
    }

    public static Generator<StrBacenPayment> query(Map<String, Object> params) throws Exception {
        return StrBacenPayment.query(params, null);
    }

    /**
     * Retrieve StrBacenPayments
     * <p>
     * Receive a generator of StrBacenPayment objects previously created in the Stark Infra API.
     * An empty or short iteration does not prove that an entity does not exist, because the Core ends a query
     * silently on a network failure or a timeout. Look entities up with page, following the cursor.
     * <p>
     * Parameters (optional):
     * @param params [Map of string to object, default null]: map of parameters for the query
     * limit [Integer, default null]: maximum number of objects to be retrieved. It must be an Integer, since a Long fails with a ClassCastException when the iteration starts. Unlimited if null. ex: 35
     * after [string, default null]: filter for objects created after this date. ex: "2022-01-01"
     * before [string, default null]: filter for objects created before this date. ex: "2022-01-02"
     * status [list of strings, default null]: filter for status of retrieved objects. Options: "created", "processing", "pending", "canceled", "success", "failed"
     * ids [list of strings, default null]: list of ids to filter retrieved objects. Max = 100. ex: ["6755684520968192", "5718398139318272"]
     * endToEndIds [list of strings, default null]: STR control numbers to filter retrieved objects. Max = 100. ex: ["STR20220101000000008"]
     * externalIds [list of strings, default null]: list of external ids to filter retrieved objects. Max = 100. ex: ["my-bacen-payment-1"]
     * tags [list of strings, default null]: tags to filter retrieved objects. ex: ["fees"]
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return generator of StrBacenPayment objects with updated attributes
     * @throws Exception error in the request
     */
    public static Generator<StrBacenPayment> query(Map<String, Object> params, User user) throws Exception {
        return Rest.getStream(data, params, user);
    }

    public final static class Page {
        public List<StrBacenPayment> payments;
        public String cursor;

        public Page(List<StrBacenPayment> payments, String cursor) {
            this.payments = payments;
            this.cursor = cursor;
        }
    }

    public static Page page(Map<String, Object> params) throws Exception {
        return page(params, null);
    }

    /**
     * Retrieve paged StrBacenPayments
     * <p>
     * Receive a list of up to 100 StrBacenPayment objects previously created in the Stark Infra API and the cursor to the next page.
     * Use this function instead of query if you want to manually page your payments. Unlike query, it throws on a network failure or a timeout.
     * A response without the cursor key makes the Core throw a NullPointerException, which is also an unknown outcome on the lookup path.
     * <p>
     * Parameters (optional):
     * @param params [Map of string to object, default null]: map of parameters for the query
     * cursor [string, default null]: cursor returned on the previous page function call
     * limit [Integer, default 100]: maximum number of objects to be retrieved. Max = 100. ex: 35
     * after [string, default null]: filter for objects created after this date. ex: "2022-01-01"
     * before [string, default null]: filter for objects created before this date. ex: "2022-01-02"
     * status [list of strings, default null]: filter for status of retrieved objects. Options: "created", "processing", "pending", "canceled", "success", "failed"
     * ids [list of strings, default null]: list of ids to filter retrieved objects. Max = 100. ex: ["6755684520968192", "5718398139318272"]
     * endToEndIds [list of strings, default null]: STR control numbers to filter retrieved objects. Max = 100. ex: ["STR20220101000000008"]
     * externalIds [list of strings, default null]: list of external ids to filter retrieved objects. Max = 100. ex: ["my-bacen-payment-1"]
     * tags [list of strings, default null]: tags to filter retrieved objects. ex: ["fees"]
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return StrBacenPayment.Page with the list of StrBacenPayment objects and the cursor to retrieve the next page
     * @throws Exception error in the request
     */
    public static Page page(Map<String, Object> params, User user) throws Exception {
        com.starkcore.utils.Page page = Rest.getPage(data, params, user);
        List<StrBacenPayment> payments = new ArrayList<>();
        for (SubResource payment: page.entities) {
            payments.add((StrBacenPayment) payment);
        }
        return new Page(payments, page.cursor);
    }

    public static List<StrBacenPayment> create(List<?> payments) throws Exception {
        return StrBacenPayment.create(payments, null);
    }

    /**
     * Create StrBacenPayments
     * <p>
     * Pay a charge issued by the BCB and queue the operation for delivery to STR.
     * The externalId must be unique per participant.
     * Send a list of StrBacenPayment objects, or Maps with their input fields, for creation at the Stark Infra API.
     * <p>
     * A refusal is an InputErrors with at least one code in errors. After any other failure the payments may have been created:
     * look the batch up with page by externalIds, following the cursor (never query), then resend only the missing ones with their same externalIds, never new ones.
     * A repeatedExternalId means that entity already exists, even on the first call.
     * See "Handling errors" in the README.
     * <p>
     * Parameters (required):
     * @param payments [list of StrBacenPayment objects or Maps]: list of StrBacenPayment objects to be created in the API
     * <p>
     * Parameters (optional):
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return list of StrBacenPayment objects with updated attributes
     * @throws Exception error in the request
     */
    @SuppressWarnings("unchecked")
    public static List<StrBacenPayment> create(List<?> payments, User user) throws Exception {
        List<StrBacenPayment> paymentList = new ArrayList<>();
        for (Object payment : payments) {
            if (payment instanceof Map) {
                paymentList.add(new StrBacenPayment((Map<String, Object>) payment));
                continue;
            }
            if (payment instanceof StrBacenPayment) {
                paymentList.add((StrBacenPayment) payment);
                continue;
            }
            throw new Exception("Unknown type \"" + payment.getClass() + "\", use StrBacenPayment or HashMap");
        }
        return Rest.post(data, paymentList, user);
    }

    /**
     * StrBacenPayment.Log object
     * <p>
     * Every time a StrBacenPayment entity is modified, a corresponding StrBacenPayment.Log
     * is generated for the entity. This log is never generated by the user.
     * Each log carries its type, the full snapshot of the Bacen payment at that moment and any errors reported for this event.
     * <p>
     * Attributes (return-only):
     * id [string]: unique id returned when the log is created. ex: "5718398139318272"
     * created [string]: creation datetime for the log. ex: "2022-01-01T00:00:02.000000+00:00"
     * type [string]: type of the StrBacenPayment event which triggered the log creation. Options: "created", "sending", "sent", "pending", "canceling", "canceled", "success", "failed"
     * errors [list of ErrorElement]: errors reported for this event, each with code and message. Compare the code, never the message. A log whose errors list has an element that is not an object with a code and a message cannot be decoded, and its get or page throws
     * payment [StrBacenPayment]: StrBacenPayment entity to which the log refers to
     */
    public final static class Log extends Resource {
        static ClassData data = new ClassData(Log.class, "StrBacenPaymentLog");

        public String created;
        public String type;
        public List<ErrorElement> errors;
        public StrBacenPayment payment;

        public Log(String created, String type, List<ErrorElement> errors, StrBacenPayment payment, String id) {
            super(id);
            this.created = created;
            this.type = type;
            this.errors = errors;
            this.payment = payment;
        }

        public static Log get(String id) throws Exception {
            return Log.get(id, null);
        }

        public static Generator<Log> query(User user) throws Exception {
            return Log.query(new HashMap<>(), user);
        }

        public static Generator<Log> query() throws Exception {
            return Log.query(new HashMap<>(), null);
        }

        public static Log.Page page(User user) throws Exception {
            return Log.page(new HashMap<>(), user);
        }

        public static Log.Page page() throws Exception {
            return Log.page(new HashMap<>(), null);
        }

        /**
         * Retrieve a specific StrBacenPayment.Log
         * <p>
         * Receive a single StrBacenPayment.Log object previously created in the Stark Infra API by its id
         * <p>
         * Parameters (required):
         * @param id [string]: object unique id. ex: "5718398139318272"
         * <p>
         * Parameters (optional):
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
         * <p>
         * Return:
         * @return StrBacenPayment.Log object with updated attributes
         * @throws Exception error in the request
         */
        public static Log get(String id, User user) throws Exception {
            return Rest.getId(data, id, user);
        }

        public static Generator<Log> query(Map<String, Object> params) throws Exception {
            return Log.query(params, null);
        }

        /**
         * Retrieve StrBacenPayment.Logs
         * <p>
         * Receive a generator of StrBacenPayment.Log objects previously created in the Stark Infra API.
         * An empty or short iteration does not prove that a log does not exist, because the Core ends a query
         * silently on a network failure or a timeout. Look logs up with page, following the cursor.
         * <p>
         * Parameters (optional):
         * @param params [Map of string to object, default null]: map of parameters for the query
         * limit [Integer, default null]: maximum number of objects to be retrieved. It must be an Integer, since a Long fails with a ClassCastException when the iteration starts. Unlimited if null. ex: 35
         * after [string, default null]: filter for objects created after this date. ex: "2022-01-01"
         * before [string, default null]: filter for objects created before this date. ex: "2022-01-02"
         * types [list of strings, default null]: filter retrieved objects by types. Options: "created", "sending", "sent", "pending", "canceling", "canceled", "success", "failed"
         * paymentIds [list of strings, default null]: list of StrBacenPayment ids to filter retrieved objects. Max = 100. ex: ["6755684520968192", "5718398139318272"]
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
         * <p>
         * Return:
         * @return generator of StrBacenPayment.Log objects with updated attributes
         * @throws Exception error in the request
         */
        public static Generator<Log> query(Map<String, Object> params, User user) throws Exception {
            return Rest.getStream(data, params, user);
        }

        public final static class Page {
            public List<Log> logs;
            public String cursor;

            public Page(List<Log> logs, String cursor) {
                this.logs = logs;
                this.cursor = cursor;
            }
        }

        public static Log.Page page(Map<String, Object> params) throws Exception {
            return Log.page(params, null);
        }

        /**
         * Retrieve paged StrBacenPayment.Logs
         * <p>
         * Receive a list of up to 100 StrBacenPayment.Log objects previously created in the Stark Infra API and the cursor to the next page.
         * Use this function instead of query if you want to manually page your logs. Unlike query, it throws on a network failure or a timeout.
         * A response without the cursor key makes the Core throw a NullPointerException, which is also an unknown outcome on the lookup path.
         * <p>
         * Parameters (optional):
         * @param params [Map of string to object, default null]: map of parameters for the query
         * cursor [string, default null]: cursor returned on the previous page function call
         * limit [Integer, default 100]: maximum number of objects to be retrieved. Max = 100. ex: 35
         * after [string, default null]: filter for objects created after this date. ex: "2022-01-01"
         * before [string, default null]: filter for objects created before this date. ex: "2022-01-02"
         * types [list of strings, default null]: filter retrieved objects by types. Options: "created", "sending", "sent", "pending", "canceling", "canceled", "success", "failed"
         * paymentIds [list of strings, default null]: list of StrBacenPayment ids to filter retrieved objects. Max = 100. ex: ["6755684520968192", "5718398139318272"]
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
         * <p>
         * Return:
         * @return StrBacenPayment.Log.Page with the list of StrBacenPayment.Log objects and the cursor to retrieve the next page
         * @throws Exception error in the request
         */
        public static Log.Page page(Map<String, Object> params, User user) throws Exception {
            com.starkcore.utils.Page page = Rest.getPage(data, params, user);
            List<Log> logs = new ArrayList<>();
            for (SubResource log: page.entities) {
                logs.add((Log) log);
            }
            return new Log.Page(logs, page.cursor);
        }
    }
}
