package com.starkinfra;

import com.starkinfra.utils.Rest;
import com.starkinfra.utils.Resource;
import com.starkinfra.utils.Generator;
import com.starkcore.utils.SubResource;

import java.util.Map;
import java.util.List;
import java.util.HashMap;
import java.util.ArrayList;


/**
 * StrNotification object
 * <p>
 * An STR Notification is an operational event STR publishes to your institution: session opening and closing,
 * published balances, time grid updates, participant updates and general communications.
 * It is created by STR, so the resource is read only.
 * <p>
 * Attributes (return-only):
 * id [string]: unique id of the notification. ex: "4644337115725824"
 * bankCode [string]: ISPB of your institution. ex: "20018183"
 * type [string]: type of the event. Options: "strOpen", "strClose", "strBalance", "gridUpdate", "participantUpdate", "generalCommunication"
 * description [string]: description of the event. ex: "STR session opened"
 * metadata [HashMap of string to object]: event-specific data, such as the published balance on strBalance notifications. A number inside it arrives as a Double, since Gson reads every JSON number of an untyped map that way
 * referenceDate [string]: movement date the event refers to. ex: "2022-01-01"
 * created [string]: creation datetime for the StrNotification. ex: "2022-01-01T00:00:00.000000+00:00"
 * updated [string]: latest update datetime for the StrNotification. ex: "2022-01-01T00:00:00.000000+00:00"
 */
public final class StrNotification extends Resource {

    static ClassData data = new ClassData(StrNotification.class, "StrNotification");

    public String bankCode;
    public String type;
    public String description;
    public HashMap<String, Object> metadata;
    public String referenceDate;
    public String created;
    public String updated;

    public static StrNotification get(String id) throws Exception {
        return StrNotification.get(id, null);
    }

    public static Generator<StrNotification> query(User user) throws Exception {
        return StrNotification.query(new HashMap<>(), user);
    }

    public static Generator<StrNotification> query() throws Exception {
        return StrNotification.query(new HashMap<>(), null);
    }

    public static Page page(User user) throws Exception {
        return page(new HashMap<>(), user);
    }

    public static Page page() throws Exception {
        return page(new HashMap<>(), null);
    }

    /**
     * StrNotification object
     * <p>
     * Attributes (return-only):
     * @param id [string]: unique id of the notification. ex: "4644337115725824"
     * @param bankCode [string]: ISPB of your institution. ex: "20018183"
     * @param type [string]: type of the event. Options: "strOpen", "strClose", "strBalance", "gridUpdate", "participantUpdate", "generalCommunication"
     * @param description [string]: description of the event. ex: "STR session opened"
     * @param metadata [HashMap of string to object]: event-specific data, such as the published balance on strBalance notifications. A number inside it arrives as a Double
     * @param referenceDate [string]: movement date the event refers to. ex: "2022-01-01"
     * @param created [string]: creation datetime for the StrNotification. ex: "2022-01-01T00:00:00.000000+00:00"
     * @param updated [string]: latest update datetime for the StrNotification. ex: "2022-01-01T00:00:00.000000+00:00"
     */
    public StrNotification(String bankCode, String type, String description, HashMap<String, Object> metadata,
                           String referenceDate, String created, String updated, String id
    ) {
        super(id);
        this.bankCode = bankCode;
        this.type = type;
        this.description = description;
        this.metadata = metadata;
        this.referenceDate = referenceDate;
        this.created = created;
        this.updated = updated;
    }

    /**
     * Retrieve a specific StrNotification
     * <p>
     * Receive a single StrNotification object previously received in the Stark Infra API by its id
     * <p>
     * Parameters (required):
     * @param id [string]: object unique id. ex: "4644337115725824"
     * <p>
     * Parameters (optional):
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return StrNotification object with updated attributes
     * @throws Exception error in the request
     */
    public static StrNotification get(String id, User user) throws Exception {
        return Rest.getId(data, id, user);
    }

    public static Generator<StrNotification> query(Map<String, Object> params) throws Exception {
        return StrNotification.query(params, null);
    }

    /**
     * Retrieve StrNotifications
     * <p>
     * Receive a generator of StrNotification objects previously received in the Stark Infra API.
     * An empty or short iteration does not prove that an entity does not exist, because the Core ends a query
     * silently on a network failure or a timeout. Look entities up with page, following the cursor.
     * <p>
     * Parameters (optional):
     * @param params [Map of string to object, default null]: map of parameters for the query
     * limit [Integer, default null]: maximum number of objects to be retrieved. It must be an Integer, since a Long fails with a ClassCastException when the iteration starts. Unlimited if null. ex: 35
     * after [string, default null]: filter for objects created after this date. ex: "2022-01-01"
     * before [string, default null]: filter for objects created before this date. ex: "2022-01-02"
     * ids [list of strings, default null]: list of ids to filter retrieved objects. Max = 100. ex: ["4644337115725824", "5981626624917504"]
     * referenceDate [string, default null]: filter by the movement date the events refer to. ex: "2022-01-01"
     * types [list of strings, default null]: filter by notification types. Options: "strOpen", "strClose", "strBalance", "gridUpdate", "participantUpdate", "generalCommunication"
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return generator of StrNotification objects with updated attributes
     * @throws Exception error in the request
     */
    public static Generator<StrNotification> query(Map<String, Object> params, User user) throws Exception {
        return Rest.getStream(data, params, user);
    }

    public final static class Page {
        public List<StrNotification> notifications;
        public String cursor;

        public Page(List<StrNotification> notifications, String cursor) {
            this.notifications = notifications;
            this.cursor = cursor;
        }
    }

    public static Page page(Map<String, Object> params) throws Exception {
        return page(params, null);
    }

    /**
     * Retrieve paged StrNotifications
     * <p>
     * Receive a list of up to 100 StrNotification objects previously received in the Stark Infra API and the cursor to the next page.
     * Use this function instead of query if you want to manually page your notifications. Unlike query, it throws on a network failure or a timeout.
     * A response without the cursor key makes the Core throw a NullPointerException, which is also an unknown outcome on the lookup path.
     * <p>
     * Parameters (optional):
     * @param params [Map of string to object, default null]: map of parameters for the query
     * cursor [string, default null]: cursor returned on the previous page function call
     * limit [Integer, default 100]: maximum number of objects to be retrieved. Max = 100. ex: 35
     * after [string, default null]: filter for objects created after this date. ex: "2022-01-01"
     * before [string, default null]: filter for objects created before this date. ex: "2022-01-02"
     * ids [list of strings, default null]: list of ids to filter retrieved objects. Max = 100. ex: ["4644337115725824", "5981626624917504"]
     * referenceDate [string, default null]: filter by the movement date the events refer to. ex: "2022-01-01"
     * types [list of strings, default null]: filter by notification types. Options: "strOpen", "strClose", "strBalance", "gridUpdate", "participantUpdate", "generalCommunication"
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return StrNotification.Page with the list of StrNotification objects and the cursor to retrieve the next page
     * @throws Exception error in the request
     */
    public static Page page(Map<String, Object> params, User user) throws Exception {
        com.starkcore.utils.Page page = Rest.getPage(data, params, user);
        List<StrNotification> notifications = new ArrayList<>();
        for (SubResource notification: page.entities) {
            notifications.add((StrNotification) notification);
        }
        return new Page(notifications, page.cursor);
    }
}
