import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.net.URISyntaxException;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class MySQLURLParserTest {
    private MySQLURLParser parser;

    @BeforeEach
    void setUp() {
        parser = new MySQLURLParser();
    }

    @Test
    void testParseWithURI() throws URISyntaxException {
        String url = "jdbc:mysql://myhost:3306/mydb?user=root&password=root";
        MySQLProperties props = parser.ParseURL(url);

        assertEquals("myhost", props.getHost());
        assertEquals(3306, props.getPort());
        assertEquals("mydb", props.getDbName());
        assertEquals("root", props.getPropValue("user"));
        assertEquals("root", props.getPropValue("password"));
    }

    @Test
    void testParseNonURI() {
        String url = "jdbc:mysql://address=(protocol=tcp)(host=myhost)(port=3306)/mydb?user=root&password=root";
        MySQLProperties props = parser.ParseURL(url);

        assertEquals("myhost", props.getHost());
        assertEquals(3306, props.getPort());
        assertEquals("mydb", props.getDbName());
        assertEquals("root", props.getPropValue("user"));
        assertEquals("root", props.getPropValue("password"));
    }
}