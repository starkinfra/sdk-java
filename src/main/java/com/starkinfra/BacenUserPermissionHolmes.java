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
 * BacenUserPermissionHolmes object
 * <p>
 * A BacenUserPermissionHolmes queries the permissions a tax id holds at the BCB.
 * It is created with status "created" and resolved asynchronously; the answer lands in status, result and permissions.
 * <p>
 * When you initialize a BacenUserPermissionHolmes, the entity will not be automatically
 * created in the Stark Infra API. The 'create' function sends the objects
 * to the Stark Infra API and returns the list of created objects.
 * <p>
 * Parameters (required):
 * taxId [string]: CPF or CNPJ to be queried. ex: "012.345.678-90"
 * <p>
 * Parameters (optional):
 * tags [list of strings, default null]: list of strings for reference when searching for BacenUserPermissionHolmes. ex: ["onboarding-check-0001"]
 * <p>
 * Attributes (return-only):
 * id [string]: unique id of the permission query. ex: "5203062548709376"
 * bankCode [string]: ISPB of your institution. ex: "20018183"
 * status [string]: current status of the query. Options: "created", "solving", "solved", "failed"
 * result [string]: whether the BCB found the tax id. Options: "found", "notFound". Empty until the query is solved.
 * permissions [list of Maps of string to object]: permissions returned by the BCB, kept exactly as the API sends them. Each item has a "type" ("account", "representative") and a "result" ("allowed", "notAllowed"). ex: [{"type": "account", "result": "allowed"}]
 * created [string]: creation datetime for the BacenUserPermissionHolmes. ex: "2022-01-01T00:00:00.000000+00:00"
 * updated [string]: latest update datetime for the BacenUserPermissionHolmes. ex: "2022-01-01T00:00:02.000000+00:00"
 */
public final class BacenUserPermissionHolmes extends Resource {

    static ClassData data = new ClassData(BacenUserPermissionHolmes.class, "BacenUserPermissionHolmes");

    public String taxId;
    public String[] tags;
    public String bankCode;
    public String status;
    public String result;
    public List<Map<String, Object>> permissions;
    public String created;
    public String updated;

    public static Generator<BacenUserPermissionHolmes> query(User user) throws Exception {
        return BacenUserPermissionHolmes.query(new HashMap<>(), user);
    }

    public static Generator<BacenUserPermissionHolmes> query() throws Exception {
        return BacenUserPermissionHolmes.query(new HashMap<>(), null);
    }

    public static Page page(User user) throws Exception {
        return page(new HashMap<>(), user);
    }

    public static Page page() throws Exception {
        return page(new HashMap<>(), null);
    }

    public static BacenUserPermissionHolmes get(String id) throws Exception {
        return BacenUserPermissionHolmes.get(id, null);
    }

    public static List<BacenUserPermissionHolmes> create(List<?> holmes) throws Exception {
        return BacenUserPermissionHolmes.create(holmes, null);
    }

    /**
     * BacenUserPermissionHolmes object
     * <p>
     * Parameters (required):
     * @param taxId [string]: CPF or CNPJ to be queried. ex: "012.345.678-90"
     * <p>
     * Parameters (optional):
     * @param tags [list of strings, default null]: list of strings for reference when searching for BacenUserPermissionHolmes. ex: ["onboarding-check-0001"]
     * <p>
     * Attributes (return-only):
     * @param id [string]: unique id of the permission query. ex: "5203062548709376"
     * @param bankCode [string]: ISPB of your institution. ex: "20018183"
     * @param status [string]: current status of the query. Options: "created", "solving", "solved", "failed"
     * @param result [string]: whether the BCB found the tax id. Options: "found", "notFound". Empty until the query is solved.
     * @param permissions [list of Maps of string to object]: permissions returned by the BCB, kept exactly as the API sends them
     * @param created [string]: creation datetime. ex: "2022-01-01T00:00:00.000000+00:00"
     * @param updated [string]: latest update datetime. ex: "2022-01-01T00:00:02.000000+00:00"
     */
    public BacenUserPermissionHolmes(String taxId, String[] tags, String id, String bankCode, String status,
                                     String result, List<Map<String, Object>> permissions, String created,
                                     String updated
    ) {
        super(id);
        this.taxId = taxId;
        this.tags = tags;
        this.bankCode = bankCode;
        this.status = status;
        this.result = result;
        this.permissions = permissions;
        this.created = created;
        this.updated = updated;
    }

    /**
     * BacenUserPermissionHolmes object from a Map
     * <p>
     * Reads only the input fields listed above. An unknown key is refused with an Exception.
     * @param data [Map]: input fields of the BacenUserPermissionHolmes: taxId and tags
     * @throws Exception if the Map has an unknown key
     */
    public BacenUserPermissionHolmes(Map<String, Object> data) throws Exception {
        super(null);
        HashMap<String, Object> dataCopy = new HashMap<>(data);

        this.taxId = (String) dataCopy.remove("taxId");
        this.tags = (String[]) dataCopy.remove("tags");

        if (!dataCopy.isEmpty()) {
            throw new Exception("Unknown parameters used in constructor: [" + String.join(", ", dataCopy.keySet()) + "]");
        }
    }

    /**
     * Create BacenUserPermissionHolmes
     * <p>
     * Send a list of BacenUserPermissionHolmes objects, or Maps with their input fields, for creation at the Stark Infra API.
     * <p>
     * A refusal is an InputErrors with at least one code in errors. The resource has no externalId, so send a tag unique to each call:
     * after any other failure the queries may have been created, and you find them with page filtered by that tag
     * (never query), following the cursor, before calling again. After an unknown outcome the same tag can match more than one query.
     * See "Handling errors" in the README.
     * <p>
     * Parameters (required):
     * @param holmes [list of BacenUserPermissionHolmes objects or Maps]: list of BacenUserPermissionHolmes objects to be created in the API
     * <p>
     * Parameters (optional):
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return list of BacenUserPermissionHolmes objects with updated attributes
     * @throws Exception error in the request
     */
    @SuppressWarnings("unchecked")
    public static List<BacenUserPermissionHolmes> create(List<?> holmes, User user) throws Exception {
        List<BacenUserPermissionHolmes> holmesList = new ArrayList<>();
        for (Object item : holmes) {
            if (item instanceof Map) {
                holmesList.add(new BacenUserPermissionHolmes((Map<String, Object>) item));
                continue;
            }
            if (item instanceof BacenUserPermissionHolmes) {
                holmesList.add((BacenUserPermissionHolmes) item);
                continue;
            }
            throw new Exception("Unknown type \"" + item.getClass() + "\", use BacenUserPermissionHolmes or HashMap");
        }
        return Rest.post(data, holmesList, user);
    }

    /**
     * Retrieve a specific BacenUserPermissionHolmes
     * <p>
     * Receive a single BacenUserPermissionHolmes object previously created in the Stark Infra API by its id
     * <p>
     * Parameters (required):
     * @param id [string]: object unique id. ex: "5203062548709376"
     * <p>
     * Parameters (optional):
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return BacenUserPermissionHolmes object with updated attributes
     * @throws Exception error in the request
     */
    public static BacenUserPermissionHolmes get(String id, User user) throws Exception {
        return Rest.getId(data, id, user);
    }

    public static Generator<BacenUserPermissionHolmes> query(Map<String, Object> params) throws Exception {
        return BacenUserPermissionHolmes.query(params, null);
    }

    /**
     * Retrieve BacenUserPermissionHolmes
     * <p>
     * Receive a generator of BacenUserPermissionHolmes objects previously created in the Stark Infra API.
     * An empty or short iteration does not prove that an entity does not exist, because the Core ends a query
     * silently on a network failure or a timeout. Look entities up with page, following the cursor.
     * <p>
     * Parameters (optional):
     * @param params [Map of string to object, default null]: map of parameters for the query
     * limit [Integer, default null]: maximum number of objects to be retrieved. It must be an Integer, since a Long fails with a ClassCastException when the iteration starts. Unlimited if null. ex: 35
     * after [string, default null]: filter for objects created after this date. ex: "2022-01-01"
     * before [string, default null]: filter for objects created before this date. ex: "2022-01-02"
     * status [list of strings, default null]: filter for status of retrieved objects. Options: "created", "solving", "solved", "failed"
     * ids [list of strings, default null]: list of ids to filter retrieved objects. Max = 100. ex: ["5203062548709376", "5718398139318272"]
     * tags [list of strings, default null]: tags to filter retrieved objects. ex: ["onboarding-check-0001"]
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return generator of BacenUserPermissionHolmes objects with updated attributes
     * @throws Exception error in the request
     */
    public static Generator<BacenUserPermissionHolmes> query(Map<String, Object> params, User user) throws Exception {
        return Rest.getStream(data, params, user);
    }

    public final static class Page {
        public List<BacenUserPermissionHolmes> holmes;
        public String cursor;

        public Page(List<BacenUserPermissionHolmes> holmes, String cursor) {
            this.holmes = holmes;
            this.cursor = cursor;
        }
    }

    public static Page page(Map<String, Object> params) throws Exception {
        return page(params, null);
    }

    /**
     * Retrieve paged BacenUserPermissionHolmes
     * <p>
     * Receive a list of up to 100 BacenUserPermissionHolmes objects previously created in the Stark Infra API and the cursor to the next page.
     * Use this function instead of query if you want to manually page your queries. Unlike query, it throws on a network failure or a timeout.
     * A response without the cursor key makes the Core throw a NullPointerException, which is also an unknown outcome on the lookup path.
     * <p>
     * Parameters (optional):
     * @param params [Map of string to object, default null]: map of parameters for the query
     * cursor [string, default null]: cursor returned on the previous page function call
     * limit [Integer, default 100]: maximum number of objects to be retrieved. Max = 100. ex: 35
     * after [string, default null]: filter for objects created after this date. ex: "2022-01-01"
     * before [string, default null]: filter for objects created before this date. ex: "2022-01-02"
     * status [list of strings, default null]: filter for status of retrieved objects. Options: "created", "solving", "solved", "failed"
     * ids [list of strings, default null]: list of ids to filter retrieved objects. Max = 100. ex: ["5203062548709376", "5718398139318272"]
     * tags [list of strings, default null]: tags to filter retrieved objects. ex: ["onboarding-check-0001"]
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return BacenUserPermissionHolmes.Page with the list of BacenUserPermissionHolmes objects and the cursor to retrieve the next page
     * @throws Exception error in the request
     */
    public static Page page(Map<String, Object> params, User user) throws Exception {
        com.starkcore.utils.Page page = Rest.getPage(data, params, user);
        List<BacenUserPermissionHolmes> holmes = new ArrayList<>();
        for (SubResource item: page.entities) {
            holmes.add((BacenUserPermissionHolmes) item);
        }
        return new Page(holmes, page.cursor);
    }

    /**
     * BacenUserPermissionHolmes.Log object
     * <p>
     * Every time a BacenUserPermissionHolmes entity is modified, a corresponding BacenUserPermissionHolmes.Log
     * is generated for the entity. This log is never generated by the user.
     * Each log carries its type, the full snapshot of the permission query at that moment and any errors reported for this event.
     * <p>
     * Attributes (return-only):
     * id [string]: unique id returned when the log is created. ex: "5718398139318272"
     * created [string]: creation datetime for the log. ex: "2022-01-01T00:00:02.000000+00:00"
     * type [string]: type of the BacenUserPermissionHolmes event which triggered the log creation. Options: "created", "solving", "solved", "failed"
     * errors [list of ErrorElement]: errors reported for this event, each with code and message. Compare the code, never the message. A log whose errors list has an element that is not an object with a code and a message cannot be decoded, and its get or page throws
     * holmes [BacenUserPermissionHolmes]: BacenUserPermissionHolmes entity to which the log refers to
     */
    public final static class Log extends Resource {
        static ClassData data = new ClassData(Log.class, "BacenUserPermissionHolmesLog");

        public String created;
        public String type;
        public List<ErrorElement> errors;
        public BacenUserPermissionHolmes holmes;

        public Log(String created, String type, List<ErrorElement> errors, BacenUserPermissionHolmes holmes, String id) {
            super(id);
            this.created = created;
            this.type = type;
            this.errors = errors;
            this.holmes = holmes;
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
         * Retrieve a specific BacenUserPermissionHolmes.Log
         * <p>
         * Receive a single BacenUserPermissionHolmes.Log object previously created by the Stark Infra API by its id
         * <p>
         * Parameters (required):
         * @param id [string]: object unique id. ex: "5718398139318272"
         * <p>
         * Parameters (optional):
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
         * <p>
         * Return:
         * @return BacenUserPermissionHolmes.Log object with updated attributes
         * @throws Exception error in the request
         */
        public static Log get(String id, User user) throws Exception {
            return Rest.getId(data, id, user);
        }

        public static Generator<Log> query(Map<String, Object> params) throws Exception {
            return Log.query(params, null);
        }

        /**
         * Retrieve BacenUserPermissionHolmes.Logs
         * <p>
         * Receive a generator of BacenUserPermissionHolmes.Log objects previously created in the Stark Infra API.
         * An empty or short iteration does not prove that a log does not exist, because the Core ends a query
         * silently on a network failure or a timeout. Look logs up with page, following the cursor.
         * <p>
         * Parameters (optional):
         * @param params [Map of string to object, default null]: map of parameters for the query
         * limit [Integer, default null]: maximum number of objects to be retrieved. It must be an Integer, since a Long fails with a ClassCastException when the iteration starts. Unlimited if null. ex: 35
         * after [string, default null]: filter for objects created after this date. ex: "2022-01-01"
         * before [string, default null]: filter for objects created before this date. ex: "2022-01-02"
         * types [list of strings, default null]: filter retrieved objects by types. Options: "created", "solving", "solved", "failed"
         * holmesIds [list of strings, default null]: list of BacenUserPermissionHolmes ids to filter retrieved objects. Max = 100. ex: ["5203062548709376"]
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
         * <p>
         * Return:
         * @return generator of BacenUserPermissionHolmes.Log objects with updated attributes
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
         * Retrieve paged BacenUserPermissionHolmes.Logs
         * <p>
         * Receive a list of up to 100 BacenUserPermissionHolmes.Log objects previously created in the Stark Infra API and the cursor to the next page.
         * Use this function instead of query if you want to manually page your logs. Unlike query, it throws on a network failure or a timeout.
         * A response without the cursor key makes the Core throw a NullPointerException, which is also an unknown outcome on the lookup path.
         * <p>
         * Parameters (optional):
         * @param params [Map of string to object, default null]: map of parameters for the query
         * cursor [string, default null]: cursor returned on the previous page function call
         * limit [Integer, default 100]: maximum number of objects to be retrieved. Max = 100. ex: 35
         * after [string, default null]: filter for objects created after this date. ex: "2022-01-01"
         * before [string, default null]: filter for objects created before this date. ex: "2022-01-02"
         * types [list of strings, default null]: filter retrieved objects by types. Options: "created", "solving", "solved", "failed"
         * holmesIds [list of strings, default null]: list of BacenUserPermissionHolmes ids to filter retrieved objects. Max = 100. ex: ["5203062548709376"]
         * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
         * <p>
         * Return:
         * @return BacenUserPermissionHolmes.Log.Page with the list of BacenUserPermissionHolmes.Log objects and the cursor to retrieve the next page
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
