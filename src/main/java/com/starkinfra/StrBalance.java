package com.starkinfra;

import com.starkinfra.utils.Rest;
import com.starkinfra.utils.Resource;
import com.starkinfra.utils.Generator;

import java.util.HashMap;


/**
 * StrBalance object
 * <p>
 * The StrBalance represents the current balance of your settlement and electronic accounts at the Central Bank of Brazil (BCB).
 * Balances are refreshed periodically by balance queries answered by the BCB, so each one reflects the last value it returned.
 * <p>
 * Attributes (return-only):
 * id [string]: unique id of the balance. ex: "9901000000000001"
 * amount [Long]: current balance amount in cents. ex: 1234 (= R$ 12.34)
 * type [string]: treasury account the balance belongs to. Options: "settlement", "electronic"
 * currency [string]: currency of the balance amount. ex: "BRL"
 * updated [string]: latest update datetime for the StrBalance. ex: "2022-01-01T00:00:00.000000+00:00"
 */
public final class StrBalance extends Resource {

    static ClassData data = new ClassData(StrBalance.class, "StrBalance");

    public Long amount;
    public String type;
    public String currency;
    public String updated;

    /**
     * StrBalance object
     * <p>
     * Attributes (return-only):
     * @param id [string]: unique id of the balance. ex: "9901000000000001"
     * @param amount [Long]: current balance amount in cents. ex: 1234 (= R$ 12.34)
     * @param type [string]: treasury account the balance belongs to. Options: "settlement", "electronic"
     * @param currency [string]: currency of the balance amount. ex: "BRL"
     * @param updated [string]: latest update datetime for the StrBalance. ex: "2022-01-01T00:00:00.000000+00:00"
     */
    public StrBalance(Long amount, String type, String currency, String updated, String id) {
        super(id);
        this.amount = amount;
        this.type = type;
        this.currency = currency;
        this.updated = updated;
    }

    /**
     * Retrieve StrBalances
     * <p>
     * Receive a generator of StrBalance objects, one for each treasury account, retrieved from the Stark Infra API.
     * This route is not paginated: it always returns every account at once.
     * An empty or short iteration does not prove that there is no balance, because the Core ends a query
     * silently on a network failure or a timeout. In that case, repeat the call.
     * An HTTP error (400, 500, 502...) is raised by the iteration; see "Handling errors" in the README.
     * <p>
     * Parameters (optional):
     * @param user [Organization/Project object, default null]: Organization or Project object. Not necessary if Settings.user was set before function call
     * <p>
     * Return:
     * @return generator of StrBalance objects with updated attributes
     * @throws Exception error in the request
     */
    public static Generator<StrBalance> query(User user) throws Exception {
        return Rest.getStream(data, new HashMap<String, Object>(), user);
    }

    public static Generator<StrBalance> query() throws Exception {
        return StrBalance.query(null);
    }
}
