import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.net.URISyntaxException;

import static org.junit.jupiter.api.Assertions.*;

class OracleURLParserTest {
    private DbParserFactory factory = new DbParserFactory();

    @Test
    void testParseThin() throws IllegalAccessException {
        String url = "jdbc:oracle:thin:@localhost:1521/orcl";
        DatabaseData props = factory.getParsed(url);

        assertEquals("localhost", props.getHost());
        assertEquals(1521, props.getPort());
        assertEquals("orcl", props.getDbName());
    }

    @Test
    void testParseService() throws IllegalAccessException {
        String url = "jdbc:oracle:thin:@//myhost:1521/service";
        DatabaseData props = factory.getParsed(url);

        assertEquals("myhost", props.getHost());
        assertEquals(1521, props.getPort());
        assertEquals("service", props.getDbName());
    }

    @Test
    void testParseWithQueryParams() throws IllegalAccessException {
        String url = "jdbc:oracle:thin:@localhost:1521/orcl?user=admin&password=secret";
        DatabaseData props = factory.getParsed(url);

        assertEquals("localhost", props.getHost());
        assertEquals(1521, props.getPort());
        assertEquals("orcl", props.getDbName());
        assertEquals("admin", props.getPropValue("user"));
        assertEquals("secret", props.getPropValue("password"));
    }

    @Test
    void testParseWithFailovers() throws IllegalAccessException {
        String url = "jdbc:oracle:thin:@(DESCRIPTION=(ADDRESS_LIST=(ADDRESS=(PROTOCOL=TCP)(HOST=primary)(PORT=1521))(ADDRESS=(PROTOCOL=TCP)(HOST=secondary)(PORT=1522)))(CONNECT_DATA=(SERVICE_NAME=orcl)))";
        DatabaseData props = factory.getParsed(url);

        assertEquals("primary", props.getHost());
        assertEquals(1521, props.getPort());
        assertEquals("orcl", props.getDbName());
        assertTrue(props.getFailovers().contains("secondary:1522"));
    }

    @Test
    void testParseNonURI() throws IllegalAccessException {
        String url = "jdbc:oracle:thin:@(DESCRIPTION=(ADDRESS=(PROTOCOL=TCP)(HOST=myhost)(PORT=1521))(CONNECT_DATA=(SERVICE_NAME=mydb)))";
        DatabaseData props = factory.getParsed(url);

        assertEquals("myhost", props.getHost());
        assertEquals(1521, props.getPort());
        assertEquals("mydb", props.getDbName());
    }

    @Test
    void testParseInvalidURI() throws IllegalAccessException {
        String url = "jdbc:oracle:thin:@localhost:1521/orcl";

        DatabaseData props = factory.getParsed(url);

        assertEquals("localhost", props.getHost());
        assertEquals(1521, props.getPort());
        assertEquals("orcl", props.getDbName());
    }
}