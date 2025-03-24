import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.net.URISyntaxException;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class PostgresURLParserTest {
    private PostgresURLParser parser;

    @BeforeEach
    void setUp() {
        parser = new PostgresURLParser();
    }

    @Test
    void testParseWithURI() throws URISyntaxException {
        String url = "jdbc:postgresql://myhost:5432/mydb?user=root&password=root";
        PostgresProperties props = parser.ParseURL(url);

        assertEquals("myhost", props.getHost());
        assertEquals(5432, props.getPort());
        assertEquals("mydb", props.getDbName());
        assertEquals("root", props.getPropValue("user"));
        assertEquals("root", props.getPropValue("password"));
    }

    @Test
    void testParseWithFailover() throws URISyntaxException {
        String url = "jdbc:postgresql://primaryhost:5432,secondaryhost:5432/mydb?user=root&password=root";
        PostgresProperties props = parser.ParseURL(url);

        assertEquals("primaryhost", props.getHost());
        assertEquals(5432, props.getPort());
        assertEquals("mydb", props.getDbName());
        assertEquals("root", props.getPropValue("user"));
        assertEquals("root", props.getPropValue("password"));
        assertArrayEquals(new String[]{"secondaryhost:5432"}, props.getFailovers());
    }

    @Test
    void testParseWithProperties() {
        String url = "jdbc:postgresql://myhost:5432/mydb?user=root&password=root&ssl=true";
        PostgresProperties props = parser.ParseURL(url);

        assertEquals("myhost", props.getHost());
        assertEquals(5432, props.getPort());
        assertEquals("mydb", props.getDbName());
        assertEquals("root", props.getPropValue("user"));
        assertEquals("root", props.getPropValue("password"));
        assertEquals("true", props.getPropValue("ssl"));
    }

    @Test
    void testParseInvalidURI() {
        String url = "jdbc:postgresql://myhost:invalidport/mydb?user=root&password=root";
        PostgresProperties props = parser.ParseURL(url);

        assertEquals("myhost", props.getHost());
        assertEquals(5432, props.getPort());
        assertEquals("mydb", props.getDbName());
        assertNull(props.getPropValue("user"));
        assertNull(props.getPropValue("password"));
    }
}