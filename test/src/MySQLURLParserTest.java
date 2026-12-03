import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.net.URISyntaxException;

import static org.junit.jupiter.api.Assertions.*;

class MySQLURLParserTest {
    private DbParserFactory factory = new DbParserFactory();


    @Test
    void testParseWithURI() throws IllegalAccessException {
        String url = "jdbc:mysql://myhost:3306/mydb?user=root&password=root";
        DatabaseData props = factory.getParsed(url);

        assertEquals("myhost", props.getHost());
        assertEquals(3306, props.getPort());
        assertEquals("mydb", props.getDbName());
        assertEquals("root", props.getPropValue("user"));
        assertEquals("root", props.getPropValue("password"));
    }

    @Test
    void testParseNonURI() throws IllegalAccessException {
        String url = "jdbc:mysql://address=(protocol=tcp)(host=myhost)(port=3306)/mydb?user=root&password=root";
        DatabaseData props = factory.getParsed(url);

        assertEquals("myhost", props.getHost());
        assertEquals(3306, props.getPort());
        assertEquals("mydb", props.getDbName());
        assertEquals("root", props.getPropValue("user"));
        assertEquals("root", props.getPropValue("password"));
    }

    @Test
    void testParseWithFailovers() throws IllegalAccessException {
        String url = "jdbc:mysql://address=(protocol=tcp)(host=primary)(port=3306),address=(protocol=tcp)(host=secondary)(port=3307)/mydb";
        DatabaseData props = factory.getParsed(url);

        assertEquals("primary", props.getHost());
        assertEquals(3306, props.getPort());
        assertEquals("mydb", props.getDbName());
        assertTrue(props.getFailovers().contains("secondary:3307"));
    }

    @Test
    void testParseInvalidURI() throws IllegalAccessException {
        String url = "jdbc:mysql://myhost:3306/mydb";

        DatabaseData props = factory.getParsed(url);

        assertEquals("myhost", props.getHost());
        assertEquals(3306, props.getPort());
        assertEquals("mydb", props.getDbName());
    }
}