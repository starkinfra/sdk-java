package unit;

import com.starkcore.error.InputErrors;
import com.starkcore.error.InternalServerError;
import com.starkcore.error.StarkError;
import com.starkcore.error.UnknownError;
import org.junit.Assert;

import java.io.IOException;
import java.net.SocketTimeoutException;


// Every way a call can end badly, checked the same way for each resource.
public final class Outcomes {

    public interface Call {
        void run() throws Exception;
    }

    public interface Stream {
        Iterable<?> open() throws Exception;
    }

    private static final String refusalBody = "{\"errors\": [{\"code\": \"invalidAmount\", \"message\": \"bad amount\"}]}";

    // create, get and page: the exception is thrown by the call itself. When the call is a POST, exactly one request
    // must reach the server even when the connection drops, with a single route (the fake has one proxy; with a second
    // route OkHttp may resend, see the docstrings: a repeatedExternalId answer means the entity exists).
    public static void assertCallFailures(FakeApi api, Call call, boolean isPost) throws Exception {
        api.reset(FakeApi.Reply.status(400, refusalBody));
        InputErrors refusal = (InputErrors) thrownBy(call);
        Assert.assertEquals(1, refusal.errors.size());
        Assert.assertEquals("invalidAmount", refusal.errors.get(0).code);

        api.reset(FakeApi.Reply.status(400, "<html>bad request</html>"));
        assertNoCodes((InputErrors) thrownBy(call));
        api.reset(FakeApi.Reply.status(400, "{\"errors\": []}"));
        assertNoCodes((InputErrors) thrownBy(call));
        api.reset(FakeApi.Reply.status(400, ""));
        assertNoCodes((InputErrors) thrownBy(call));

        api.reset(FakeApi.Reply.status(500, "{}"));
        Assert.assertTrue(thrownBy(call) instanceof InternalServerError);
        for (int status : new int[] {502, 503}) {
            api.reset(FakeApi.Reply.status(status, "{}"));
            Assert.assertTrue("status " + status, thrownBy(call) instanceof UnknownError);
        }

        // a 2xx other than 200 has no error body for the Core to read: a NullPointerException, or an AssertionError
        // from the Core's own assert when assertions are enabled (-ea); never an InputErrors or another StarkError
        api.reset(FakeApi.Reply.status(201, "{}"));
        Throwable twoXx = thrownBy(call);
        Assert.assertFalse(twoXx instanceof StarkError);
        Assert.assertTrue(twoXx instanceof NullPointerException || twoXx instanceof AssertionError);

        api.reset(FakeApi.Reply.status(400, "{\"errors\": [{\"code\": \"repeatedExternalId\", \"message\": \"exists\"}]}"));
        InputErrors repeated = (InputErrors) thrownBy(call);
        Assert.assertEquals("repeatedExternalId", repeated.errors.get(0).code);

        api.reset(FakeApi.Reply.ok("<html>not the api</html>"));
        Throwable unreadable = thrownBy(call);
        Assert.assertTrue(unreadable instanceof RuntimeException);
        Assert.assertFalse(unreadable instanceof StarkError);

        api.reset(FakeApi.Reply.drop());
        Throwable dropped = thrownBy(call);
        Assert.assertTrue(dropped instanceof IOException);
        Assert.assertFalse(dropped instanceof SocketTimeoutException);
        if (isPost) {
            Assert.assertEquals(1, api.requestCount());
        }

        api.setTimeoutSeconds(1);
        api.reset(FakeApi.Reply.delayed(4000, "{}"));
        Assert.assertTrue(thrownBy(call) instanceof SocketTimeoutException);
        if (isPost) {
            Assert.assertEquals(1, api.requestCount());
        }
    }

    // query: a 400, a 500 and a 502 reach whoever iterates; a dropped connection and a timeout end the iteration
    // with no items and no exception, because the Core's Generator only prints the stack trace of a checked exception.
    public static void assertStreamFailures(FakeApi api, Stream stream) throws Exception {
        api.reset(FakeApi.Reply.status(400, refusalBody));
        Assert.assertTrue(iterationFails(stream) instanceof InputErrors);
        api.reset(FakeApi.Reply.status(500, "{}"));
        Assert.assertTrue(iterationFails(stream) instanceof InternalServerError);
        api.reset(FakeApi.Reply.status(502, "{}"));
        Assert.assertTrue(iterationFails(stream) instanceof UnknownError);

        api.reset(FakeApi.Reply.drop());
        Assert.assertEquals(0, drain(stream));
        Assert.assertEquals(1, api.requestCount());

        api.setTimeoutSeconds(1);
        api.reset(FakeApi.Reply.delayed(4000, "{}"));
        Assert.assertEquals(0, drain(stream));
        Assert.assertEquals(1, api.requestCount());
    }

    public static void assertNoCodes(InputErrors error) {
        Assert.assertEquals(0, error.errors.size());
    }

    public static Throwable thrownBy(Call call) {
        try {
            call.run();
        } catch (Throwable e) {
            return e;
        }
        throw new AssertionError("expected an exception");
    }

    private static Exception iterationFails(Stream stream) throws Exception {
        try {
            drain(stream);
        } catch (RuntimeException e) {
            return e;
        }
        throw new AssertionError("expected the iteration to throw");
    }

    private static int drain(Stream stream) throws Exception {
        int count = 0;
        for (Object item : stream.open()) {
            count++;
        }
        return count;
    }
}
