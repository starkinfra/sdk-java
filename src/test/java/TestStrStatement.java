import com.starkcore.user.User;
import com.starkinfra.Settings;
import com.starkinfra.StrStatement;
import org.junit.After;
import org.junit.Assert;
import org.junit.Assume;
import org.junit.Before;
import org.junit.Test;

import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.TimeZone;


// Sandbox tests: they do nothing unless STR_SANDBOX=1, and the creation also needs STR_SANDBOX_WRITES=1.
public class TestStrStatement {

    private User previousUser;

    @Before
    public void setUp() throws Exception {
        previousUser = Settings.user;
        Assume.assumeTrue("set STR_SANDBOX=1 to call the STR sandbox", "1".equals(System.getenv("STR_SANDBOX")));
        Settings.user = utils.User.defaultProject();
    }

    @After
    public void tearDown() {
        Settings.user = previousUser;
    }

    // These tests read with page: unlike query, it throws on a network failure instead of ending the iteration.
    @Test
    public void testPage() throws Exception {
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 2);

        StrStatement.Page page = StrStatement.page(params);

        Assert.assertTrue(page.statements.size() <= 2);
    }

    @Test
    public void testPageAndGet() throws Exception {
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 1);
        StrStatement.Page page = StrStatement.page(params);
        Assume.assumeFalse("no statement in the sandbox", page.statements.isEmpty());

        StrStatement statement = StrStatement.get(page.statements.get(0).id);

        Assert.assertEquals(page.statements.get(0).id, statement.id);
    }

    @Test
    public void testCsvAndChunk() throws Exception {
        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 10);
        StrStatement found = null;
        for (StrStatement statement : StrStatement.page(params).statements) {
            if ("success".equals(statement.status) && statement.chunkCount != null && statement.chunkCount > 0) {
                found = statement;
                break;
            }
        }
        Assume.assumeNotNull("no successful statement with chunks in the first page", found);

        // whether these bytes start with the gzip signature depends on how the API delivers the file
        try (InputStream csv = StrStatement.csv(found.id); InputStream chunk = StrStatement.chunk(found.id, 1)) {
            Assert.assertTrue(csv.read() != -1);
            Assert.assertTrue(chunk.read() != -1);
        }
    }

    // Statements have no externalId: running this test again creates another statement.
    @Test
    public void testCreate() throws Exception {
        Assume.assumeTrue("set STR_SANDBOX_WRITES=1 to create entities in the STR sandbox", "1".equals(System.getenv("STR_SANDBOX_WRITES")));

        StrStatement statement = StrStatement.create(new StrStatement(exampleData()));

        Assert.assertEquals("created", statement.status);
        Assert.assertNotNull(statement.id);
    }

    // The window is the previous UTC day, so it is never in the future, whatever the hour of the run.
    private static HashMap<String, Object> exampleData() {
        Calendar day = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        day.add(Calendar.DAY_OF_MONTH, -1);
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        format.setTimeZone(TimeZone.getTimeZone("UTC"));
        String date = format.format(day.getTime());
        HashMap<String, Object> data = new HashMap<>();
        data.put("type", "settlement");
        data.put("after", date + "T00:00:00+00:00");
        data.put("before", date + "T23:59:59+00:00");
        return data;
    }
}
