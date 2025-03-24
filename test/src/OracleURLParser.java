import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.net.URISyntaxException;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class OracleURLParserTest {
    private OracleURLParser parser;

    @BeforeEach
    void setUp() {
        parser = new OracleURLParser();
    }

    @Test
    void testParseWithURI() throws URISyntaxException {
        String url = "jdbc:oracle:thin:@//myhost:1521/orcl";
        OracleProperties props = parser.ParseURL(url);

        assertEquals("myhost", props.getHost());
        assertEquals(1521, props.getPort());
        assertEquals("orcl", props.getDbName());
    }

    @Test
    void testParseWithFailover() throws URISyntaxException {
        String url = "jdbc:oracle:thin:@(DESCRIPTION=(ADDRESS_LIST=(ADDRESS=(PROTOCOL=TCP)(HOST=primaryhost)(PORT=1521))(ADDRESS=(PROTOCOL=TCP)(HOST=secondaryhost)(PORT=1521)))(CONNECT_DATA=(SERVICE_NAME=orcl)))";
        OracleProperties props = parser.ParseURL(url);

        assertEquals("primaryhost", props.getHost());
        assertEquals(1521, props.getPort());
        assertEquals("orcl", props.getDbName());
        assertArrayEquals(new String[]{"secondaryhost:1521"}, props.getFailovers());
    }

    @Test
    void testParseWithProperties() {
        String url = "jdbc:oracle:thin:@//myhost:1521/orcl?user=root&password=root&ssl=true";
        OracleProperties props = parser.ParseURL(url);

        assertEquals("myhost", props.getHost());
        assertEquals(1521, props.getPort());
        assertEquals("orcl", props.getDbName());
        assertEquals("root", props.getPropValue("user"));
        assertEquals("root", props.getPropValue("password"));
        assertEquals("true", props.getPropValue("ssl"));
    }

    @Test
    void testParseNonURI() {
        String url = "jdbc:oracle:thin:@(DESCRIPTION=(ADDRESS=(PROTOCOL=TCP)(HOST=myhost)(PORT=1521))(CONNECT_DATA=(SERVICE_NAME=orcl)))";
        OracleProperties props = parser.ParseURL(url);

        assertEquals("myhost", props.getHost());
        assertEquals(1521, props.getPort());
        assertEquals("orcl", props.getDbName());
    }

    @Test
    void testParseInvalidURI() {
        String url = "jdbc:oracle:thin:@//myhost:invalidport/orcl";
        OracleProperties props = parser.ParseURL(url);

        assertEquals("localhost", props.getHost());
        assertEquals(1521, props.getPort());
        assertEquals("orcl", props.getDbName());
    }
}