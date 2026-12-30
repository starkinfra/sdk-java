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
 * StrJudicialRequest object
 * <p>
 * An STR Judicial Request settles a judicial deposit ordered by a court decision.
 * <p>
 * When you initialize a StrJudicialRequest, the entity will not be automatically
 * created in the Stark Infra API. The 'create' function sends the objects
 * to the Stark Infra API and returns the list of created objects.
 * <p>
 * Parameters (required):
 * amount [Long]: amount in cents. ex: 1234 (= R$ 12.34)
 * externalId [string]: unique id of your choice. A repeated externalId is rejected with repeatedExternalId, which makes the call idempotent. See the create function for how to retry after an unknown outcome. ex: "my-judicial-1"
 * reconciliationId [string]: judicial identifier of the court order. Alphanumeric, up to 18 characters. ex: "0001234567890"
 * senderName [string]: full name of the sender. Longer names are truncated to 80 characters, with no error. Accents and characters outside the SPB set are removed. ex: "Jamie Lannister"
 * senderTaxId [string]: CPF or CNPJ of the sender. ex: "012.345.678-90"
 * receiverBankCode [string]: bank code (up to 3 digits) or ISPB (8 digits) of the receiving institution. Must be registered at the BCB. It is stored and returned as the ISPB. ex: "001"
 * <p>
 * Parameters (optional):
 * senderAccountNumber [string, default null]: account number of the sender. The check digit is accepted after a hyphen and returned concatenated: "76543-8" becomes "765438". ex: "76543-8"
 * senderBranchCode [string, default null]: branch code of the sender. A check digit sent after a hyphen is dropped: "1234-5" becomes "1234". ex: "1234"
 * senderAccountType [string, default null]: account type of the sender. Options: "checking", "savings", "payment", "salary", "escrow"
 * description [string, default null]: free text describing the operation. Up to 200 characters. ex: "Court order 0001234"
 * tags [list of strings, default null]: list of strings to tag the entity and filter it later. ex: ["court-order"]
 * <p>
 * Attributes (return-only):
 * id [string]: unique id of the judicial request. ex: "4520103478542336"
 * status [string]: current status of the judicial request. Options: "created", "processing", "pending", "canceled", "success", "failed"
 * senderBankCode [string]: ISPB of the sending institution. ex: "20018183"
 * bacenId [string]: unique operation number (NUOp) of the STR message that carried the operation. ex: "20018183202201010000006"
 * endToEndId [string]: STR control number (NumCtrlSTR) that identifies the operation. ex: "STR20220101000000006"
 * flow [string]: direction of the operation. Always "out" (sent)
 * bankCode [string]: ISPB of your institution. ex: "20018183"
 * created [string]: creation datetime for the StrJudicialRequest. ex: "2022-01-01T00:00:00.000000+00:00"
 * updated [string]: latest update datetime for the StrJudicialRequest. ex: "2022-01-01T00:00:02.000000+00:00"
 */
public final class StrJudicialRequest extends Resource {

    static ClassData data = new ClassData(StrJudicialRequest.class, "StrJudicialRequest");

    public Long amount;
    public String externalId;
    public String reconciliationId;
    public String senderName;
    public String senderTaxId;
    public String receiverBankCode;
    public String senderAccountNumber;
    public String senderBranchCode;
    public String senderAccountType;
    public String description;
    public String[] tags;
    public String status;
    public String senderBankCode;
    public String bacenId;
    public String endToEndId;
    public String flow;
    public String bankCode;
    public String created;
    public String updated;

    public static StrJudicialRequest get(String id) throws Exception {
        return StrJudicialRequest.get(id, null);
    }

    public static Generator<StrJudicialRequest> query(User user) throws Exception {
        return StrJudicialRequest.query(new HashMap<>(), user);
    }

    public static Generator<StrJudicialRequest> query() throws Exception {
        return StrJudicialRequest.query(new HashMap<>(), null);
    }

    public static Page page(User user) throws Exception {
        return page(new HashMap<>(), user);
    }

    public static Page page() throws Exception {
        return page(new HashMap<>(), null);
    }

    /**
     * StrJudicialRequest object
     * <p>
     * Parameters (required):
     * @param amount [Long]: amount in cents. ex: 1234 (= R$ 12.34)
     * @param externalId [string]: unique id of your choice. ex: "my-judicial-1"
     * @param reconciliationId [string]: judicial identifier of the court order. Alphanumeric, up to 18 characters. ex: "0001234567890"
     * @param senderName [string]: full name of the sender. Longer names are truncated to 80 characters, with no error. Accents and characters outside the SPB set are removed. ex: "Jamie Lannister"
     * @param senderTaxId [string]: CPF or CNPJ of the sender. ex: "012.345.678-90"
     * @param receiverBankCode [string]: bank code (up to 3 digits) or ISPB (8 digits) of the receiving institution. Must be registered at the BCB. It is stored and returned as the ISPB. ex: "001"
     * <p>
     * Parameters (optional):
     * @param senderAccountNumber [string, default null]: account number of the sender. The check digit is accepted after a hyphen and returned concatenated: "76543-8" becomes "765438". ex: "76543-8"
     * @param senderBranchCode [string, default null]: branch code of the sender. A check digit sent after a hyphen is dropped: "1234-5" becomes "1234". ex: "1234"
     * @param senderAccountType [string, default null]: account type of the sender. Options: "checking", "savings", "payment", "salary", "escrow"
     * @param description [string, default null]: free text describing the operation. Up to 200 characters. ex: "Court order 0001234"
     * @param tags [list of strings, default null]: list of strings to tag the entity and filter it later. ex: ["court-order"]
     * <p>
     * Attributes (return-only):
     * @param id [string]: unique id of the judicial request. ex: "4520103478542336"
     * @param status [string]: current status of the judicial request. Options: "created", "processing", "pending", "canceled", "success", "failed"
     * @param senderBankCode [string]: ISPB of the sending institution. ex: "20018183"
     * @param bacenId [string]: unique operation number (NUOp) of the STR message that carried the operation. ex: "20018183202201010000006"
     * @param endToEndId [string]: STR control number (NumCtrlSTR) that identifies the operation. ex: "STR20220101000000006"
     * @param flow [string]: direction of the operation. Always "out" (sent)
     * @param bankCode [string]: ISPB of your institution. ex: "20018183"
     * @param created [string]: creation datetime for the StrJudicialRequest. ex: "2022-01-01T00:00:00.000000+00:00"
     * @param updated [string]: latest update datetime for the StrJudicialRequest. ex: "2022-01-01T00:00:02.000000+00:00"
     */
    public StrJudicialRequest(Long amount, String externalId, String reconciliationId,
                              String senderName, String senderTaxId, String receiverBankCode,
                              String senderAccountNumber, String senderBranchCode,
                              String senderAccountType, String description, String[] tags,
                              String status, String senderBankCode, String bacenId, String endToEndId,
                              String flow, String bankCode, String created, String updated, String id
    ) {
        super(id);
        this.amount = amount;
        this.externalId = externalId;
        this.reconciliationId = reconciliationId;
        this.senderName = senderName;
        this.senderTaxId = senderTaxId;
        this.receiverBankCode = receiverBankCode;
        this.senderAccountNumber = senderAccountNumber;
        this.senderBranchCode = senderBranchCode;
        this.senderAccountType = senderAccountType;
        this.description = description;
        this.tags = tags;
        this.status = status;
        this.senderBankCode = senderBankCode;
        this.bacenId = bacenId;
        this.endToEndId = endToEndId;
        this.flow = flow;
        this.bankCode = bankCode;
        this.created = created;
        this.updated = updated;
    }

    /**
     * StrJudicialRequest object from a Map
     * <p>
     * Reads only the input fields listed above. An unknown key is refused with an Exception. The amount accepts
     * a Long or an Integer; any other type, such as a Double, fails with a ClassCastException instead of being truncated.
     * @param data [Map]: input fields of the StrJudicialRequest
     * @throws Exception if the Map has an unknown key
     */
    public StrJudicialRequest(Map<String, Object> data) throws Exception {
        super(null);
        HashMap<String, Object> dataCopy = new HashMap<>(data);

        Object amountRaw = dataCopy.remove("amount");
        this.amount = amountRaw == null ? null : amountRaw instanceof Integer ? Long.valueOf(((Integer) amountRaw).longValue()) : (Long) amountRaw;
        this.externalId = (String) dataCopy.remove("externalId");
        this.reconciliationId = (String) dataCopy.remove("reconciliationId");
        this.senderName = (String) dataCopy.remove("senderName");
        this.senderTaxId = (String) dataCopy.remove("senderTaxId");
        this.receiverBankCode = (String) dataCopy.remove("receiverBankCode");
        this.senderAccountNumber = (String) dataCopy.remove("senderAccountNumber");
        this.senderBranchCode = (String) dataCopy.remove("senderBranchCode");
        this.senderAccountType = (String) dataCopy.remove("senderAccountType");
        this.description = (String) dataCopy.remove("description");
        this.tags = (String[]) dataCopy.remove("tags");

        if (!dataCopy.isEmpty()) {
            throw new Exception("Unknown parameters used in constructor: [" + String.join(", ", dataCopy.keySet()) + "]");
        }
    }

    /**
     * Retrieve a specific StrJudicialRequest
     * <p>
     * Receive a single StrJudicialRequest object previously created in the Stark Infra API by its id
     * <p>
     * Parameters (required):
     * @param id [string]: object unique id. ex: "4520103478542336"
     * <p>
     * Parameters (optional):
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return StrJudicialRequest object with updated attributes
     * @throws Exception error in the request
     */
    public static StrJudicialRequest get(String id, User user) throws Exception {
        return Rest.getId(data, id, user);
    }

    public static Generator<StrJudicialRequest> query(Map<String, Object> params) throws Exception {
        return StrJudicialRequest.query(params, null);
    }

    /**
     * Retrieve StrJudicialRequests
     * <p>
     * Receive a generator of StrJudicialRequest objects previously created in the Stark Infra API.
     * An empty or short iteration does not prove that an entity does not exist, because the Core ends a query
     * silently on a network failure or a timeout. Look entities up with page, following the cursor.
     * <p>
     * Parameters (optional):
     * @param params [Map of string to object, default null]: map of parameters for the query
     * limit [Integer, default null]: maximum number of objects to be retrieved. It must be an Integer, since a Long fails with a ClassCastException when the iteration starts. Unlimited if null. ex: 35
     * after [string, default null]: filter for objects created after this date. ex: "2022-01-01"
     * before [string, default null]: filter for objects created before this date. ex: "2022-01-02"
     * status [list of strings, default null]: filter for status of retrieved objects. Options: "created", "processing", "pending", "canceled", "success", "failed"
     * ids [list of strings, default null]: list of ids to filter retrieved objects. Max = 100. ex: ["4520103478542336", "5718398139318272"]
     * endToEndIds [list of strings, default null]: STR control numbers to filter retrieved objects. Max = 100. ex: ["STR20220101000000001"]
     * externalIds [list of strings, default null]: list of external ids to filter retrieved objects. Max = 100. ex: ["my-judicial-1"]
     * tags [list of strings, default null]: tags to filter retrieved objects. ex: ["court-order"]
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return generator of StrJudicialRequest objects with updated attributes
     * @throws Exception error in the request
     */
    public static Generator<StrJudicialRequest> query(Map<String, Object> params, User user) throws Exception {
        return Rest.getStream(data, params, user);
    }

    public final static class Page {
        public List<StrJudicialRequest> requests;
        public String cursor;

        public Page(List<StrJudicialRequest> requests, String cursor) {
            this.requests = requests;
            this.cursor = cursor;
        }
    }

    public static Page page(Map<String, Object> params) throws Exception {
        return page(params, null);
    }

    /**
     * Retrieve paged StrJudicialRequests
     * <p>
     * Receive a list of up to 100 StrJudicialRequest objects previously created in the Stark Infra API and the cursor to the next page.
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
     * ids [list of strings, default null]: list of ids to filter retrieved objects. Max = 100. ex: ["4520103478542336", "5718398139318272"]
     * endToEndIds [list of strings, default null]: STR control numbers to filter retrieved objects. Max = 100. ex: ["STR20220101000000001"]
     * externalIds [list of strings, default null]: list of external ids to filter retrieved objects. Max = 100. ex: ["my-judicial-1"]
     * tags [list of strings, default null]: tags to filter retrieved objects. ex: ["court-order"]
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return StrJudicialRequest.Page with the list of StrJudicialRequest objects and the cursor to retrieve the next page
     * @throws Exception error in the request
     */
    public static Page page(Map<String, Object> params, User user) throws Exception {
        com.starkcore.utils.Page page = Rest.getPage(data, params, user);
        List<StrJudicialRequest> requests = new ArrayList<>();
        for (SubResource request: page.entities) {
            requests.add((StrJudicialRequest) request);
        }
        return new Page(requests, page.cursor);
    }

    public static List<StrJudicialRequest> create(List<?> requests) throws Exception {
        return StrJudicialRequest.create(requests, null);
    }

    /**
     * Create StrJudicialRequests
     * <p>
     * Send a list of StrJudicialRequest objects, or Maps with their input fields, for creation at the Stark Infra API.
     * <p>
     * A refusal is an InputErrors with at least one code in errors. After any other failure the requests may have been created:
     * look the batch up with page by externalIds, following the cursor (never query), then resend only the missing ones with their same externalIds, never new ones.
     * A repeatedExternalId means that entity already exists, even on the first call.
     * See "Handling errors" in the README.
     * <p>
     * Parameters (required):
     * @param requests [list of StrJudicialRequest objects or Maps]: list of StrJudicialRequest objects to be created in the API
     * <p>
     * Parameters (optional):
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return list of StrJudicialRequest objects with updated attributes
     * @throws Exception error in the request
     */
    @SuppressWarnings("unchecked")
    public static List<StrJudicialRequest> create(List<?> requests, User user) throws Exception {
        List<StrJudicialRequest> requestList = new ArrayList<>();
        for (Object request : requests) {
            if (request instanceof Map) {
                requestList.add(new StrJudicialRequest((Map<String, Object>) request));
                continue;
            }
            if (request instanceof StrJudicialRequest) {
                requestList.add((StrJudicialRequest) request);
                continue;
            }
            throw new Exception("Unknown type \"" + request.getClass() + "\", use StrJudicialRequest or HashMap");
        }
        return Rest.post(data, requestList, user);
    }

    /**
     * StrJudicialRequest.Log object
     * <p>
     * Every time a StrJudicialRequest entity is modified, a corresponding StrJudicialRequest.Log
     * is generated for the entity. This log is never generated by the user.
     * Each log carries its type, the full snapshot of the judicial request at that moment and any errors reported for this event.
     * <p>
     * Attributes (return-only):
     * id [string]: unique id returned when the log is created. ex: "5718398139318272"
     * created [string]: creation datetime for the log. ex: "2022-01-01T00:00:02.000000+00:00"
     * type [string]: type of the StrJudicialRequest event which triggered the log creation. Options: "created", "sending", "sent", "pending", "canceling", "canceled", "success", "failed"
     * errors [list of ErrorElement]: errors reported for this event, each with code and message. Compare the code, never the message. A log whose errors list has an element that is not an object with a code and a message cannot be decoded, and its get or page throws
     * request [StrJudicialRequest]: StrJudicialRequest entity to which the log refers to
     */
    public final static class Log extends Resource {
        static ClassData data = new ClassData(Log.class, "StrJudicialRequestLog");

        public String created;
        public String type;
        public List<ErrorElement> errors;
        public StrJudicialRequest request;

        public Log(String created, String type, List<ErrorElement> errors, StrJudicialRequest request, String id) {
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
         * Retrieve a specific StrJudicialRequest.Log
         * <p>
         * Receive a single StrJudicialRequest.Log object previously created in the Stark Infra API by its id
         * <p>
         * Parameters (required):
         * @param id [string]: object unique id. ex: "5718398139318272"
         * <p>
         * Parameters (optional):
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
         * <p>
         * Return:
         * @return StrJudicialRequest.Log object with updated attributes
         * @throws Exception error in the request
         */
        public static Log get(String id, User user) throws Exception {
            return Rest.getId(data, id, user);
        }

        public static Generator<Log> query(Map<String, Object> params) throws Exception {
            return Log.query(params, null);
        }

        /**
         * Retrieve StrJudicialRequest.Logs
         * <p>
         * Receive a generator of StrJudicialRequest.Log objects previously created in the Stark Infra API.
         * An empty or short iteration does not prove that a log does not exist, because the Core ends a query
         * silently on a network failure or a timeout. Look logs up with page, following the cursor.
         * <p>
         * Parameters (optional):
         * @param params [Map of string to object, default null]: map of parameters for the query
         * limit [Integer, default null]: maximum number of objects to be retrieved. It must be an Integer, since a Long fails with a ClassCastException when the iteration starts. Unlimited if null. ex: 35
         * after [string, default null]: filter for objects created after this date. ex: "2022-01-01"
         * before [string, default null]: filter for objects created before this date. ex: "2022-01-02"
         * types [list of strings, default null]: filter retrieved objects by types. Options: "created", "sending", "sent", "pending", "canceling", "canceled", "success", "failed"
         * requestIds [list of strings, default null]: list of StrJudicialRequest ids to filter retrieved objects. Max = 100. ex: ["4520103478542336", "5718398139318272"]
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
         * <p>
         * Return:
         * @return generator of StrJudicialRequest.Log objects with updated attributes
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
         * Retrieve paged StrJudicialRequest.Logs
         * <p>
         * Receive a list of up to 100 StrJudicialRequest.Log objects previously created in the Stark Infra API and the cursor to the next page.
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
         * requestIds [list of strings, default null]: list of StrJudicialRequest ids to filter retrieved objects. Max = 100. ex: ["4520103478542336", "5718398139318272"]
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
         * <p>
         * Return:
         * @return StrJudicialRequest.Log.Page with the list of StrJudicialRequest.Log objects and the cursor to retrieve the next page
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
