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
 * StrExternalRequest object
 * <p>
 * An STR External Request moves funds between your settlement account at the BCB and a client account held at another institution.
 * <p>
 * When you initialize a StrExternalRequest, the entity will not be automatically
 * created in the Stark Infra API. The 'create' function sends the objects
 * to the Stark Infra API and returns the list of created objects.
 * <p>
 * Parameters (required):
 * amount [Long]: amount in cents. ex: 1234 (= R$ 12.34)
 * externalId [string]: unique id of your choice. A repeated externalId is rejected with repeatedExternalId, which makes the call idempotent. See the create function for how to retry after an unknown outcome. ex: "my-external-1"
 * bankCode [string]: bank code (up to 3 digits) or ISPB (8 digits) of the institution that holds the client account. Must be registered at the BCB. It is stored as the receiverBankCode, in ISPB. On an entity read from the API, bankCode is the ISPB of your institution and the destination is in receiverBankCode: never rebuild a request from a returned entity's bankCode. ex: "341"
 * accountNumber [string]: account number of the client account. The check digit is accepted after a hyphen and returned concatenated: "12345-6" becomes "123456". ex: "12345-6"
 * branchCode [string]: branch code of the client account. A check digit sent after a hyphen is dropped: "0001-5" becomes "0001". ex: "0001"
 * accountType [string]: account type of the client account. Options: "checking", "savings", "payment", "salary", "escrow"
 * name [string]: full name of the client account holder. Longer names are truncated to 80 characters, with no error. Accents and characters outside the SPB set are removed. ex: "Stark Bank S.A."
 * taxId [string]: CPF or CNPJ of the client account holder. ex: "20.018.183/0001-80"
 * <p>
 * Parameters (optional):
 * description [string, default null]: free text describing the operation. Up to 200 characters. ex: "Treasury withdrawal"
 * tags [list of strings, default null]: list of strings to tag the entity and filter it later. ex: ["treasury"]
 * <p>
 * Attributes (return-only):
 * id [string]: unique id of the external request. ex: "6613931466260480"
 * status [string]: current status of the external request. Options: "created", "processing", "pending", "canceled", "success", "failed"
 * senderBankCode [string]: ISPB of the sending institution. ex: "20018183"
 * receiverBankCode [string]: ISPB of the receiving institution. ex: "60701190"
 * bacenId [string]: unique operation number (NUOp) of the STR message that carried the operation. ex: "20018183202201010000004"
 * endToEndId [string]: STR control number (NumCtrlSTR) that identifies the operation. ex: "STR20220101000000004"
 * flow [string]: direction of the operation. Options: "in" (received), "out" (sent)
 * created [string]: creation datetime for the StrExternalRequest. ex: "2022-01-01T00:00:00.000000+00:00"
 * updated [string]: latest update datetime for the StrExternalRequest. ex: "2022-01-01T00:00:02.000000+00:00"
 */
public final class StrExternalRequest extends Resource {

    static ClassData data = new ClassData(StrExternalRequest.class, "StrExternalRequest");

    public Long amount;
    public String externalId;
    public String bankCode;
    public String accountNumber;
    public String branchCode;
    public String accountType;
    public String name;
    public String taxId;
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

    public static StrExternalRequest get(String id) throws Exception {
        return StrExternalRequest.get(id, null);
    }

    public static Generator<StrExternalRequest> query(User user) throws Exception {
        return StrExternalRequest.query(new HashMap<>(), user);
    }

    public static Generator<StrExternalRequest> query() throws Exception {
        return StrExternalRequest.query(new HashMap<>(), null);
    }

    public static Page page(User user) throws Exception {
        return page(new HashMap<>(), user);
    }

    public static Page page() throws Exception {
        return page(new HashMap<>(), null);
    }

    /**
     * StrExternalRequest object
     * <p>
     * Parameters (required):
     * @param amount [Long]: amount in cents. ex: 1234 (= R$ 12.34)
     * @param externalId [string]: unique id of your choice. ex: "my-external-1"
     * @param bankCode [string]: bank code (up to 3 digits) or ISPB (8 digits) of the institution that holds the client account. Must be registered at the BCB. It is stored as the receiverBankCode, in ISPB. ex: "341"
     * @param accountNumber [string]: account number of the client account. The check digit is accepted after a hyphen and returned concatenated: "12345-6" becomes "123456". ex: "12345-6"
     * @param branchCode [string]: branch code of the client account. A check digit sent after a hyphen is dropped: "0001-5" becomes "0001". ex: "0001"
     * @param accountType [string]: account type of the client account. Options: "checking", "savings", "payment", "salary", "escrow"
     * @param name [string]: full name of the client account holder. Longer names are truncated to 80 characters, with no error. Accents and characters outside the SPB set are removed. ex: "Stark Bank S.A."
     * @param taxId [string]: CPF or CNPJ of the client account holder. ex: "20.018.183/0001-80"
     * <p>
     * Parameters (optional):
     * @param description [string, default null]: free text describing the operation. Up to 200 characters. ex: "Treasury withdrawal"
     * @param tags [list of strings, default null]: list of strings to tag the entity and filter it later. ex: ["treasury"]
     * <p>
     * Attributes (return-only):
     * @param id [string]: unique id of the external request. ex: "6613931466260480"
     * @param status [string]: current status of the external request. Options: "created", "processing", "pending", "canceled", "success", "failed"
     * @param senderBankCode [string]: ISPB of the sending institution. ex: "20018183"
     * @param receiverBankCode [string]: ISPB of the receiving institution. ex: "60701190"
     * @param bacenId [string]: unique operation number (NUOp) of the STR message that carried the operation. ex: "20018183202201010000004"
     * @param endToEndId [string]: STR control number (NumCtrlSTR) that identifies the operation. ex: "STR20220101000000004"
     * @param flow [string]: direction of the operation. Options: "in" (received), "out" (sent)
     * @param created [string]: creation datetime for the StrExternalRequest. ex: "2022-01-01T00:00:00.000000+00:00"
     * @param updated [string]: latest update datetime for the StrExternalRequest. ex: "2022-01-01T00:00:02.000000+00:00"
     */
    public StrExternalRequest(Long amount, String externalId, String bankCode, String accountNumber,
                              String branchCode, String accountType, String name, String taxId,
                              String description, String[] tags, String status, String senderBankCode,
                              String receiverBankCode, String bacenId, String endToEndId, String flow,
                              String created, String updated, String id
    ) {
        super(id);
        this.amount = amount;
        this.externalId = externalId;
        this.bankCode = bankCode;
        this.accountNumber = accountNumber;
        this.branchCode = branchCode;
        this.accountType = accountType;
        this.name = name;
        this.taxId = taxId;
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
     * StrExternalRequest object from a Map
     * <p>
     * Reads only the input fields listed above. An unknown key is refused with an Exception. The amount accepts
     * a Long or an Integer; any other type, such as a Double, fails with a ClassCastException instead of being truncated.
     * @param data [Map]: input fields of the StrExternalRequest
     * @throws Exception if the Map has an unknown key
     */
    public StrExternalRequest(Map<String, Object> data) throws Exception {
        super(null);
        HashMap<String, Object> dataCopy = new HashMap<>(data);

        Object amountRaw = dataCopy.remove("amount");
        this.amount = amountRaw == null ? null : amountRaw instanceof Integer ? Long.valueOf(((Integer) amountRaw).longValue()) : (Long) amountRaw;
        this.externalId = (String) dataCopy.remove("externalId");
        this.bankCode = (String) dataCopy.remove("bankCode");
        this.accountNumber = (String) dataCopy.remove("accountNumber");
        this.branchCode = (String) dataCopy.remove("branchCode");
        this.accountType = (String) dataCopy.remove("accountType");
        this.name = (String) dataCopy.remove("name");
        this.taxId = (String) dataCopy.remove("taxId");
        this.description = (String) dataCopy.remove("description");
        this.tags = (String[]) dataCopy.remove("tags");

        if (!dataCopy.isEmpty()) {
            throw new Exception("Unknown parameters used in constructor: [" + String.join(", ", dataCopy.keySet()) + "]");
        }
    }

    /**
     * Retrieve a specific StrExternalRequest
     * <p>
     * Receive a single StrExternalRequest object previously created in the Stark Infra API by its id
     * <p>
     * Parameters (required):
     * @param id [string]: object unique id. ex: "6613931466260480"
     * <p>
     * Parameters (optional):
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return StrExternalRequest object with updated attributes
     * @throws Exception error in the request
     */
    public static StrExternalRequest get(String id, User user) throws Exception {
        return Rest.getId(data, id, user);
    }

    public static Generator<StrExternalRequest> query(Map<String, Object> params) throws Exception {
        return StrExternalRequest.query(params, null);
    }

    /**
     * Retrieve StrExternalRequests
     * <p>
     * Receive a generator of StrExternalRequest objects previously created in the Stark Infra API.
     * An empty or short iteration does not prove that an entity does not exist, because the Core ends a query
     * silently on a network failure or a timeout. Look entities up with page, following the cursor.
     * <p>
     * Parameters (optional):
     * @param params [Map of string to object, default null]: map of parameters for the query
     * limit [Integer, default null]: maximum number of objects to be retrieved. It must be an Integer, since a Long fails with a ClassCastException when the iteration starts. Unlimited if null. ex: 35
     * after [string, default null]: filter for objects created after this date. ex: "2022-01-01"
     * before [string, default null]: filter for objects created before this date. ex: "2022-01-02"
     * status [list of strings, default null]: filter for status of retrieved objects. Options: "created", "processing", "pending", "canceled", "success", "failed"
     * ids [list of strings, default null]: list of ids to filter retrieved objects. Max = 100. ex: ["6613931466260480", "5718398139318272"]
     * endToEndIds [list of strings, default null]: STR control numbers to filter retrieved objects. Max = 100. ex: ["STR20220101000000001"]
     * externalIds [list of strings, default null]: list of external ids to filter retrieved objects. Max = 100. ex: ["my-external-1"]
     * tags [list of strings, default null]: tags to filter retrieved objects. ex: ["treasury"]
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return generator of StrExternalRequest objects with updated attributes
     * @throws Exception error in the request
     */
    public static Generator<StrExternalRequest> query(Map<String, Object> params, User user) throws Exception {
        return Rest.getStream(data, params, user);
    }

    public final static class Page {
        public List<StrExternalRequest> requests;
        public String cursor;

        public Page(List<StrExternalRequest> requests, String cursor) {
            this.requests = requests;
            this.cursor = cursor;
        }
    }

    public static Page page(Map<String, Object> params) throws Exception {
        return page(params, null);
    }

    /**
     * Retrieve paged StrExternalRequests
     * <p>
     * Receive a list of up to 100 StrExternalRequest objects previously created in the Stark Infra API and the cursor to the next page.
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
     * ids [list of strings, default null]: list of ids to filter retrieved objects. Max = 100. ex: ["6613931466260480", "5718398139318272"]
     * endToEndIds [list of strings, default null]: STR control numbers to filter retrieved objects. Max = 100. ex: ["STR20220101000000001"]
     * externalIds [list of strings, default null]: list of external ids to filter retrieved objects. Max = 100. ex: ["my-external-1"]
     * tags [list of strings, default null]: tags to filter retrieved objects. ex: ["treasury"]
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return StrExternalRequest.Page with the list of StrExternalRequest objects and the cursor to retrieve the next page
     * @throws Exception error in the request
     */
    public static Page page(Map<String, Object> params, User user) throws Exception {
        com.starkcore.utils.Page page = Rest.getPage(data, params, user);
        List<StrExternalRequest> requests = new ArrayList<>();
        for (SubResource request: page.entities) {
            requests.add((StrExternalRequest) request);
        }
        return new Page(requests, page.cursor);
    }

    public static List<StrExternalRequest> create(List<?> requests) throws Exception {
        return StrExternalRequest.create(requests, null);
    }

    /**
     * Create StrExternalRequests
     * <p>
     * Send a list of StrExternalRequest objects, or Maps with their input fields, for creation at the Stark Infra API.
     * <p>
     * A refusal is an InputErrors with at least one code in errors. After any other failure the requests may have been created:
     * look the batch up with page by externalIds, following the cursor (never query), then resend only the missing ones with their same externalIds, never new ones.
     * A repeatedExternalId means that entity already exists, even on the first call.
     * See "Handling errors" in the README.
     * <p>
     * Parameters (required):
     * @param requests [list of StrExternalRequest objects or Maps]: list of StrExternalRequest objects to be created in the API
     * <p>
     * Parameters (optional):
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return list of StrExternalRequest objects with updated attributes
     * @throws Exception error in the request
     */
    @SuppressWarnings("unchecked")
    public static List<StrExternalRequest> create(List<?> requests, User user) throws Exception {
        List<StrExternalRequest> requestList = new ArrayList<>();
        for (Object request : requests) {
            if (request instanceof Map) {
                requestList.add(new StrExternalRequest((Map<String, Object>) request));
                continue;
            }
            if (request instanceof StrExternalRequest) {
                requestList.add((StrExternalRequest) request);
                continue;
            }
            throw new Exception("Unknown type \"" + request.getClass() + "\", use StrExternalRequest or HashMap");
        }
        return Rest.post(data, requestList, user);
    }

    /**
     * StrExternalRequest.Log object
     * <p>
     * Every time a StrExternalRequest entity is modified, a corresponding StrExternalRequest.Log
     * is generated for the entity. This log is never generated by the user.
     * Each log carries its type, the full snapshot of the external request at that moment and any errors reported for this event.
     * <p>
     * Attributes (return-only):
     * id [string]: unique id returned when the log is created. ex: "5718398139318272"
     * created [string]: creation datetime for the log. ex: "2022-01-01T00:00:02.000000+00:00"
     * type [string]: type of the StrExternalRequest event which triggered the log creation. Options: "created", "sending", "sent", "pending", "canceling", "canceled", "success", "failed"
     * errors [list of ErrorElement]: errors reported for this event, each with code and message. Compare the code, never the message. A log whose errors list has an element that is not an object with a code and a message cannot be decoded, and its get or page throws
     * request [StrExternalRequest]: StrExternalRequest entity to which the log refers to
     */
    public final static class Log extends Resource {
        static ClassData data = new ClassData(Log.class, "StrExternalRequestLog");

        public String created;
        public String type;
        public List<ErrorElement> errors;
        public StrExternalRequest request;

        public Log(String created, String type, List<ErrorElement> errors, StrExternalRequest request, String id) {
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
         * Retrieve a specific StrExternalRequest.Log
         * <p>
         * Receive a single StrExternalRequest.Log object previously created in the Stark Infra API by its id
         * <p>
         * Parameters (required):
         * @param id [string]: object unique id. ex: "5718398139318272"
         * <p>
         * Parameters (optional):
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
         * <p>
         * Return:
         * @return StrExternalRequest.Log object with updated attributes
         * @throws Exception error in the request
         */
        public static Log get(String id, User user) throws Exception {
            return Rest.getId(data, id, user);
        }

        public static Generator<Log> query(Map<String, Object> params) throws Exception {
            return Log.query(params, null);
        }

        /**
         * Retrieve StrExternalRequest.Logs
         * <p>
         * Receive a generator of StrExternalRequest.Log objects previously created in the Stark Infra API.
         * An empty or short iteration does not prove that a log does not exist, because the Core ends a query
         * silently on a network failure or a timeout. Look logs up with page, following the cursor.
         * <p>
         * Parameters (optional):
         * @param params [Map of string to object, default null]: map of parameters for the query
         * limit [Integer, default null]: maximum number of objects to be retrieved. It must be an Integer, since a Long fails with a ClassCastException when the iteration starts. Unlimited if null. ex: 35
         * after [string, default null]: filter for objects created after this date. ex: "2022-01-01"
         * before [string, default null]: filter for objects created before this date. ex: "2022-01-02"
         * types [list of strings, default null]: filter retrieved objects by types. Options: "created", "sending", "sent", "pending", "canceling", "canceled", "success", "failed"
         * requestIds [list of strings, default null]: list of StrExternalRequest ids to filter retrieved objects. Max = 100. ex: ["6613931466260480", "5718398139318272"]
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
         * <p>
         * Return:
         * @return generator of StrExternalRequest.Log objects with updated attributes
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
         * Retrieve paged StrExternalRequest.Logs
         * <p>
         * Receive a list of up to 100 StrExternalRequest.Log objects previously created in the Stark Infra API and the cursor to the next page.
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
         * requestIds [list of strings, default null]: list of StrExternalRequest ids to filter retrieved objects. Max = 100. ex: ["6613931466260480", "5718398139318272"]
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
         * <p>
         * Return:
         * @return StrExternalRequest.Log.Page with the list of StrExternalRequest.Log objects and the cursor to retrieve the next page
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
