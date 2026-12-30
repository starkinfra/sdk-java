package com.starkinfra;

import com.starkinfra.utils.Rest;
import com.starkinfra.utils.Resource;
import com.starkinfra.utils.Generator;
import com.starkcore.utils.SubResource;

import java.util.Map;
import java.util.List;
import java.util.HashMap;
import java.util.ArrayList;
import java.io.InputStream;


/**
 * StrStatement object
 * <p>
 * An STR Statement is the statement of one of your treasury accounts at the BCB for a given movement date.
 * It is created with status "created" and filled asynchronously as STR returns its chunks.
 * Once it reaches "success", download it with csv or chunk.
 * <p>
 * When you initialize a StrStatement, the entity will not be automatically
 * created in the Stark Infra API. The 'create' function sends the object
 * to the Stark Infra API and returns the created object.
 * <p>
 * Parameters (required):
 * type [string]: treasury account to be reported. Options: "settlement", "electronic"
 * after [string]: start of the window, in ISO 8601. It must be on the same movement date as before and not in the future. Sent as given, the API checks it. ex: "2022-01-01T00:00:00+00:00"
 * before [string]: end of the window, in ISO 8601. It must be on the same movement date as after and not in the future. Sent as given, the API checks it. ex: "2022-01-01T23:59:59+00:00"
 * <p>
 * Attributes (return-only):
 * id [string]: unique id of the statement. ex: "9902000000000001"
 * status [string]: current status of the statement. Options: "created", "processing", "success", "failed"
 * initialBalance [Long]: balance in cents at the start of the window. null until the statement is filled. ex: 199998765432
 * finalBalance [Long]: balance in cents at the end of the window. null until the statement is filled. ex: 200003838226
 * transactionCount [Integer]: number of transactions in the statement. ex: 1428
 * chunkCount [Integer]: number of chunks the statement was split into. ex: 3
 * created [string]: creation datetime for the StrStatement. ex: "2022-01-01T00:00:00.000000+00:00"
 * updated [string]: latest update datetime for the StrStatement. ex: "2022-01-01T00:00:02.000000+00:00"
 */
public final class StrStatement extends Resource {

    static ClassData data = new ClassData(StrStatement.class, "StrStatement");

    public String type;
    public String after;
    public String before;
    public String status;
    public Long initialBalance;
    public Long finalBalance;
    public Integer transactionCount;
    public Integer chunkCount;
    public String created;
    public String updated;

    public static StrStatement get(String id) throws Exception {
        return StrStatement.get(id, null);
    }

    public static Generator<StrStatement> query(User user) throws Exception {
        return StrStatement.query(new HashMap<>(), user);
    }

    public static Generator<StrStatement> query() throws Exception {
        return StrStatement.query(new HashMap<>(), null);
    }

    public static Page page(User user) throws Exception {
        return page(new HashMap<>(), user);
    }

    public static Page page() throws Exception {
        return page(new HashMap<>(), null);
    }

    public static StrStatement create(StrStatement statement) throws Exception {
        return StrStatement.create(statement, null);
    }

    public static InputStream csv(String id) throws Exception {
        return StrStatement.csv(id, null);
    }

    public static InputStream chunk(String id, Integer number) throws Exception {
        return StrStatement.chunk(id, number, null);
    }

    /**
     * StrStatement object
     * <p>
     * Parameters (required):
     * @param type [string]: treasury account to be reported. Options: "settlement", "electronic"
     * @param after [string]: start of the window, in ISO 8601. ex: "2022-01-01T00:00:00+00:00"
     * @param before [string]: end of the window, in ISO 8601. ex: "2022-01-01T23:59:59+00:00"
     * <p>
     * Attributes (return-only):
     * @param id [string]: unique id of the statement. ex: "9902000000000001"
     * @param status [string]: current status of the statement. Options: "created", "processing", "success", "failed"
     * @param initialBalance [Long]: balance in cents at the start of the window. null until the statement is filled
     * @param finalBalance [Long]: balance in cents at the end of the window. null until the statement is filled
     * @param transactionCount [Integer]: number of transactions in the statement. ex: 1428
     * @param chunkCount [Integer]: number of chunks the statement was split into. ex: 3
     * @param created [string]: creation datetime for the StrStatement. ex: "2022-01-01T00:00:00.000000+00:00"
     * @param updated [string]: latest update datetime for the StrStatement. ex: "2022-01-01T00:00:02.000000+00:00"
     */
    public StrStatement(String type, String after, String before, String id, String status, Long initialBalance,
                        Long finalBalance, Integer transactionCount, Integer chunkCount, String created, String updated
    ) {
        super(id);
        this.type = type;
        this.after = after;
        this.before = before;
        this.status = status;
        this.initialBalance = initialBalance;
        this.finalBalance = finalBalance;
        this.transactionCount = transactionCount;
        this.chunkCount = chunkCount;
        this.created = created;
        this.updated = updated;
    }

    /**
     * StrStatement object
     * <p>
     * Parameters (required):
     * @param data [Map]: input fields of the StrStatement: type, after and before
     * @throws Exception if the Map has an unknown key
     */
    public StrStatement(Map<String, Object> data) throws Exception {
        super(null);
        HashMap<String, Object> dataCopy = new HashMap<>(data);

        this.type = (String) dataCopy.remove("type");
        this.after = (String) dataCopy.remove("after");
        this.before = (String) dataCopy.remove("before");

        if (!dataCopy.isEmpty()) {
            throw new Exception("Unknown parameters used in constructor: [" + String.join(", ", dataCopy.keySet()) + "]");
        }
    }

    /**
     * Create a StrStatement
     * <p>
     * Ask STR for the statement of one treasury account over a time window.
     * The API checks the window and refuses it when it is missing, is not on a single movement date or is in the future.
     * After an error that is not a refusal (see "Handling errors" in the README), the outcome is unknown:
     * look the statements up with page, following the cursor, before creating another one. The resource has no externalId.
     * <p>
     * Parameters (required):
     * @param statement [StrStatement object]: StrStatement object (type, after, before) to be created in the API
     * <p>
     * Parameters (optional):
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return StrStatement object with updated attributes
     * @throws Exception error in the request
     */
    public static StrStatement create(StrStatement statement, User user) throws Exception {
        return Rest.postSingle(data, statement, user);
    }

    /**
     * Retrieve a specific StrStatement
     * <p>
     * Receive a single StrStatement object previously created in the Stark Infra API by its id
     * <p>
     * Parameters (required):
     * @param id [string]: object unique id. ex: "9902000000000001"
     * <p>
     * Parameters (optional):
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return StrStatement object with updated attributes
     * @throws Exception error in the request
     */
    public static StrStatement get(String id, User user) throws Exception {
        return Rest.getId(data, id, user);
    }

    public static Generator<StrStatement> query(Map<String, Object> params) throws Exception {
        return StrStatement.query(params, null);
    }

    /**
     * Retrieve StrStatements
     * <p>
     * Receive a generator of StrStatement objects previously created in the Stark Infra API, most recent first.
     * An empty or short iteration does not prove that an entity does not exist, because the Core ends a query
     * silently on a network failure or a timeout. Look entities up with page, following the cursor.
     * <p>
     * Parameters (optional):
     * @param params [Map of string to object, default null]: map of parameters for the query
     * limit [Integer, default null]: maximum number of objects to be retrieved. It must be an Integer, since a Long fails with a ClassCastException when the iteration starts. Unlimited if null. ex: 35
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return generator of StrStatement objects with updated attributes
     * @throws Exception error in the request
     */
    public static Generator<StrStatement> query(Map<String, Object> params, User user) throws Exception {
        return Rest.getStream(data, params, user);
    }

    public final static class Page {
        public List<StrStatement> statements;
        public String cursor;

        public Page(List<StrStatement> statements, String cursor) {
            this.statements = statements;
            this.cursor = cursor;
        }
    }

    public static Page page(Map<String, Object> params) throws Exception {
        return page(params, null);
    }

    /**
     * Retrieve paged StrStatements
     * <p>
     * Receive a list of up to 100 StrStatement objects previously created in the Stark Infra API, most recent first, and the cursor to the next page.
     * Use this function instead of query if you want to manually page your statements. Unlike query, it throws on a network failure or a timeout.
     * A response without the cursor key makes the Core throw a NullPointerException, which is also an unknown outcome on the lookup path.
     * <p>
     * Parameters (optional):
     * @param params [Map of string to object, default null]: map of parameters for the query
     * cursor [string, default null]: cursor returned on the previous page function call
     * limit [Integer, default 100]: maximum number of objects to be retrieved. Max = 100. ex: 35
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return StrStatement.Page with the list of StrStatement objects and the cursor to retrieve the next page
     * @throws Exception error in the request
     */
    public static Page page(Map<String, Object> params, User user) throws Exception {
        com.starkcore.utils.Page page = Rest.getPage(data, params, user);
        List<StrStatement> statements = new ArrayList<>();
        for (SubResource statement: page.entities) {
            statements.add((StrStatement) statement);
        }
        return new Page(statements, page.cursor);
    }

    /**
     * Download a StrStatement as .csv
     * <p>
     * Get every chunk of a StrStatement concatenated into a single gzipped CSV attachment. The header row of each chunk after the first is stripped.
     * The StrStatement must have reached status "success". The whole file is read into memory before the call returns.
     * The HTTP client decompresses a response sent with Content-Encoding: gzip by itself, so the bytes arrive compressed or not depending on the server; otherwise they arrive exactly as received.
     * A failure is an exception of the call itself, see "Handling errors" in the README.
     * <p>
     * Parameters (required):
     * @param id [string]: object unique id. ex: "9902000000000001"
     * <p>
     * Parameters (optional):
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return InputStream over the bytes of the StrStatement as a .csv file
     * @throws Exception error in the request
     */
    public static InputStream csv(String id, User user) throws Exception {
        return Rest.getContent(data, id, "csv", user, new HashMap<String, Object>());
    }

    /**
     * Download one chunk of a StrStatement
     * <p>
     * Get a single gzipped chunk of a StrStatement. Chunks are numbered from 1 up to the StrStatement's chunkCount.
     * The StrStatement must have reached status "success". The whole file is read into memory before the call returns.
     * The HTTP client decompresses a response sent with Content-Encoding: gzip by itself, so the bytes arrive compressed or not depending on the server; otherwise they arrive exactly as received.
     * A failure is an exception of the call itself, see "Handling errors" in the README.
     * <p>
     * Parameters (required):
     * @param id [string]: object unique id. ex: "9902000000000001"
     * @param number [Integer]: chunk number, from 1 up to the StrStatement's chunkCount. ex: 1
     * <p>
     * Parameters (optional):
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return InputStream over the bytes of one chunk of the StrStatement in .csv format
     * @throws Exception error in the request
     */
    public static InputStream chunk(String id, Integer number, User user) throws Exception {
        return Rest.getContent(data, id, "chunk/" + number, user, new HashMap<String, Object>());
    }
}
