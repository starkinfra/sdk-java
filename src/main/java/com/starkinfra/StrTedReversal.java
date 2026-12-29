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
 * StrTedReversal object
 * <p>
 * An STR TED Reversal returns, fully or partially, a TED your institution received. It is also created when another participant reverses a TED you sent.
 * <p>
 * When you initialize a StrTedReversal, the entity will not be automatically
 * created in the Stark Infra API. The 'create' function sends the objects
 * to the Stark Infra API and returns the list of created objects.
 * <p>
 * Parameters (required):
 * amount [Long]: amount in cents. ex: 1234 (= R$ 12.34)
 * externalId [string]: unique id of your choice. A repeated externalId is rejected with repeatedExternalId, which makes the call idempotent. See the create function for how to retry after an unknown outcome. ex: "my-reversal-1"
 * endToEndId [string]: end-to-end id of the received operation being reversed. ex: "STR20220101000000001"
 * reason [string]: reason for the reversal. Options: "accountClosed", "invalidAccount", "invalidTaxId", "invalidOperation", "invalidOwnership", "invalidAmount", "difference", "fraud", "invalidJudicialDeposit", "outOfTime", "invalidContractId", "duplicatedAmount", "terrorism", "invalidDocument", "nationalTreasure", "bankOrder", "invalidReversal", "invalidCollectionDocument", "invalidDirectDeposit", "taxPaymentReversal", "collectionDifference", "notWithdrawn", "blockedTaxId", "invalidCurrency", "invalidBoletoAmount", "expiredBoleto", "invalidBarcodeDocument", "creditedAccountLimited", "invalidBarcode", "boletoAlreadyPaid", "boletoAlreadyPaidToday", "userRequested", "invalidBoletoDiscount", "invalidPayment", "invalidReceiver", "invalidReceiverTaxId", "invalidSenderTaxId", "boletoNotSent", "protestedBoleto", "invalidBoleto", "boletoDoesNotExist", "invalidAccountForOperation"
 * <p>
 * Parameters (optional):
 * description [string, default null]: free text describing the operation. Up to 200 characters. ex: "Wrong account"
 * tags [list of strings, default null]: list of strings to tag the entity and filter it later. ex: ["reversals"]
 * <p>
 * Attributes (return-only):
 * id [string]: unique id of the TED reversal. ex: "6280549418565632"
 * status [string]: current status of the TED reversal. Options: "created", "processing", "pending", "canceled", "success", "failed"
 * senderBankCode [string]: ISPB of the sending institution. ex: "20018183"
 * receiverBankCode [string]: ISPB of the receiving institution. ex: "60701190"
 * bacenId [string]: unique operation number (NUOp) of the STR message that carried the operation. ex: "20018183202201010000002"
 * returnId [string]: STR control number (NumCtrlSTR) assigned to the reversal itself. ex: "STR20220101000000002"
 * flow [string]: direction of the operation. Options: "in" (received), "out" (sent)
 * bankCode [string]: ISPB of your institution. ex: "20018183"
 * created [string]: creation datetime for the StrTedReversal. ex: "2022-01-01T00:00:00.000000+00:00"
 * updated [string]: latest update datetime for the StrTedReversal. ex: "2022-01-01T00:00:02.000000+00:00"
 */
public final class StrTedReversal extends Resource {

    static ClassData data = new ClassData(StrTedReversal.class, "StrTedReversal");

    public Long amount;
    public String externalId;
    public String endToEndId;
    public String reason;
    public String description;
    public String[] tags;
    public String status;
    public String senderBankCode;
    public String receiverBankCode;
    public String bacenId;
    public String returnId;
    public String flow;
    public String bankCode;
    public String created;
    public String updated;

    public static StrTedReversal get(String id) throws Exception {
        return StrTedReversal.get(id, null);
    }

    public static Generator<StrTedReversal> query(User user) throws Exception {
        return StrTedReversal.query(new HashMap<>(), user);
    }

    public static Generator<StrTedReversal> query() throws Exception {
        return StrTedReversal.query(new HashMap<>(), null);
    }

    public static Page page(User user) throws Exception {
        return page(new HashMap<>(), user);
    }

    public static Page page() throws Exception {
        return page(new HashMap<>(), null);
    }

    /**
     * StrTedReversal object
     * <p>
     * Parameters (required):
     * @param amount [Long]: amount in cents. ex: 1234 (= R$ 12.34)
     * @param externalId [string]: unique id of your choice. ex: "my-reversal-1"
     * @param endToEndId [string]: end-to-end id of the received operation being reversed. ex: "STR20220101000000001"
     * @param reason [string]: reason for the reversal. ex: "invalidAccount"
     * <p>
     * Parameters (optional):
     * @param description [string, default null]: free text describing the operation. Up to 200 characters. ex: "Wrong account"
     * @param tags [list of strings, default null]: list of strings to tag the entity and filter it later. ex: ["reversals"]
     * <p>
     * Attributes (return-only):
     * @param id [string]: unique id of the TED reversal. ex: "6280549418565632"
     * @param status [string]: current status of the TED reversal. Options: "created", "processing", "pending", "canceled", "success", "failed"
     * @param senderBankCode [string]: ISPB of the sending institution. ex: "20018183"
     * @param receiverBankCode [string]: ISPB of the receiving institution. ex: "60701190"
     * @param bacenId [string]: unique operation number (NUOp) of the STR message that carried the operation. ex: "20018183202201010000002"
     * @param returnId [string]: STR control number (NumCtrlSTR) assigned to the reversal itself. ex: "STR20220101000000002"
     * @param flow [string]: direction of the operation. Options: "in" (received), "out" (sent)
     * @param bankCode [string]: ISPB of your institution. ex: "20018183"
     * @param created [string]: creation datetime. ex: "2022-01-01T00:00:00.000000+00:00"
     * @param updated [string]: latest update datetime. ex: "2022-01-01T00:00:02.000000+00:00"
     */
    public StrTedReversal(Long amount, String externalId, String endToEndId, String reason, String description,
                          String[] tags, String status, String senderBankCode, String receiverBankCode,
                          String bacenId, String returnId, String flow, String bankCode, String created,
                          String updated, String id
    ) {
        super(id);
        this.amount = amount;
        this.externalId = externalId;
        this.endToEndId = endToEndId;
        this.reason = reason;
        this.description = description;
        this.tags = tags;
        this.status = status;
        this.senderBankCode = senderBankCode;
        this.receiverBankCode = receiverBankCode;
        this.bacenId = bacenId;
        this.returnId = returnId;
        this.flow = flow;
        this.bankCode = bankCode;
        this.created = created;
        this.updated = updated;
    }

    /**
     * StrTedReversal object from a Map
     * <p>
     * Reads only the input fields listed above. An unknown key is refused with an Exception. The amount accepts
     * a Long or an Integer; any other type, such as a Double, fails with a ClassCastException instead of being truncated.
     * <p>
     * @param data [Map]: input fields of the StrTedReversal
     * @throws Exception if the Map has an unknown key
     */
    public StrTedReversal(Map<String, Object> data) throws Exception {
        super(null);
        HashMap<String, Object> dataCopy = new HashMap<>(data);

        Object amountRaw = dataCopy.remove("amount");
        this.amount = amountRaw == null ? null : amountRaw instanceof Integer ? Long.valueOf(((Integer) amountRaw).longValue()) : (Long) amountRaw;
        this.externalId = (String) dataCopy.remove("externalId");
        this.endToEndId = (String) dataCopy.remove("endToEndId");
        this.reason = (String) dataCopy.remove("reason");
        this.description = (String) dataCopy.remove("description");
        this.tags = (String[]) dataCopy.remove("tags");

        if (!dataCopy.isEmpty()) {
            throw new Exception("Unknown parameters used in constructor: [" + String.join(", ", dataCopy.keySet()) + "]");
        }
    }

    /**
     * Retrieve a specific StrTedReversal
     * <p>
     * Receive a single StrTedReversal object previously created in the Stark Infra API by its id
     * <p>
     * Parameters (required):
     * @param id [string]: object unique id. ex: "6280549418565632"
     * <p>
     * Parameters (optional):
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return StrTedReversal object with updated attributes
     * @throws Exception error in the request
     */
    public static StrTedReversal get(String id, User user) throws Exception {
        return Rest.getId(data, id, user);
    }

    public static Generator<StrTedReversal> query(Map<String, Object> params) throws Exception {
        return StrTedReversal.query(params, null);
    }

    /**
     * Retrieve StrTedReversals
     * <p>
     * Receive a generator of StrTedReversal objects previously created in the Stark Infra API.
     * An empty or short iteration does not prove that an entity does not exist: on a network failure or a timeout
     * the iteration ends silently, without an exception. After an unknown outcome, look entities up with page, following the cursor.
     * <p>
     * Parameters (optional):
     * @param params [Map of string to object, default null]: map of parameters for the query
     * limit [Integer, default null]: maximum number of objects to be retrieved. It must be an Integer, since a Long fails with a ClassCastException when the iteration starts. Unlimited if null. ex: 35
     * after [string, default null]: filter for objects created after this date. ex: "2022-01-01"
     * before [string, default null]: filter for objects created before this date. ex: "2022-01-02"
     * status [list of strings, default null]: filter for status of retrieved objects. Options: "created", "processing", "pending", "canceled", "success", "failed"
     * ids [list of strings, default null]: list of ids to filter retrieved objects. Max = 100. ex: ["6280549418565632", "5718398139318272"]
     * endToEndIds [list of strings, default null]: STR control numbers to filter retrieved objects. Max = 100. ex: ["STR20220101000000001"]
     * externalIds [list of strings, default null]: list of external ids to filter retrieved objects. Max = 100. ex: ["my-reversal-1"]
     * tags [list of strings, default null]: tags to filter retrieved objects. ex: ["reversals"]
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return generator of StrTedReversal objects with updated attributes
     * @throws Exception error in the request
     */
    public static Generator<StrTedReversal> query(Map<String, Object> params, User user) throws Exception {
        return Rest.getStream(data, params, user);
    }

    public final static class Page {
        public List<StrTedReversal> reversals;
        public String cursor;

        public Page(List<StrTedReversal> reversals, String cursor) {
            this.reversals = reversals;
            this.cursor = cursor;
        }
    }

    public static Page page(Map<String, Object> params) throws Exception {
        return page(params, null);
    }

    /**
     * Retrieve paged StrTedReversals
     * <p>
     * Receive a list of up to 100 StrTedReversal objects previously created in the Stark Infra API and the cursor to the next page.
     * Use this function instead of query if you want to manually page your reversals. Unlike query, it throws on a network failure or a timeout.
     * A response without the cursor key makes the Core throw a NullPointerException, which is also an unknown outcome on the lookup path.
     * <p>
     * Parameters (optional):
     * @param params [Map of string to object, default null]: map of parameters for the query
     * cursor [string, default null]: cursor returned on the previous page function call
     * limit [Integer, default 100]: maximum number of objects to be retrieved. Max = 100. ex: 35
     * after [string, default null]: filter for objects created after this date. ex: "2022-01-01"
     * before [string, default null]: filter for objects created before this date. ex: "2022-01-02"
     * status [list of strings, default null]: filter for status of retrieved objects. Options: "created", "processing", "pending", "canceled", "success", "failed"
     * ids [list of strings, default null]: list of ids to filter retrieved objects. Max = 100. ex: ["6280549418565632", "5718398139318272"]
     * endToEndIds [list of strings, default null]: STR control numbers to filter retrieved objects. Max = 100. ex: ["STR20220101000000001"]
     * externalIds [list of strings, default null]: list of external ids to filter retrieved objects. Max = 100. ex: ["my-reversal-1"]
     * tags [list of strings, default null]: tags to filter retrieved objects. ex: ["reversals"]
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return StrTedReversal.Page with the list of StrTedReversal objects and the cursor to retrieve the next page
     * @throws Exception error in the request
     */
    public static Page page(Map<String, Object> params, User user) throws Exception {
        com.starkcore.utils.Page page = Rest.getPage(data, params, user);
        List<StrTedReversal> reversals = new ArrayList<>();
        for (SubResource reversal: page.entities) {
            reversals.add((StrTedReversal) reversal);
        }
        return new Page(reversals, page.cursor);
    }

    public static List<StrTedReversal> create(List<?> reversals) throws Exception {
        return StrTedReversal.create(reversals, null);
    }

    /**
     * Create StrTedReversals
     * <p>
     * Send a list of StrTedReversal objects, or Maps with their input fields, for creation at the Stark Infra API.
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
     * @param reversals [list of StrTedReversal objects or Maps]: list of StrTedReversal objects to be created in the API
     * <p>
     * Parameters (optional):
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return list of StrTedReversal objects with updated attributes
     * @throws Exception error in the request
     */
    @SuppressWarnings("unchecked")
    public static List<StrTedReversal> create(List<?> reversals, User user) throws Exception {
        List<StrTedReversal> reversalList = new ArrayList<>();
        for (Object reversal : reversals) {
            if (reversal instanceof Map) {
                reversalList.add(new StrTedReversal((Map<String, Object>) reversal));
                continue;
            }
            if (reversal instanceof StrTedReversal) {
                reversalList.add((StrTedReversal) reversal);
                continue;
            }
            throw new Exception("Unknown type \"" + reversal.getClass() + "\", use StrTedReversal or HashMap");
        }
        return Rest.post(data, reversalList, user);
    }

    /**
     * StrTedReversal.Log object
     * <p>
     * Every time a StrTedReversal entity is modified, a corresponding StrTedReversal.Log
     * is generated for the entity. This log is never generated by the user.
     * Each log carries its type, the full snapshot of the TED reversal at that moment and any errors reported for this event.
     * <p>
     * Attributes (return-only):
     * id [string]: unique id returned when the log is created. ex: "5718398139318272"
     * created [string]: creation datetime for the log. ex: "2022-01-01T00:00:02.000000+00:00"
     * type [string]: type of the StrTedReversal event which triggered the log creation. Options: "created", "sending", "sent", "pending", "canceling", "canceled", "success", "failed"
     * errors [list of ErrorElement]: errors reported for this event, each with code and message. Compare the code, never the message. A log whose errors list has an element that is not an object with a code and a message cannot be decoded, and its get or page throws
     * reversal [StrTedReversal]: StrTedReversal entity to which the log refers to
     */
    public final static class Log extends Resource {
        static ClassData data = new ClassData(Log.class, "StrTedReversalLog");

        public String created;
        public String type;
        public List<ErrorElement> errors;
        public StrTedReversal reversal;

        public Log(String created, String type, List<ErrorElement> errors, StrTedReversal reversal, String id) {
            super(id);
            this.created = created;
            this.type = type;
            this.errors = errors;
            this.reversal = reversal;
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
         * Retrieve a specific StrTedReversal.Log
         * <p>
         * Receive a single StrTedReversal.Log object previously created by the Stark Infra API by its id
         * <p>
         * Parameters (required):
         * @param id [string]: object unique id. ex: "5718398139318272"
         * <p>
         * Parameters (optional):
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
         * <p>
         * Return:
         * @return StrTedReversal.Log object with updated attributes
         * @throws Exception error in the request
         */
        public static Log get(String id, User user) throws Exception {
            return Rest.getId(data, id, user);
        }

        public static Generator<Log> query(Map<String, Object> params) throws Exception {
            return Log.query(params, null);
        }

        /**
         * Retrieve StrTedReversal.Logs
         * <p>
         * Receive a generator of StrTedReversal.Log objects previously created in the Stark Infra API.
         * An empty or short iteration does not prove that a log does not exist: on a network failure or a timeout
         * the iteration ends silently, without an exception. After an unknown outcome, look logs up with page, following the cursor.
         * <p>
         * Parameters (optional):
         * @param params [Map of string to object, default null]: map of parameters for the query
         * limit [Integer, default null]: maximum number of objects to be retrieved. It must be an Integer, since a Long fails with a ClassCastException when the iteration starts. Unlimited if null. ex: 35
         * after [string, default null]: filter for objects created after this date. ex: "2022-01-01"
         * before [string, default null]: filter for objects created before this date. ex: "2022-01-02"
         * types [list of strings, default null]: filter retrieved objects by types. Options: "created", "sending", "sent", "pending", "canceling", "canceled", "success", "failed"
         * reversalIds [list of strings, default null]: list of StrTedReversal ids to filter retrieved objects. Max = 100. ex: ["6280549418565632", "5718398139318272"]
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
         * <p>
         * Return:
         * @return generator of StrTedReversal.Log objects with updated attributes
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
         * Retrieve paged StrTedReversal.Logs
         * <p>
         * Receive a list of up to 100 StrTedReversal.Log objects previously created in the Stark Infra API and the cursor to the next page.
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
         * reversalIds [list of strings, default null]: list of StrTedReversal ids to filter retrieved objects. Max = 100. ex: ["6280549418565632", "5718398139318272"]
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
         * <p>
         * Return:
         * @return StrTedReversal.Log.Page with the list of StrTedReversal.Log objects and the cursor to retrieve the next page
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
