import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class DatabaseURLParserTest {
    private DatabaseURLParser parser;

    @BeforeEach
    void setUp() throws IllegalAccessException {
        String url = "jdbc:mysql://myhost:3306/mydb?user=root&password=root";
        parser = new DatabaseURLParser(url);
    }

    @Test
    void testGetRawURL() {
        assertEquals("jdbc:mysql://myhost:3306/mydb?user=root&password=root", parser.getRawURL());
    }

    @Test
    void testGetScheme() {
        assertEquals("mysql", parser.getScheme());
    }

    @Test
    void testGetHost() {
        assertEquals("myhost", parser.getHost());
    }

    @Test
    void testGetPort() {
        assertEquals(3306, parser.getPort());
    }

    @Test
    void testGetDB() {
        assertEquals("mydb", parser.getDB());
    }

    @Test
    void testGetFailover() {
        assertNull(parser.getFailover(0));
    }

    @Test
    void testGetFailovers() {
        assertArrayEquals(new String[0], parser.getFailovers());
    }

    @Test
    void testGetProp() {
        assertEquals("root", parser.getProp("user"));
        assertEquals("root", parser.getProp("password"));
    }

    @Test
    void testGetProps() {
        Map<String, String> props = parser.getProps();
        assertEquals(2, props.size());
        assertEquals("root", props.get("user"));
        assertEquals("root", props.get("password"));
    }

    @Test
    void testGetPropCount() {
        assertEquals(2, parser.getPropCount());
    }

    @Test
    void testGetFailoverCount() {
        assertEquals(0, parser.getFailoverCount());
    }

    @Test
    void testHasFailovers() {
        assertFalse(parser.hasFailovers());
    }

    @Test
    void testHasProps() {
        assertTrue(parser.hasProps());
    }

    @Test
    void testPrintAll() {
        String expectedOutput = "Scheme: mysql\n" +
                "Host: myhost\n" +
                "Failovers: None\n" +
                "Port: 3306\n" +
                "Database: mydb\n" +
                "Properties: \n" +
                "  password: root\n" +
                "  user: root\n";

        String actualOutput = parser.printAll();
        assertEquals(expectedOutput, actualOutput);
    }
}