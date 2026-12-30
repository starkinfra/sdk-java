package com.starkinfra;

import com.starkcore.utils.SubResource;
import com.starkinfra.utils.Generator;
import com.starkinfra.utils.Rest;

import java.util.HashMap;
import java.util.Map;


/**
 * StrInstitution object
 * <p>
 * The StrInstitution list holds every institution registered as an STR participant at the Central Bank of Brazil (BCB).
 * The list is refreshed periodically, so results are eventually consistent with the BCB.
 * It is read only and has no id: the code and the ispb identify it.
 * <p>
 * Attributes (return-only):
 * code [string]: bank code (COMPE) of the institution, without leading zeros. Empty when the institution has none. ex: "341"
 * ispb [string]: ISPB (Brazilian Central Bank's unique identifier) of the institution. ex: "60701190"
 * name [string]: short name of the institution. ex: "ITAÚ UNIBANCO S.A."
 * fullName [string]: full name of the institution. ex: "ITAÚ UNIBANCO S.A."
 */
public final class StrInstitution extends SubResource {

    static SubResource.ClassData data = new SubResource.ClassData(StrInstitution.class, "StrInstitution");

    public String code;
    public String ispb;
    public String name;
    public String fullName;

    /**
     * StrInstitution object
     * <p>
     * Attributes (return-only):
     * @param code [string]: bank code (COMPE) of the institution, without leading zeros. Empty when the institution has none. ex: "341"
     * @param ispb [string]: ISPB (Brazilian Central Bank's unique identifier) of the institution. ex: "60701190"
     * @param name [string]: short name of the institution. ex: "ITAÚ UNIBANCO S.A."
     * @param fullName [string]: full name of the institution. ex: "ITAÚ UNIBANCO S.A."
     */
    public StrInstitution(String code, String ispb, String name, String fullName) {
        this.code = code;
        this.ispb = ispb;
        this.name = name;
        this.fullName = fullName;
    }

    /**
     * Retrieve StrInstitutions
     * <p>
     * Receive a generator of StrInstitution objects retrieved from the Stark Infra API.
     * This route is not paginated: one call returns the matching institutions up to limit.
     * Without limit, the default of the API applies, so pass limit (up to 10000) to receive the whole list.
     * An empty or short iteration does not prove that the list is empty, because the Core ends a query
     * silently on a network failure or a timeout. In that case, repeat the call.
     * An HTTP error (400, 500, 502...) is raised by the iteration; see "Handling errors" in the README.
     * <p>
     * Parameters (optional):
     * @param params map of parameters for the query
     * limit [Integer, default null]: maximum number of objects to be retrieved, up to 10000. ex: 10000
     * codes [list of strings, default null]: list of institution codes to filter retrieved objects. ex: ["341", "001"]
     * ispbs [list of strings, default null]: list of ISPBs to filter retrieved objects. ex: ["60701190"]
     * search [string, default null]: terms that the name, full name, code or ISPB must all match. ex: "itau"
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return generator of StrInstitution objects with updated attributes
     * @throws Exception error in the request
     */
    public static Generator<StrInstitution> query(Map<String, Object> params, User user) throws Exception {
        return Rest.getSimpleList(data, params, user);
    }

    public static Generator<StrInstitution> query(Map<String, Object> params) throws Exception {
        return StrInstitution.query(params, null);
    }

    public static Generator<StrInstitution> query(User user) throws Exception {
        return StrInstitution.query(new HashMap<String, Object>(), user);
    }

    public static Generator<StrInstitution> query() throws Exception {
        return StrInstitution.query(new HashMap<String, Object>(), null);
    }
}
