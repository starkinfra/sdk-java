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
 * StrInstitutionRequest object
 * <p>
 * An STR Institution Request transfers funds from your settlement account directly to another participant's account, for an operational reason.
 * <p>
 * When you initialize a StrInstitutionRequest, the entity will not be automatically
 * created in the Stark Infra API. The 'create' function sends the objects
 * to the Stark Infra API and returns the list of created objects.
 * <p>
 * Parameters (required):
 * amount [Long]: amount in cents. ex: 1234 (= R$ 12.34)
 * externalId [string]: unique id of your choice. A repeated externalId is rejected with repeatedExternalId, which makes the call idempotent. See the create function for how to retry after an unknown outcome. ex: "my-institution-1"
 * bankCode [string]: bank code (up to 3 digits) or ISPB (8 digits) of the receiving institution. Must be registered at the BCB. It is stored as the receiverBankCode, in ISPB. On an entity read from the API, bankCode is the ISPB of your institution and the destination is in receiverBankCode: never rebuild a request from a returned entity's bankCode. ex: "341"
 * reason [string]: reason for the transfer. Options: "settlementCorrection", "governmentPayment", "brokerPayment", "timeGridContingency", "rcoPayment", "serviceFee", "fraud", "receivableFactoring", "chargeback", "tirPayment", "other"
 * <p>
 * Parameters (optional):
 * reconciliationId [string, default null]: reconciliation id of your choice. Up to 25 characters. ex: "adj-0001"
 * description [string, default null]: free text describing the operation. Up to 200 characters. ex: "Settlement adjustment"
 * tags [list of strings, default null]: list of strings to tag the entity and filter it later. ex: ["settlement"]
 * <p>
 * Attributes (return-only):
 * id [string]: unique id of the institution request. ex: "5436617009618944"
 * status [string]: current status of the institution request. Options: "created", "processing", "pending", "canceled", "success", "failed"
 * senderBankCode [string]: ISPB of the sending institution. ex: "20018183"
 * receiverBankCode [string]: ISPB of the receiving institution. ex: "60701190"
 * bacenId [string]: unique operation number (NUOp) of the STR message that carried the operation. ex: "20018183202201010000005"
 * endToEndId [string]: STR control number (NumCtrlSTR) that identifies the operation. ex: "STR20220101000000005"
 * flow [string]: direction of the operation. Options: "in" (received), "out" (sent)
 * created [string]: creation datetime for the StrInstitutionRequest. ex: "2022-01-01T00:00:00.000000+00:00"
 * updated [string]: latest update datetime for the StrInstitutionRequest. ex: "2022-01-01T00:00:02.000000+00:00"
 */
public final class StrInstitutionRequest extends Resource {

    static ClassData data = new ClassData(StrInstitutionRequest.class, "StrInstitutionRequest");

    public Long amount;
    public String externalId;
    public String bankCode;
    public String reason;
    public String reconciliationId;
    public String description;
    public String[] tags;
    public String status;
    public String senderBankCode;
    public String receiverBankCode;
    public String bacenId;
    public String endToEndId;
    public String flow;
    public String created;
    public String updated;

    public static StrInstitutionRequest get(String id) throws Exception {
        return StrInstitutionRequest.get(id, null);
    }

    public static Generator<StrInstitutionRequest> query(User user) throws Exception {
        return StrInstitutionRequest.query(new HashMap<>(), user);
    }

    public static Generator<StrInstitutionRequest> query() throws Exception {
        return StrInstitutionRequest.query(new HashMap<>(), null);
    }

    public static Page page(User user) throws Exception {
        return page(new HashMap<>(), user);
    }

    public static Page page() throws Exception {
        return page(new HashMap<>(), null);
    }

    /**
     * StrInstitutionRequest object
     * <p>
     * Parameters (required):
     * @param amount [Long]: amount in cents. ex: 1234 (= R$ 12.34)
     * @param externalId [string]: unique id of your choice. ex: "my-institution-1"
     * @param bankCode [string]: bank code (up to 3 digits) or ISPB (8 digits) of the receiving institution. Must be registered at the BCB. It is stored as the receiverBankCode, in ISPB. ex: "341"
     * @param reason [string]: reason for the transfer. Options: "settlementCorrection", "governmentPayment", "brokerPayment", "timeGridContingency", "rcoPayment", "serviceFee", "fraud", "receivableFactoring", "chargeback", "tirPayment", "other"
     * <p>
     * Parameters (optional):
     * @param reconciliationId [string, default null]: reconciliation id of your choice. Up to 25 characters. ex: "adj-0001"
     * @param description [string, default null]: free text describing the operation. Up to 200 characters. ex: "Settlement adjustment"
     * @param tags [list of strings, default null]: list of strings to tag the entity and filter it later. ex: ["settlement"]
     * <p>
     * Attributes (return-only):
     * @param id [string]: unique id of the institution request. ex: "5436617009618944"
     * @param status [string]: current status of the institution request. Options: "created", "processing", "pending", "canceled", "success", "failed"
     * @param senderBankCode [string]: ISPB of the sending institution. ex: "20018183"
     * @param receiverBankCode [string]: ISPB of the receiving institution. ex: "60701190"
     * @param bacenId [string]: unique operation number (NUOp) of the STR message that carried the operation. ex: "20018183202201010000005"
     * @param endToEndId [string]: STR control number (NumCtrlSTR) that identifies the operation. ex: "STR20220101000000005"
     * @param flow [string]: direction of the operation. Options: "in" (received), "out" (sent)
     * @param created [string]: creation datetime for the StrInstitutionRequest. ex: "2022-01-01T00:00:00.000000+00:00"
     * @param updated [string]: latest update datetime for the StrInstitutionRequest. ex: "2022-01-01T00:00:02.000000+00:00"
     */
    public StrInstitutionRequest(Long amount, String externalId, String bankCode, String reason,
                                 String reconciliationId, String description, String[] tags,
                                 String status, String senderBankCode, String receiverBankCode,
                                 String bacenId, String endToEndId, String flow, String created,
                                 String updated, String id
    ) {
        super(id);
        this.amount = amount;
        this.externalId = externalId;
        this.bankCode = bankCode;
        this.reason = reason;
        this.reconciliationId = reconciliationId;
        this.description = description;
        this.tags = tags;
        this.status = status;
        this.senderBankCode = senderBankCode;
        this.receiverBankCode = receiverBankCode;
        this.bacenId = bacenId;
        this.endToEndId = endToEndId;
        this.flow = flow;
        this.created = created;
        this.updated = updated;
    }

    /**
     * StrInstitutionRequest object from a Map
     * <p>
     * Reads only the input fields listed above. An unknown key is refused with an Exception. The amount accepts
     * a Long or an Integer; any other type, such as a Double, fails with a ClassCastException instead of being truncated.
     * @param data [Map]: input fields of the StrInstitutionRequest
     * @throws Exception if the Map has an unknown key
     */
    public StrInstitutionRequest(Map<String, Object> data) throws Exception {
        super(null);
        HashMap<String, Object> dataCopy = new HashMap<>(data);

        Object amountRaw = dataCopy.remove("amount");
        this.amount = amountRaw == null ? null : amountRaw instanceof Integer ? Long.valueOf(((Integer) amountRaw).longValue()) : (Long) amountRaw;
        this.externalId = (String) dataCopy.remove("externalId");
        this.bankCode = (String) dataCopy.remove("bankCode");
        this.reason = (String) dataCopy.remove("reason");
        this.reconciliationId = (String) dataCopy.remove("reconciliationId");
        this.description = (String) dataCopy.remove("description");
        this.tags = (String[]) dataCopy.remove("tags");

        if (!dataCopy.isEmpty()) {
            throw new Exception("Unknown parameters used in constructor: [" + String.join(", ", dataCopy.keySet()) + "]");
        }
    }

    /**
     * Retrieve a specific StrInstitutionRequest
     * <p>
     * Receive a single StrInstitutionRequest object previously created in the Stark Infra API by its id
     * <p>
     * Parameters (required):
     * @param id [string]: object unique id. ex: "5436617009618944"
     * <p>
     * Parameters (optional):
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return StrInstitutionRequest object with updated attributes
     * @throws Exception error in the request
     */
    public static StrInstitutionRequest get(String id, User user) throws Exception {
        return Rest.getId(data, id, user);
    }

    public static Generator<StrInstitutionRequest> query(Map<String, Object> params) throws Exception {
        return StrInstitutionRequest.query(params, null);
    }

    /**
     * Retrieve StrInstitutionRequests
     * <p>
     * Receive a generator of StrInstitutionRequest objects previously created in the Stark Infra API.
     * An empty or short iteration does not prove that an entity does not exist, because the Core ends a query
     * silently on a network failure or a timeout. Look entities up with page, following the cursor.
     * <p>
     * Parameters (optional):
     * @param params [Map of string to object, default null]: map of parameters for the query
     * limit [Integer, default null]: maximum number of objects to be retrieved. It must be an Integer, since a Long fails with a ClassCastException when the iteration starts. Unlimited if null. ex: 35
     * after [string, default null]: filter for objects created after this date. ex: "2022-01-01"
     * before [string, default null]: filter for objects created before this date. ex: "2022-01-02"
     * status [list of strings, default null]: filter for status of retrieved objects. Options: "created", "processing", "pending", "canceled", "success", "failed"
     * ids [list of strings, default null]: list of ids to filter retrieved objects. Max = 100. ex: ["5436617009618944", "5718398139318272"]
     * endToEndIds [list of strings, default null]: STR control numbers to filter retrieved objects. Max = 100. ex: ["STR20220101000000001"]
     * externalIds [list of strings, default null]: list of external ids to filter retrieved objects. Max = 100. ex: ["my-institution-1"]
     * tags [list of strings, default null]: tags to filter retrieved objects. ex: ["settlement"]
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return generator of StrInstitutionRequest objects with updated attributes
     * @throws Exception error in the request
     */
    public static Generator<StrInstitutionRequest> query(Map<String, Object> params, User user) throws Exception {
        return Rest.getStream(data, params, user);
    }

    public final static class Page {
        public List<StrInstitutionRequest> requests;
        public String cursor;

        public Page(List<StrInstitutionRequest> requests, String cursor) {
            this.requests = requests;
            this.cursor = cursor;
        }
    }

    public static Page page(Map<String, Object> params) throws Exception {
        return page(params, null);
    }

    /**
     * Retrieve paged StrInstitutionRequests
     * <p>
     * Receive a list of up to 100 StrInstitutionRequest objects previously created in the Stark Infra API and the cursor to the next page.
     * Use this function instead of query if you want to manually page your requests. Unlike query, it throws on a network failure or a timeout.
     * A response without the cursor key makes the Core throw a NullPointerException, which is also an unknown outcome on the lookup path.
     * <p>
     * Parameters (optional):
     * @param params [Map of string to object, default null]: map of parameters for the query
     * cursor [string, default null]: cursor returned on the previous page function call
     * limit [Integer, default 100]: maximum number of objects to be retrieved. Max = 100. ex: 35
     * after [string, default null]: filter for objects created after this date. ex: "2022-01-01"
     * before [string, default null]: filter for objects created before this date. ex: "2022-01-02"
     * status [list of strings, default null]: filter for status of retrieved objects. Options: "created", "processing", "pending", "canceled", "success", "failed"
     * ids [list of strings, default null]: list of ids to filter retrieved objects. Max = 100. ex: ["5436617009618944", "5718398139318272"]
     * endToEndIds [list of strings, default null]: STR control numbers to filter retrieved objects. Max = 100. ex: ["STR20220101000000001"]
     * externalIds [list of strings, default null]: list of external ids to filter retrieved objects. Max = 100. ex: ["my-institution-1"]
     * tags [list of strings, default null]: tags to filter retrieved objects. ex: ["settlement"]
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return StrInstitutionRequest.Page with the list of StrInstitutionRequest objects and the cursor to retrieve the next page
     * @throws Exception error in the request
     */
    public static Page page(Map<String, Object> params, User user) throws Exception {
        com.starkcore.utils.Page page = Rest.getPage(data, params, user);
        List<StrInstitutionRequest> requests = new ArrayList<>();
        for (SubResource request: page.entities) {
            requests.add((StrInstitutionRequest) request);
        }
        return new Page(requests, page.cursor);
    }

    public static List<StrInstitutionRequest> create(List<?> requests) throws Exception {
        return StrInstitutionRequest.create(requests, null);
    }

    /**
     * Create StrInstitutionRequests
     * <p>
     * Send a list of StrInstitutionRequest objects, or Maps with their input fields, for creation at the Stark Infra API.
     * <p>
     * A refusal is an InputErrors with at least one code in errors. After any other failure the requests may have been created:
     * look the batch up with page by externalIds, following the cursor (never query), then resend only the missing ones with their same externalIds, never new ones.
     * A repeatedExternalId means that entity already exists, even on the first call.
     * See "Handling errors" in the README.
     * <p>
     * Parameters (required):
     * @param requests [list of StrInstitutionRequest objects or Maps]: list of StrInstitutionRequest objects to be created in the API
     * <p>
     * Parameters (optional):
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return list of StrInstitutionRequest objects with updated attributes
     * @throws Exception error in the request
     */
    @SuppressWarnings("unchecked")
    public static List<StrInstitutionRequest> create(List<?> requests, User user) throws Exception {
        List<StrInstitutionRequest> requestList = new ArrayList<>();
        for (Object request : requests) {
            if (request instanceof Map) {
                requestList.add(new StrInstitutionRequest((Map<String, Object>) request));
                continue;
            }
            if (request instanceof StrInstitutionRequest) {
                requestList.add((StrInstitutionRequest) request);
                continue;
            }
            throw new Exception("Unknown type \"" + request.getClass() + "\", use StrInstitutionRequest or HashMap");
        }
        return Rest.post(data, requestList, user);
    }

    /**
     * StrInstitutionRequest.Log object
     * <p>
     * Every time a StrInstitutionRequest entity is modified, a corresponding StrInstitutionRequest.Log
     * is generated for the entity. This log is never generated by the user.
     * Each log carries its type, the full snapshot of the institution request at that moment and any errors reported for this event.
     * <p>
     * Attributes (return-only):
     * id [string]: unique id returned when the log is created. ex: "5718398139318272"
     * created [string]: creation datetime for the log. ex: "2022-01-01T00:00:02.000000+00:00"
     * type [string]: type of the StrInstitutionRequest event which triggered the log creation. Options: "created", "sending", "sent", "pending", "canceling", "canceled", "success", "failed"
     * errors [list of ErrorElement]: errors reported for this event, each with code and message. Compare the code, never the message. A log whose errors list has an element that is not an object with a code and a message cannot be decoded, and its get or page throws
     * request [StrInstitutionRequest]: StrInstitutionRequest entity to which the log refers to
     */
    public final static class Log extends Resource {
        static ClassData data = new ClassData(Log.class, "StrInstitutionRequestLog");

        public String created;
        public String type;
        public List<ErrorElement> errors;
        public StrInstitutionRequest request;

        public Log(String created, String type, List<ErrorElement> errors, StrInstitutionRequest request, String id) {
            super(id);
            this.created = created;
            this.type = type;
            this.errors = errors;
            this.request = request;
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
         * Retrieve a specific StrInstitutionRequest.Log
         * <p>
         * Receive a single StrInstitutionRequest.Log object previously created in the Stark Infra API by its id
         * <p>
         * Parameters (required):
         * @param id [string]: object unique id. ex: "5718398139318272"
         * <p>
         * Parameters (optional):
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
         * <p>
         * Return:
         * @return StrInstitutionRequest.Log object with updated attributes
         * @throws Exception error in the request
         */
        public static Log get(String id, User user) throws Exception {
            return Rest.getId(data, id, user);
        }

        public static Generator<Log> query(Map<String, Object> params) throws Exception {
            return Log.query(params, null);
        }

        /**
         * Retrieve StrInstitutionRequest.Logs
         * <p>
         * Receive a generator of StrInstitutionRequest.Log objects previously created in the Stark Infra API.
         * An empty or short iteration does not prove that a log does not exist, because the Core ends a query
         * silently on a network failure or a timeout. Look logs up with page, following the cursor.
         * <p>
         * Parameters (optional):
         * @param params [Map of string to object, default null]: map of parameters for the query
         * limit [Integer, default null]: maximum number of objects to be retrieved. It must be an Integer, since a Long fails with a ClassCastException when the iteration starts. Unlimited if null. ex: 35
         * after [string, default null]: filter for objects created after this date. ex: "2022-01-01"
         * before [string, default null]: filter for objects created before this date. ex: "2022-01-02"
         * types [list of strings, default null]: filter retrieved objects by types. Options: "created", "sending", "sent", "pending", "canceling", "canceled", "success", "failed"
         * requestIds [list of strings, default null]: list of StrInstitutionRequest ids to filter retrieved objects. Max = 100. ex: ["5436617009618944", "5718398139318272"]
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
         * <p>
         * Return:
         * @return generator of StrInstitutionRequest.Log objects with updated attributes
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
         * Retrieve paged StrInstitutionRequest.Logs
         * <p>
         * Receive a list of up to 100 StrInstitutionRequest.Log objects previously created in the Stark Infra API and the cursor to the next page.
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
         * requestIds [list of strings, default null]: list of StrInstitutionRequest ids to filter retrieved objects. Max = 100. ex: ["5436617009618944", "5718398139318272"]
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
         * <p>
         * Return:
         * @return StrInstitutionRequest.Log.Page with the list of StrInstitutionRequest.Log objects and the cursor to retrieve the next page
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
