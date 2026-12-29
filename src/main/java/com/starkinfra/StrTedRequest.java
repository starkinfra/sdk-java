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
 * StrTedRequest object
 * <p>
 * An STR TED Request is a TED sent to or received from another STR participant.
 * Outbound requests are created with status "created" and queued for delivery to STR. Follow their progress through the logs.
 * <p>
 * When you initialize a StrTedRequest, the entity will not be automatically
 * created in the Stark Infra API. The 'create' function sends the objects
 * to the Stark Infra API and returns the list of created objects.
 * <p>
 * Parameters (required):
 * amount [Long]: amount in cents. ex: 1234 (= R$ 12.34)
 * externalId [string]: unique id of your choice. A repeated externalId is rejected with repeatedExternalId, which makes the call idempotent. See the create function for how to retry after an unknown outcome. ex: "my-ted-1"
 * senderAccountNumber [string]: account number of the sender. The check digit is accepted after a hyphen and returned concatenated: "76543-8" becomes "765438". ex: "76543-8"
 * senderBranchCode [string]: branch code of the sender. A check digit sent after a hyphen is dropped: "1234-5" becomes "1234". ex: "1234"
 * senderAccountType [string]: account type of the sender. Options: "checking", "savings", "payment", "salary", "escrow"
 * senderName [string]: full name of the sender. Longer names are truncated to 80 characters, with no error. Accents and characters outside the SPB set are removed. ex: "Jamie Lannister"
 * senderTaxId [string]: CPF or CNPJ of the sender. ex: "012.345.678-90"
 * receiverBankCode [string]: bank code (up to 3 digits) or ISPB (8 digits) of the receiving institution. Must be registered at the BCB. It is stored and returned as the ISPB. ex: "341"
 * receiverAccountNumber [string]: account number of the receiver. The check digit is accepted after a hyphen and returned concatenated: "12345-6" becomes "123456". ex: "12345-6"
 * receiverBranchCode [string]: branch code of the receiver. A check digit sent after a hyphen is dropped: "0001-5" becomes "0001". ex: "0001"
 * receiverAccountType [string]: account type of the receiver. Options: "checking", "savings", "payment", "salary", "escrow"
 * receiverName [string]: full name of the receiver. Longer names are truncated to 80 characters, with no error. Accents and characters outside the SPB set are removed. ex: "Arya Stark"
 * receiverTaxId [string]: CPF or CNPJ of the receiver. ex: "123.456.789-09"
 * <p>
 * Parameters (optional):
 * description [string, default null]: free text describing the operation. Up to 200 characters. ex: "Invoice 1234"
 * tags [list of strings, default null]: list of strings to tag the entity and filter it later. ex: ["invoice-1234"]
 * <p>
 * Attributes (return-only):
 * id [string]: unique id of the TED request. ex: "5155165527080960"
 * status [string]: current status of the TED request. Options: "created", "processing", "pending", "canceled", "success", "failed"
 * senderBankCode [string]: ISPB of the sending institution. ex: "20018183"
 * bacenId [string]: unique operation number (NUOp) of the STR message that carried the operation. ex: "20018183202201010000001"
 * endToEndId [string]: STR control number (NumCtrlSTR) that identifies the operation. ex: "STR20220101000000001"
 * flow [string]: direction of the operation. Options: "in" (received), "out" (sent)
 * bankCode [string]: ISPB of your institution. ex: "20018183"
 * metadata [HashMap of string to object]: additional data informed by STR. On judicial TEDs received, it holds courtName, courtCode, courtCaseNumber, authorName and defendantName. Empty otherwise. Numbers inside it are decoded as Double.
 * created [string]: creation datetime for the StrTedRequest. ex: "2022-01-01T00:00:00.000000+00:00"
 * updated [string]: latest update datetime for the StrTedRequest. ex: "2022-01-01T00:00:02.000000+00:00"
 */
public final class StrTedRequest extends Resource {

    static ClassData data = new ClassData(StrTedRequest.class, "StrTedRequest");

    public Long amount;
    public String externalId;
    public String senderAccountNumber;
    public String senderBranchCode;
    public String senderAccountType;
    public String senderName;
    public String senderTaxId;
    public String receiverBankCode;
    public String receiverAccountNumber;
    public String receiverBranchCode;
    public String receiverAccountType;
    public String receiverName;
    public String receiverTaxId;
    public String description;
    public String[] tags;
    public String status;
    public String senderBankCode;
    public String bacenId;
    public String endToEndId;
    public String flow;
    public String bankCode;
    public HashMap<String, Object> metadata;
    public String created;
    public String updated;

    public static StrTedRequest get(String id) throws Exception {
        return StrTedRequest.get(id, null);
    }

    public static Generator<StrTedRequest> query(User user) throws Exception {
        return StrTedRequest.query(new HashMap<>(), user);
    }

    public static Generator<StrTedRequest> query() throws Exception {
        return StrTedRequest.query(new HashMap<>(), null);
    }

    public static Page page(User user) throws Exception {
        return page(new HashMap<>(), user);
    }

    public static Page page() throws Exception {
        return page(new HashMap<>(), null);
    }

    /**
     * StrTedRequest object
     * <p>
     * Parameters (required):
     * @param amount [Long]: amount in cents. ex: 1234 (= R$ 12.34)
     * @param externalId [string]: unique id of your choice. ex: "my-ted-1"
     * @param senderAccountNumber [string]: account number of the sender. ex: "76543-8"
     * @param senderBranchCode [string]: branch code of the sender. ex: "1234"
     * @param senderAccountType [string]: account type of the sender. Options: "checking", "savings", "payment", "salary", "escrow"
     * @param senderName [string]: full name of the sender. ex: "Jamie Lannister"
     * @param senderTaxId [string]: CPF or CNPJ of the sender. ex: "012.345.678-90"
     * @param receiverBankCode [string]: bank code (up to 3 digits) or ISPB (8 digits) of the receiving institution. ex: "341"
     * @param receiverAccountNumber [string]: account number of the receiver. ex: "12345-6"
     * @param receiverBranchCode [string]: branch code of the receiver. ex: "0001"
     * @param receiverAccountType [string]: account type of the receiver. Options: "checking", "savings", "payment", "salary", "escrow"
     * @param receiverName [string]: full name of the receiver. ex: "Arya Stark"
     * @param receiverTaxId [string]: CPF or CNPJ of the receiver. ex: "123.456.789-09"
     * <p>
     * Parameters (optional):
     * @param description [string, default null]: free text describing the operation. Up to 200 characters. ex: "Invoice 1234"
     * @param tags [list of strings, default null]: list of strings to tag the entity and filter it later. ex: ["invoice-1234"]
     * <p>
     * Attributes (return-only):
     * @param id [string]: unique id of the TED request. ex: "5155165527080960"
     * @param status [string]: current status of the TED request. Options: "created", "processing", "pending", "canceled", "success", "failed"
     * @param senderBankCode [string]: ISPB of the sending institution. ex: "20018183"
     * @param bacenId [string]: unique operation number (NUOp) of the STR message that carried the operation. ex: "20018183202201010000001"
     * @param endToEndId [string]: STR control number (NumCtrlSTR) that identifies the operation. ex: "STR20220101000000001"
     * @param flow [string]: direction of the operation. Options: "in" (received), "out" (sent)
     * @param bankCode [string]: ISPB of your institution. ex: "20018183"
     * @param metadata [HashMap of string to object]: additional data informed by STR. Numbers inside it are decoded as Double.
     * @param created [string]: creation datetime. ex: "2022-01-01T00:00:00.000000+00:00"
     * @param updated [string]: latest update datetime. ex: "2022-01-01T00:00:02.000000+00:00"
     */
    public StrTedRequest(Long amount, String externalId, String senderAccountNumber, String senderBranchCode,
                         String senderAccountType, String senderName, String senderTaxId, String receiverBankCode,
                         String receiverAccountNumber, String receiverBranchCode, String receiverAccountType,
                         String receiverName, String receiverTaxId, String description, String[] tags, String status,
                         String senderBankCode, String bacenId, String endToEndId, String flow, String bankCode,
                         HashMap<String, Object> metadata, String created, String updated, String id
    ) {
        super(id);
        this.amount = amount;
        this.externalId = externalId;
        this.senderAccountNumber = senderAccountNumber;
        this.senderBranchCode = senderBranchCode;
        this.senderAccountType = senderAccountType;
        this.senderName = senderName;
        this.senderTaxId = senderTaxId;
        this.receiverBankCode = receiverBankCode;
        this.receiverAccountNumber = receiverAccountNumber;
        this.receiverBranchCode = receiverBranchCode;
        this.receiverAccountType = receiverAccountType;
        this.receiverName = receiverName;
        this.receiverTaxId = receiverTaxId;
        this.description = description;
        this.tags = tags;
        this.status = status;
        this.senderBankCode = senderBankCode;
        this.bacenId = bacenId;
        this.endToEndId = endToEndId;
        this.flow = flow;
        this.bankCode = bankCode;
        this.metadata = metadata;
        this.created = created;
        this.updated = updated;
    }

    /**
     * StrTedRequest object from a Map
     * <p>
     * Reads only the input fields listed above. An unknown key is refused with an Exception. The amount accepts
     * a Long or an Integer; any other type, such as a Double, fails with a ClassCastException instead of being truncated.
     * <p>
     * @param data [Map]: input fields of the StrTedRequest
     * @throws Exception if the Map has an unknown key
     */
    public StrTedRequest(Map<String, Object> data) throws Exception {
        super(null);
        HashMap<String, Object> dataCopy = new HashMap<>(data);

        Object amountRaw = dataCopy.remove("amount");
        this.amount = amountRaw == null ? null : amountRaw instanceof Integer ? Long.valueOf(((Integer) amountRaw).longValue()) : (Long) amountRaw;
        this.externalId = (String) dataCopy.remove("externalId");
        this.senderAccountNumber = (String) dataCopy.remove("senderAccountNumber");
        this.senderBranchCode = (String) dataCopy.remove("senderBranchCode");
        this.senderAccountType = (String) dataCopy.remove("senderAccountType");
        this.senderName = (String) dataCopy.remove("senderName");
        this.senderTaxId = (String) dataCopy.remove("senderTaxId");
        this.receiverBankCode = (String) dataCopy.remove("receiverBankCode");
        this.receiverAccountNumber = (String) dataCopy.remove("receiverAccountNumber");
        this.receiverBranchCode = (String) dataCopy.remove("receiverBranchCode");
        this.receiverAccountType = (String) dataCopy.remove("receiverAccountType");
        this.receiverName = (String) dataCopy.remove("receiverName");
        this.receiverTaxId = (String) dataCopy.remove("receiverTaxId");
        this.description = (String) dataCopy.remove("description");
        this.tags = (String[]) dataCopy.remove("tags");

        if (!dataCopy.isEmpty()) {
            throw new Exception("Unknown parameters used in constructor: [" + String.join(", ", dataCopy.keySet()) + "]");
        }
    }

    /**
     * Retrieve a specific StrTedRequest
     * <p>
     * Receive a single StrTedRequest object previously created in the Stark Infra API by its id
     * <p>
     * Parameters (required):
     * @param id [string]: object unique id. ex: "5155165527080960"
     * <p>
     * Parameters (optional):
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return StrTedRequest object with updated attributes
     * @throws Exception error in the request
     */
    public static StrTedRequest get(String id, User user) throws Exception {
        return Rest.getId(data, id, user);
    }

    public static Generator<StrTedRequest> query(Map<String, Object> params) throws Exception {
        return StrTedRequest.query(params, null);
    }

    /**
     * Retrieve StrTedRequests
     * <p>
     * Receive a generator of StrTedRequest objects previously created in the Stark Infra API.
     * An empty or short iteration does not prove that an entity does not exist: on a network failure or a timeout
     * the iteration ends silently, without an exception. After an unknown outcome, look entities up with page, following the cursor.
     * <p>
     * Parameters (optional):
     * @param params [Map of string to object, default null]: map of parameters for the query
     * limit [Integer, default null]: maximum number of objects to be retrieved. It must be an Integer, since a Long fails with a ClassCastException when the iteration starts. Unlimited if null. ex: 35
     * after [string, default null]: filter for objects created after this date. ex: "2022-01-01"
     * before [string, default null]: filter for objects created before this date. ex: "2022-01-02"
     * status [list of strings, default null]: filter for status of retrieved objects. Options: "created", "processing", "pending", "canceled", "success", "failed"
     * ids [list of strings, default null]: list of ids to filter retrieved objects. Max = 100. ex: ["5155165527080960", "5718398139318272"]
     * endToEndIds [list of strings, default null]: STR control numbers to filter retrieved objects. Max = 100. ex: ["STR20220101000000001"]
     * externalIds [list of strings, default null]: list of external ids to filter retrieved objects. Max = 100. ex: ["my-ted-1"]
     * tags [list of strings, default null]: tags to filter retrieved objects. ex: ["invoice-1234"]
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return generator of StrTedRequest objects with updated attributes
     * @throws Exception error in the request
     */
    public static Generator<StrTedRequest> query(Map<String, Object> params, User user) throws Exception {
        return Rest.getStream(data, params, user);
    }

    public final static class Page {
        public List<StrTedRequest> requests;
        public String cursor;

        public Page(List<StrTedRequest> requests, String cursor) {
            this.requests = requests;
            this.cursor = cursor;
        }
    }

    public static Page page(Map<String, Object> params) throws Exception {
        return page(params, null);
    }

    /**
     * Retrieve paged StrTedRequests
     * <p>
     * Receive a list of up to 100 StrTedRequest objects previously created in the Stark Infra API and the cursor to the next page.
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
     * ids [list of strings, default null]: list of ids to filter retrieved objects. Max = 100. ex: ["5155165527080960", "5718398139318272"]
     * endToEndIds [list of strings, default null]: STR control numbers to filter retrieved objects. Max = 100. ex: ["STR20220101000000001"]
     * externalIds [list of strings, default null]: list of external ids to filter retrieved objects. Max = 100. ex: ["my-ted-1"]
     * tags [list of strings, default null]: tags to filter retrieved objects. ex: ["invoice-1234"]
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return StrTedRequest.Page with the list of StrTedRequest objects and the cursor to retrieve the next page
     * @throws Exception error in the request
     */
    public static Page page(Map<String, Object> params, User user) throws Exception {
        com.starkcore.utils.Page page = Rest.getPage(data, params, user);
        List<StrTedRequest> requests = new ArrayList<>();
        for (SubResource request: page.entities) {
            requests.add((StrTedRequest) request);
        }
        return new Page(requests, page.cursor);
    }

    public static List<StrTedRequest> create(List<?> requests) throws Exception {
        return StrTedRequest.create(requests, null);
    }

    /**
     * Create StrTedRequests
     * <p>
     * Send a list of StrTedRequest objects, or Maps with their input fields, for creation at the Stark Infra API.
     * <p>
     * The SDK does not validate the input: the API does. A refusal is an InputErrors (com.starkcore.error.InputErrors)
     * with at least one code in errors. If any code is repeatedExternalId, that entity already exists, even on the first call
     * (another process, a retry or a resend by the HTTP client can have created it): look it up with page by externalIds and
     * never create it again with another externalId. Any other code means the batch was not created.
     * Every other outcome is unknown: an InputErrors without codes, an InternalServerError, an UnknownError,
     * an IOException (a dropped connection or a timeout) and an exception thrown while reading the response, which includes
     * a 2xx other than 200: it surfaces as a NullPointerException, or as an AssertionError when assertions are enabled,
     * and a catch (Exception) does not catch the second case. After an unknown outcome, repeat the call with the same externalId.
     * Look the batch up with page, following the cursor, filtering by externalIds, and resend only the missing ones with their same externalIds.
     * Do not look it up with query: the Core ends a query silently on a network failure or a timeout, so an empty or short iteration does not prove that the entity does not exist.
     * <p>
     * Parameters (required):
     * @param requests [list of StrTedRequest objects or Maps]: list of StrTedRequest objects to be created in the API
     * <p>
     * Parameters (optional):
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return list of StrTedRequest objects with updated attributes
     * @throws Exception error in the request
     */
    @SuppressWarnings("unchecked")
    public static List<StrTedRequest> create(List<?> requests, User user) throws Exception {
        List<StrTedRequest> requestList = new ArrayList<>();
        for (Object request : requests) {
            if (request instanceof Map) {
                requestList.add(new StrTedRequest((Map<String, Object>) request));
                continue;
            }
            if (request instanceof StrTedRequest) {
                requestList.add((StrTedRequest) request);
                continue;
            }
            throw new Exception("Unknown type \"" + request.getClass() + "\", use StrTedRequest or HashMap");
        }
        return Rest.post(data, requestList, user);
    }

    /**
     * StrTedRequest.Log object
     * <p>
     * Every time a StrTedRequest entity is modified, a corresponding StrTedRequest.Log
     * is generated for the entity. This log is never generated by the user.
     * Each log carries its type, the full snapshot of the TED request at that moment and any errors reported for this event.
     * <p>
     * Attributes (return-only):
     * id [string]: unique id returned when the log is created. ex: "5718398139318272"
     * created [string]: creation datetime for the log. ex: "2022-01-01T00:00:02.000000+00:00"
     * type [string]: type of the StrTedRequest event which triggered the log creation. Options: "created", "sending", "sent", "pending", "canceling", "canceled", "success", "failed"
     * errors [list of ErrorElement]: errors reported for this event, each with code and message. Compare the code, never the message. A log whose errors list has an element that is not an object with a code and a message cannot be decoded, and its get or page throws
     * request [StrTedRequest]: StrTedRequest entity to which the log refers to
     */
    public final static class Log extends Resource {
        static ClassData data = new ClassData(Log.class, "StrTedRequestLog");

        public String created;
        public String type;
        public List<ErrorElement> errors;
        public StrTedRequest request;

        public Log(String created, String type, List<ErrorElement> errors, StrTedRequest request, String id) {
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
         * Retrieve a specific StrTedRequest.Log
         * <p>
         * Receive a single StrTedRequest.Log object previously created by the Stark Infra API by its id
         * <p>
         * Parameters (required):
         * @param id [string]: object unique id. ex: "5718398139318272"
         * <p>
         * Parameters (optional):
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
         * <p>
         * Return:
         * @return StrTedRequest.Log object with updated attributes
         * @throws Exception error in the request
         */
        public static Log get(String id, User user) throws Exception {
            return Rest.getId(data, id, user);
        }

        public static Generator<Log> query(Map<String, Object> params) throws Exception {
            return Log.query(params, null);
        }

        /**
         * Retrieve StrTedRequest.Logs
         * <p>
         * Receive a generator of StrTedRequest.Log objects previously created in the Stark Infra API.
         * An empty or short iteration does not prove that a log does not exist: on a network failure or a timeout
         * the iteration ends silently, without an exception. After an unknown outcome, look logs up with page, following the cursor.
         * <p>
         * Parameters (optional):
         * @param params [Map of string to object, default null]: map of parameters for the query
         * limit [Integer, default null]: maximum number of objects to be retrieved. It must be an Integer, since a Long fails with a ClassCastException when the iteration starts. Unlimited if null. ex: 35
         * after [string, default null]: filter for objects created after this date. ex: "2022-01-01"
         * before [string, default null]: filter for objects created before this date. ex: "2022-01-02"
         * types [list of strings, default null]: filter retrieved objects by types. Options: "created", "sending", "sent", "pending", "canceling", "canceled", "success", "failed"
         * requestIds [list of strings, default null]: list of StrTedRequest ids to filter retrieved objects. Max = 100. ex: ["5155165527080960", "5718398139318272"]
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
         * <p>
         * Return:
         * @return generator of StrTedRequest.Log objects with updated attributes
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
         * Retrieve paged StrTedRequest.Logs
         * <p>
         * Receive a list of up to 100 StrTedRequest.Log objects previously created in the Stark Infra API and the cursor to the next page.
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
         * requestIds [list of strings, default null]: list of StrTedRequest ids to filter retrieved objects. Max = 100. ex: ["5155165527080960", "5718398139318272"]
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
         * <p>
         * Return:
         * @return StrTedRequest.Log.Page with the list of StrTedRequest.Log objects and the cursor to retrieve the next page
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
