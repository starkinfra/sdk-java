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
 * StrInternalRequestScheduler object
 * <p>
 * An STR Internal Request Scheduler registers at the BCB an automatic movement of funds between your own treasury accounts.
 * Each institution holds a single scheduler: the API rejects the creation if one already exists, or while another is still being registered.
 * The scheduler is created with status "created" and changes only reflect on the stored object once the BCB confirms them; follow the transition through the logs.
 * <p>
 * When you initialize a StrInternalRequestScheduler, the entity will not be automatically
 * created in the Stark Infra API. The 'create' function sends the object
 * to the Stark Infra API and returns the created object.
 * <p>
 * For each account (settlement and electronic), the percentage and the amount are mutually exclusive, and at least one of the four parameters must be sent.
 * The SDK does not check either rule: the API does. Percentages are sent as strings and amounts in cents as integers, exactly as you pass them.
 * On the returned object, the side that is not used comes back as "" (percentage) or 0 (amount).
 * The API refuses to get a scheduler while it is "created" (not yet confirmed by the BCB) or while an update is pending.
 * Follow it through query, page and the logs meanwhile.
 * <p>
 * Parameters (optional):
 * settlementPercentage [string, default null]: percentage of the settlement account balance to move, as a string between "0" and "100". Mutually exclusive with settlementAmount. ex: "80"
 * settlementAmount [Long, default null]: amount in cents to move from the settlement account. Mutually exclusive with settlementPercentage. ex: 1000000 (= R$ 10000.00)
 * electronicPercentage [string, default null]: percentage of the electronic account balance to move, as a string between "0" and "100". Mutually exclusive with electronicAmount. ex: "50"
 * electronicAmount [Long, default null]: amount in cents to move from the electronic account. Mutually exclusive with electronicPercentage. ex: 1000000 (= R$ 10000.00)
 * <p>
 * Attributes (return-only):
 * id [string]: unique id of the scheduler. ex: "5629499534213120"
 * bankCode [string]: ISPB of your institution. ex: "20018183"
 * status [string]: current status of the scheduler. Options: "created", "active", "failed"
 * created [string]: creation datetime for the StrInternalRequestScheduler. ex: "2022-01-01T00:00:00.000000+00:00"
 * updated [string]: latest update datetime for the StrInternalRequestScheduler. ex: "2022-01-01T00:00:02.000000+00:00"
 */
public final class StrInternalRequestScheduler extends Resource {

    static ClassData data = new ClassData(StrInternalRequestScheduler.class, "StrInternalRequestScheduler");

    public String settlementPercentage;
    public Long settlementAmount;
    public String electronicPercentage;
    public Long electronicAmount;
    public String bankCode;
    public String status;
    public String created;
    public String updated;

    public static StrInternalRequestScheduler create(StrInternalRequestScheduler scheduler) throws Exception {
        return StrInternalRequestScheduler.create(scheduler, null);
    }

    public static StrInternalRequestScheduler get(String id) throws Exception {
        return StrInternalRequestScheduler.get(id, null);
    }

    public static Generator<StrInternalRequestScheduler> query(User user) throws Exception {
        return StrInternalRequestScheduler.query(new HashMap<>(), user);
    }

    public static Generator<StrInternalRequestScheduler> query() throws Exception {
        return StrInternalRequestScheduler.query(new HashMap<>(), null);
    }

    public static Page page(User user) throws Exception {
        return page(new HashMap<>(), user);
    }

    public static Page page() throws Exception {
        return page(new HashMap<>(), null);
    }

    public static StrInternalRequestScheduler update(String id, Map<String, Object> patchData) throws Exception {
        return StrInternalRequestScheduler.update(id, patchData, null);
    }

    /**
     * StrInternalRequestScheduler object
     * <p>
     * Parameters (optional):
     * @param settlementPercentage [string, default null]: percentage of the settlement account balance to move, as a string between "0" and "100". ex: "80"
     * @param settlementAmount [Long, default null]: amount in cents to move from the settlement account. ex: 1000000
     * @param electronicPercentage [string, default null]: percentage of the electronic account balance to move, as a string between "0" and "100". ex: "50"
     * @param electronicAmount [Long, default null]: amount in cents to move from the electronic account. ex: 1000000
     * <p>
     * Attributes (return-only):
     * @param id [string]: unique id of the scheduler. ex: "5629499534213120"
     * @param bankCode [string]: ISPB of your institution. ex: "20018183"
     * @param status [string]: current status of the scheduler. Options: "created", "active", "failed"
     * @param created [string]: creation datetime. ex: "2022-01-01T00:00:00.000000+00:00"
     * @param updated [string]: latest update datetime. ex: "2022-01-01T00:00:02.000000+00:00"
     */
    public StrInternalRequestScheduler(String settlementPercentage, Long settlementAmount, String electronicPercentage,
                                       Long electronicAmount, String id, String bankCode, String status,
                                       String created, String updated
    ) {
        super(id);
        this.settlementPercentage = settlementPercentage;
        this.settlementAmount = settlementAmount;
        this.electronicPercentage = electronicPercentage;
        this.electronicAmount = electronicAmount;
        this.bankCode = bankCode;
        this.status = status;
        this.created = created;
        this.updated = updated;
    }

    /**
     * StrInternalRequestScheduler object from a Map
     * <p>
     * Reads only the input fields listed above. An unknown key is refused with an Exception. An amount accepts
     * a Long or an Integer; any other type, such as a Double, fails with a ClassCastException instead of being truncated.
     * @param data [Map]: input fields of the StrInternalRequestScheduler
     * @throws Exception if the Map has an unknown key
     */
    public StrInternalRequestScheduler(Map<String, Object> data) throws Exception {
        super(null);
        HashMap<String, Object> dataCopy = new HashMap<>(data);

        this.settlementPercentage = (String) dataCopy.remove("settlementPercentage");
        Object settlementAmountRaw = dataCopy.remove("settlementAmount");
        this.settlementAmount = settlementAmountRaw == null ? null : settlementAmountRaw instanceof Integer ? Long.valueOf(((Integer) settlementAmountRaw).longValue()) : (Long) settlementAmountRaw;
        this.electronicPercentage = (String) dataCopy.remove("electronicPercentage");
        Object electronicAmountRaw = dataCopy.remove("electronicAmount");
        this.electronicAmount = electronicAmountRaw == null ? null : electronicAmountRaw instanceof Integer ? Long.valueOf(((Integer) electronicAmountRaw).longValue()) : (Long) electronicAmountRaw;

        if (!dataCopy.isEmpty()) {
            throw new Exception("Unknown parameters used in constructor: [" + String.join(", ", dataCopy.keySet()) + "]");
        }
    }

    /**
     * Create a StrInternalRequestScheduler
     * <p>
     * Register at the BCB an automatic movement of funds between your treasury accounts.
     * Each institution holds a single scheduler: the API rejects the call if one already exists or is still being registered.
     * Once it exists, use update to change it.
     * <p>
     * A refusal is an InputErrors with at least one code in errors. After any other failure the scheduler may have been created:
     * the resource has no externalId, so look the schedulers up with page, following the cursor, before creating another one.
     * A refusal because one already exists or is being registered can mean the first attempt was accepted: look it up with page before trying again.
     * See "Handling errors" in the README.
     * <p>
     * Parameters (required):
     * @param scheduler [StrInternalRequestScheduler object]: StrInternalRequestScheduler object to be created in the API
     * <p>
     * Parameters (optional):
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return StrInternalRequestScheduler object with updated attributes
     * @throws Exception error in the request
     */
    public static StrInternalRequestScheduler create(StrInternalRequestScheduler scheduler, User user) throws Exception {
        return Rest.postSingle(data, scheduler, user);
    }

    /**
     * Retrieve a specific StrInternalRequestScheduler
     * <p>
     * Receive a single StrInternalRequestScheduler object previously created in the Stark Infra API by its id.
     * The API refuses the request while the scheduler is "created" or an update is pending.
     * <p>
     * Parameters (required):
     * @param id [string]: object unique id. ex: "5629499534213120"
     * <p>
     * Parameters (optional):
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return StrInternalRequestScheduler object with updated attributes
     * @throws Exception error in the request
     */
    public static StrInternalRequestScheduler get(String id, User user) throws Exception {
        return Rest.getId(data, id, user);
    }

    public static Generator<StrInternalRequestScheduler> query(Map<String, Object> params) throws Exception {
        return StrInternalRequestScheduler.query(params, null);
    }

    /**
     * Retrieve StrInternalRequestSchedulers
     * <p>
     * Receive a generator of StrInternalRequestScheduler objects previously created in the Stark Infra API.
     * An empty or short iteration does not prove that an entity does not exist, because the Core ends a query
     * silently on a network failure or a timeout. Look entities up with page, following the cursor.
     * <p>
     * Parameters (optional):
     * @param params [Map of string to object, default null]: map of parameters for the query
     * limit [Integer, default null]: maximum number of objects to be retrieved. It must be an Integer, since a Long fails with a ClassCastException when the iteration starts. Unlimited if null. ex: 35
     * after [string, default null]: filter for objects created after this date. ex: "2022-01-01"
     * before [string, default null]: filter for objects created before this date. ex: "2022-01-02"
     * status [list of strings, default null]: filter for status of retrieved objects. Options: "created", "active", "failed"
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return generator of StrInternalRequestScheduler objects with updated attributes
     * @throws Exception error in the request
     */
    public static Generator<StrInternalRequestScheduler> query(Map<String, Object> params, User user) throws Exception {
        return Rest.getStream(data, params, user);
    }

    public final static class Page {
        public List<StrInternalRequestScheduler> schedulers;
        public String cursor;

        public Page(List<StrInternalRequestScheduler> schedulers, String cursor) {
            this.schedulers = schedulers;
            this.cursor = cursor;
        }
    }

    public static Page page(Map<String, Object> params) throws Exception {
        return page(params, null);
    }

    /**
     * Retrieve paged StrInternalRequestSchedulers
     * <p>
     * Receive a list of up to 100 StrInternalRequestScheduler objects previously created in the Stark Infra API and the cursor to the next page.
     * Use this function instead of query if you want to manually page your schedulers. Unlike query, it throws on a network failure or a timeout.
     * A response without the cursor key makes the Core throw a NullPointerException, which is also an unknown outcome on the lookup path.
     * <p>
     * Parameters (optional):
     * @param params [Map of string to object, default null]: map of parameters for the query
     * cursor [string, default null]: cursor returned on the previous page function call
     * limit [Integer, default 100]: maximum number of objects to be retrieved. Max = 100. ex: 35
     * after [string, default null]: filter for objects created after this date. ex: "2022-01-01"
     * before [string, default null]: filter for objects created before this date. ex: "2022-01-02"
     * status [list of strings, default null]: filter for status of retrieved objects. Options: "created", "active", "failed"
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return StrInternalRequestScheduler.Page with the list of StrInternalRequestScheduler objects and the cursor to retrieve the next page
     * @throws Exception error in the request
     */
    public static Page page(Map<String, Object> params, User user) throws Exception {
        com.starkcore.utils.Page page = Rest.getPage(data, params, user);
        List<StrInternalRequestScheduler> schedulers = new ArrayList<>();
        for (SubResource scheduler: page.entities) {
            schedulers.add((StrInternalRequestScheduler) scheduler);
        }
        return new Page(schedulers, page.cursor);
    }

    /**
     * Update a StrInternalRequestScheduler
     * <p>
     * The update replaces the whole configuration: send every field you want to keep, because any field you omit is removed from the scheduler.
     * The patchData is sent as received. The Core drops the keys whose value is null, so null does not clear a field;
     * an empty string and 0 are sent as they are. A scheduler read from the API returns the unused side as "" and 0: send only the value in use for each account, never both.
     * Calling update with an empty Map sends an empty body: by the documented rule it would remove the configuration of both accounts, but how the API handles it is not confirmed yet, so always send the configuration you want to keep.
     * The change is queued to the BCB and takes effect only once the BCB confirms it; follow it through the logs.
     * For each account, the percentage and the amount are mutually exclusive, as on creation. The SDK does not check the rule: the API does.
     * The API refuses the update while the scheduler is "created" (not yet confirmed by the BCB) and while a previous update is still pending.
     * <p>
     * A refusal is an InputErrors with at least one code in errors; a refusal because an update is pending can mean your earlier call was accepted.
     * After any other failure the update may have been queued, and there is no externalId:
     * before calling again, look with StrInternalRequestScheduler.Log.page (filtered by the id of the scheduler, following the cursor)
     * for an "updating" log created after your call. An older "updating" log does not confirm your call.
     * See "Handling errors" in the README.
     * <p>
     * Parameters (required):
     * @param id [string]: object unique id. ex: "5629499534213120"
     * @param patchData [Map of string to object]: map of the fields to update
     * settlementPercentage [string, default null]: percentage of the settlement account balance to move, as a string between "0" and "100". Mutually exclusive with settlementAmount. ex: "80"
     * settlementAmount [Long, default null]: amount in cents to move from the settlement account. Mutually exclusive with settlementPercentage. ex: 1000000 (= R$ 10000.00)
     * electronicPercentage [string, default null]: percentage of the electronic account balance to move, as a string between "0" and "100". Mutually exclusive with electronicAmount. ex: "50"
     * electronicAmount [Long, default null]: amount in cents to move from the electronic account. Mutually exclusive with electronicPercentage. ex: 1000000 (= R$ 10000.00)
     * <p>
     * Parameters (optional):
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return StrInternalRequestScheduler object with updated attributes
     * @throws Exception error in the request
     */
    public static StrInternalRequestScheduler update(String id, Map<String, Object> patchData, User user) throws Exception {
        return Rest.patch(data, id, patchData, user);
    }

    /**
     * StrInternalRequestScheduler.Log object
     * <p>
     * Every time a StrInternalRequestScheduler entity is modified, a corresponding StrInternalRequestScheduler.Log
     * is generated for the entity. This log is never generated by the user.
     * Each log carries its type, the full snapshot of the scheduler at that moment and any errors reported for this event.
     * <p>
     * Attributes (return-only):
     * id [string]: unique id returned when the log is created. ex: "5718398139318272"
     * created [string]: creation datetime for the log. ex: "2022-01-01T00:00:02.000000+00:00"
     * type [string]: type of the StrInternalRequestScheduler event which triggered the log creation. Options: "created", "sent", "active", "updating", "updated", "failed"
     * errors [list of ErrorElement]: errors reported for this event, each with code and message. Compare the code, never the message. A log whose errors list has an element that is not an object with a code and a message cannot be decoded, and its get or page throws
     * scheduler [StrInternalRequestScheduler]: StrInternalRequestScheduler entity to which the log refers to
     */
    public final static class Log extends Resource {
        static ClassData data = new ClassData(Log.class, "StrInternalRequestSchedulerLog");

        public String created;
        public String type;
        public List<ErrorElement> errors;
        public StrInternalRequestScheduler scheduler;

        public Log(String created, String type, List<ErrorElement> errors, StrInternalRequestScheduler scheduler, String id) {
            super(id);
            this.created = created;
            this.type = type;
            this.errors = errors;
            this.scheduler = scheduler;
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
         * Retrieve a specific StrInternalRequestScheduler.Log
         * <p>
         * Receive a single StrInternalRequestScheduler.Log object previously created by the Stark Infra API by its id
         * <p>
         * Parameters (required):
         * @param id [string]: object unique id. ex: "5718398139318272"
         * <p>
         * Parameters (optional):
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
         * <p>
         * Return:
         * @return StrInternalRequestScheduler.Log object with updated attributes
         * @throws Exception error in the request
         */
        public static Log get(String id, User user) throws Exception {
            return Rest.getId(data, id, user);
        }

        public static Generator<Log> query(Map<String, Object> params) throws Exception {
            return Log.query(params, null);
        }

        /**
         * Retrieve StrInternalRequestScheduler.Logs
         * <p>
         * Receive a generator of StrInternalRequestScheduler.Log objects previously created in the Stark Infra API.
         * An empty or short iteration does not prove that a log does not exist, because the Core ends a query
         * silently on a network failure or a timeout. Look logs up with page, following the cursor.
         * <p>
         * Parameters (optional):
         * @param params [Map of string to object, default null]: map of parameters for the query
         * limit [Integer, default null]: maximum number of objects to be retrieved. It must be an Integer, since a Long fails with a ClassCastException when the iteration starts. Unlimited if null. ex: 35
         * after [string, default null]: filter for objects created after this date. ex: "2022-01-01"
         * before [string, default null]: filter for objects created before this date. ex: "2022-01-02"
         * types [list of strings, default null]: filter retrieved objects by types. Options: "created", "sent", "active", "updating", "updated", "failed"
         * schedulerIds [list of strings, default null]: list of StrInternalRequestScheduler ids to filter retrieved objects. Max = 100. ex: ["5629499534213120"]
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
         * <p>
         * Return:
         * @return generator of StrInternalRequestScheduler.Log objects with updated attributes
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
         * Retrieve paged StrInternalRequestScheduler.Logs
         * <p>
         * Receive a list of up to 100 StrInternalRequestScheduler.Log objects previously created in the Stark Infra API and the cursor to the next page.
         * Use this function instead of query if you want to manually page your logs. Unlike query, it throws on a network failure or a timeout.
         * A response without the cursor key makes the Core throw a NullPointerException, which is also an unknown outcome on the lookup path.
         * <p>
         * Parameters (optional):
         * @param params [Map of string to object, default null]: map of parameters for the query
         * cursor [string, default null]: cursor returned on the previous page function call
         * limit [Integer, default 100]: maximum number of objects to be retrieved. Max = 100. ex: 35
         * after [string, default null]: filter for objects created after this date. ex: "2022-01-01"
         * before [string, default null]: filter for objects created before this date. ex: "2022-01-02"
         * types [list of strings, default null]: filter retrieved objects by types. Options: "created", "sent", "active", "updating", "updated", "failed"
         * schedulerIds [list of strings, default null]: list of StrInternalRequestScheduler ids to filter retrieved objects. Max = 100. ex: ["5629499534213120"]
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
         * <p>
         * Return:
         * @return StrInternalRequestScheduler.Log.Page with the list of StrInternalRequestScheduler.Log objects and the cursor to retrieve the next page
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
