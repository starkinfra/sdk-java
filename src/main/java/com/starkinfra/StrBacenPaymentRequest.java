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
 * StrBacenPaymentRequest object
 * <p>
 * An STR Bacen Payment Request is a charge the BCB issues to your institution.
 * It is created by inbound STR messages, so the resource is read only. Pay it through StrBacenPayment.
 * <p>
 * Attributes (return-only):
 * id [string]: unique id of the Bacen payment request. ex: "5981626624917504"
 * amount [Long]: amount in cents. ex: 12050 (= R$ 120.50)
 * bacenId [string]: unique operation number (NUOp) of the STR message that carried the operation. ex: "20018183202201010000007"
 * endToEndId [string]: SLB control number (NumCtrlSLB) that identifies the charge. Use it as the originalEndToEndId to pay it. ex: "SLB20220101000000007"
 * referenceId [string]: SLB control number of the original operation the charge refers to (NumCtrlSLBOr), when informed.
 * referenceTaxId [string]: CNPJ of the agreement holder (CNPJConv), when informed.
 * due [string]: due date of the charge, informed by the BCB, as the end of the due day. ex: "2022-01-10T23:59:59.999999+00:00"
 * description [string]: free text describing the operation. ex: "STR fee"
 * reason [string]: reason for the charge. Options: "financialStrFee", "nonFinancialStrFee", "settlementBacenFee", "sisbacenSettlementFee", "nonFinancialSisbacenFee", "other"
 * accountNumber [string]: number of the account to be debited, when informed.
 * accountType [string]: type of the account to be debited, when informed.
 * branchCode [string]: branch code of the account to be debited, when informed.
 * bankCode [string]: ISPB of your institution. ex: "20018183"
 * taxId [string]: CPF or CNPJ of the debited client, when informed. ex: "20.018.183/0001-80"
 * status [string]: current status of the Bacen payment request. Options: "created", "canceled"
 * created [string]: creation datetime for the StrBacenPaymentRequest. ex: "2022-01-01T00:00:00.000000+00:00"
 * updated [string]: latest update datetime for the StrBacenPaymentRequest. ex: "2022-01-01T00:00:00.000000+00:00"
 */
public final class StrBacenPaymentRequest extends Resource {

    static ClassData data = new ClassData(StrBacenPaymentRequest.class, "StrBacenPaymentRequest");

    public Long amount;
    public String bacenId;
    public String endToEndId;
    public String referenceId;
    public String referenceTaxId;
    public String due;
    public String description;
    public String reason;
    public String accountNumber;
    public String accountType;
    public String branchCode;
    public String bankCode;
    public String taxId;
    public String status;
    public String created;
    public String updated;

    public static StrBacenPaymentRequest get(String id) throws Exception {
        return StrBacenPaymentRequest.get(id, null);
    }

    public static Generator<StrBacenPaymentRequest> query(User user) throws Exception {
        return StrBacenPaymentRequest.query(new HashMap<>(), user);
    }

    public static Generator<StrBacenPaymentRequest> query() throws Exception {
        return StrBacenPaymentRequest.query(new HashMap<>(), null);
    }

    public static Page page(User user) throws Exception {
        return page(new HashMap<>(), user);
    }

    public static Page page() throws Exception {
        return page(new HashMap<>(), null);
    }

    /**
     * StrBacenPaymentRequest object
     * <p>
     * Attributes (return-only):
     * @param id [string]: unique id of the Bacen payment request. ex: "5981626624917504"
     * @param amount [Long]: amount in cents. ex: 12050 (= R$ 120.50)
     * @param bacenId [string]: unique operation number (NUOp) of the STR message that carried the operation. ex: "20018183202201010000007"
     * @param endToEndId [string]: SLB control number (NumCtrlSLB) that identifies the charge. ex: "SLB20220101000000007"
     * @param referenceId [string]: SLB control number of the original operation the charge refers to (NumCtrlSLBOr), when informed.
     * @param referenceTaxId [string]: CNPJ of the agreement holder (CNPJConv), when informed.
     * @param due [string]: due date of the charge, informed by the BCB. ex: "2022-01-10T23:59:59.999999+00:00"
     * @param description [string]: free text describing the operation. ex: "STR fee"
     * @param reason [string]: reason for the charge. Options: "financialStrFee", "nonFinancialStrFee", "settlementBacenFee", "sisbacenSettlementFee", "nonFinancialSisbacenFee", "other"
     * @param accountNumber [string]: number of the account to be debited, when informed.
     * @param accountType [string]: type of the account to be debited, when informed.
     * @param branchCode [string]: branch code of the account to be debited, when informed.
     * @param bankCode [string]: ISPB of your institution. ex: "20018183"
     * @param taxId [string]: CPF or CNPJ of the debited client, when informed. ex: "20.018.183/0001-80"
     * @param status [string]: current status of the Bacen payment request. Options: "created", "canceled"
     * @param created [string]: creation datetime for the StrBacenPaymentRequest. ex: "2022-01-01T00:00:00.000000+00:00"
     * @param updated [string]: latest update datetime for the StrBacenPaymentRequest. ex: "2022-01-01T00:00:00.000000+00:00"
     */
    public StrBacenPaymentRequest(Long amount, String bacenId, String endToEndId, String referenceId,
                                  String referenceTaxId, String due, String description, String reason,
                                  String accountNumber, String accountType, String branchCode, String bankCode,
                                  String taxId, String status, String created, String updated, String id
    ) {
        super(id);
        this.amount = amount;
        this.bacenId = bacenId;
        this.endToEndId = endToEndId;
        this.referenceId = referenceId;
        this.referenceTaxId = referenceTaxId;
        this.due = due;
        this.description = description;
        this.reason = reason;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.branchCode = branchCode;
        this.bankCode = bankCode;
        this.taxId = taxId;
        this.status = status;
        this.created = created;
        this.updated = updated;
    }

    /**
     * Retrieve a specific StrBacenPaymentRequest
     * <p>
     * Receive a single StrBacenPaymentRequest object previously received in the Stark Infra API by its id
     * <p>
     * Parameters (required):
     * @param id [string]: object unique id. ex: "5981626624917504"
     * <p>
     * Parameters (optional):
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return StrBacenPaymentRequest object with updated attributes
     * @throws Exception error in the request
     */
    public static StrBacenPaymentRequest get(String id, User user) throws Exception {
        return Rest.getId(data, id, user);
    }

    public static Generator<StrBacenPaymentRequest> query(Map<String, Object> params) throws Exception {
        return StrBacenPaymentRequest.query(params, null);
    }

    /**
     * Retrieve StrBacenPaymentRequests
     * <p>
     * Receive a generator of StrBacenPaymentRequest objects previously received in the Stark Infra API.
     * An empty or short iteration does not prove that an entity does not exist, because the Core ends a query
     * silently on a network failure or a timeout. Look entities up with page, following the cursor.
     * <p>
     * Parameters (optional):
     * @param params [Map of string to object, default null]: map of parameters for the query
     * limit [Integer, default null]: maximum number of objects to be retrieved. It must be an Integer, since a Long fails with a ClassCastException when the iteration starts. Unlimited if null. ex: 35
     * after [string, default null]: filter for objects created after this date. ex: "2022-01-01"
     * before [string, default null]: filter for objects created before this date. ex: "2022-01-02"
     * status [list of strings, default null]: filter for status of retrieved objects. Options: "created", "canceled"
     * ids [list of strings, default null]: list of ids to filter retrieved objects. Max = 100. ex: ["5981626624917504", "5718398139318272"]
     * endToEndIds [list of strings, default null]: SLB control numbers to filter retrieved objects. Max = 100. ex: ["SLB20220101000000007"]
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return generator of StrBacenPaymentRequest objects with updated attributes
     * @throws Exception error in the request
     */
    public static Generator<StrBacenPaymentRequest> query(Map<String, Object> params, User user) throws Exception {
        return Rest.getStream(data, params, user);
    }

    public final static class Page {
        public List<StrBacenPaymentRequest> requests;
        public String cursor;

        public Page(List<StrBacenPaymentRequest> requests, String cursor) {
            this.requests = requests;
            this.cursor = cursor;
        }
    }

    public static Page page(Map<String, Object> params) throws Exception {
        return page(params, null);
    }

    /**
     * Retrieve paged StrBacenPaymentRequests
     * <p>
     * Receive a list of up to 100 StrBacenPaymentRequest objects previously received in the Stark Infra API and the cursor to the next page.
     * Use this function instead of query if you want to manually page your requests. Unlike query, it throws on a network failure or a timeout.
     * A response without the cursor key makes the Core throw a NullPointerException, which is also an unknown outcome on the lookup path.
     * <p>
     * Parameters (optional):
     * @param params [Map of string to object, default null]: map of parameters for the query
     * cursor [string, default null]: cursor returned on the previous page function call
     * limit [Integer, default 100]: maximum number of objects to be retrieved. Max = 100. ex: 35
     * after [string, default null]: filter for objects created after this date. ex: "2022-01-01"
     * before [string, default null]: filter for objects created before this date. ex: "2022-01-02"
     * status [list of strings, default null]: filter for status of retrieved objects. Options: "created", "canceled"
     * ids [list of strings, default null]: list of ids to filter retrieved objects. Max = 100. ex: ["5981626624917504", "5718398139318272"]
     * endToEndIds [list of strings, default null]: SLB control numbers to filter retrieved objects. Max = 100. ex: ["SLB20220101000000007"]
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return StrBacenPaymentRequest.Page with the list of StrBacenPaymentRequest objects and the cursor to retrieve the next page
     * @throws Exception error in the request
     */
    public static Page page(Map<String, Object> params, User user) throws Exception {
        com.starkcore.utils.Page page = Rest.getPage(data, params, user);
        List<StrBacenPaymentRequest> requests = new ArrayList<>();
        for (SubResource request: page.entities) {
            requests.add((StrBacenPaymentRequest) request);
        }
        return new Page(requests, page.cursor);
    }

    /**
     * StrBacenPaymentRequest.Log object
     * <p>
     * Every time a StrBacenPaymentRequest entity is modified, a corresponding StrBacenPaymentRequest.Log
     * is generated for the entity. This log is never generated by the user.
     * Each log carries its type, the full snapshot of the Bacen payment request at that moment and any errors reported for this event.
     * <p>
     * Attributes (return-only):
     * id [string]: unique id returned when the log is created. ex: "5718398139318272"
     * created [string]: creation datetime for the log. ex: "2022-01-01T00:00:02.000000+00:00"
     * type [string]: type of the StrBacenPaymentRequest event which triggered the log creation. Options: "created", "canceled"
     * errors [list of ErrorElement]: errors reported for this event, each with code and message. Compare the code, never the message. A log whose errors list has an element that is not an object with a code and a message cannot be decoded, and its get or page throws
     * request [StrBacenPaymentRequest]: StrBacenPaymentRequest entity to which the log refers to
     */
    public final static class Log extends Resource {
        static ClassData data = new ClassData(Log.class, "StrBacenPaymentRequestLog");

        public String created;
        public String type;
        public List<ErrorElement> errors;
        public StrBacenPaymentRequest request;

        public Log(String created, String type, List<ErrorElement> errors, StrBacenPaymentRequest request, String id) {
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
         * Retrieve a specific StrBacenPaymentRequest.Log
         * <p>
         * Receive a single StrBacenPaymentRequest.Log object previously created in the Stark Infra API by its id
         * <p>
         * Parameters (required):
         * @param id [string]: object unique id. ex: "5718398139318272"
         * <p>
         * Parameters (optional):
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
         * <p>
         * Return:
         * @return StrBacenPaymentRequest.Log object with updated attributes
         * @throws Exception error in the request
         */
        public static Log get(String id, User user) throws Exception {
            return Rest.getId(data, id, user);
        }

        public static Generator<Log> query(Map<String, Object> params) throws Exception {
            return Log.query(params, null);
        }

        /**
         * Retrieve StrBacenPaymentRequest.Logs
         * <p>
         * Receive a generator of StrBacenPaymentRequest.Log objects previously created in the Stark Infra API.
         * An empty or short iteration does not prove that a log does not exist, because the Core ends a query
         * silently on a network failure or a timeout. Look logs up with page, following the cursor.
         * <p>
         * Parameters (optional):
         * @param params [Map of string to object, default null]: map of parameters for the query
         * limit [Integer, default null]: maximum number of objects to be retrieved. It must be an Integer, since a Long fails with a ClassCastException when the iteration starts. Unlimited if null. ex: 35
         * after [string, default null]: filter for objects created after this date. ex: "2022-01-01"
         * before [string, default null]: filter for objects created before this date. ex: "2022-01-02"
         * types [list of strings, default null]: filter retrieved objects by types. Options: "created", "canceled"
         * requestIds [list of strings, default null]: list of StrBacenPaymentRequest ids to filter retrieved objects. Max = 100. ex: ["5981626624917504", "5718398139318272"]
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
         * <p>
         * Return:
         * @return generator of StrBacenPaymentRequest.Log objects with updated attributes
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
         * Retrieve paged StrBacenPaymentRequest.Logs
         * <p>
         * Receive a list of up to 100 StrBacenPaymentRequest.Log objects previously created in the Stark Infra API and the cursor to the next page.
         * Use this function instead of query if you want to manually page your logs. Unlike query, it throws on a network failure or a timeout.
         * A response without the cursor key makes the Core throw a NullPointerException, which is also an unknown outcome on the lookup path.
         * <p>
         * Parameters (optional):
         * @param params [Map of string to object, default null]: map of parameters for the query
         * cursor [string, default null]: cursor returned on the previous page function call
         * limit [Integer, default 100]: maximum number of objects to be retrieved. Max = 100. ex: 35
         * after [string, default null]: filter for objects created after this date. ex: "2022-01-01"
         * before [string, default null]: filter for objects created before this date. ex: "2022-01-02"
         * types [list of strings, default null]: filter retrieved objects by types. Options: "created", "canceled"
         * requestIds [list of strings, default null]: list of StrBacenPaymentRequest ids to filter retrieved objects. Max = 100. ex: ["5981626624917504", "5718398139318272"]
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
         * <p>
         * Return:
         * @return StrBacenPaymentRequest.Log.Page with the list of StrBacenPaymentRequest.Log objects and the cursor to retrieve the next page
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
