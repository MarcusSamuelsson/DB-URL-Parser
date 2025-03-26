import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.net.URISyntaxException;

import static org.junit.jupiter.api.Assertions.*;

class PostgresURLParserTest {
    private DbParserFactory factory = new DbParserFactory();


    @Test
    void testParseWithURI() throws IllegalAccessException {
        String url = "jdbc:postgresql://myhost:5432/mydb?user=postgres&password=secret";
        DatabaseData props = factory.getParsed(url);

        assertEquals("myhost", props.getHost());
        assertEquals(5432, props.getPort());
        assertEquals("mydb", props.getDbName());
        assertEquals("postgres", props.getPropValue("user"));
        assertEquals("secret", props.getPropValue("password"));
    }

    @Test
    void testParseWithFailovers() throws IllegalAccessException {
        String url = "jdbc:postgresql://primary:5432,mydb.example.com:5432/mydb?ssl=true&currentSchema=myschema";
        DatabaseData props = factory.getParsed(url);

        assertEquals("primary", props.getHost());
        assertEquals(5432, props.getPort());
        assertEquals("mydb", props.getDbName());
        assertTrue(props.getFailovers().contains("mydb.example.com:5432"));
        assertEquals("true", props.getPropValue("ssl"));
        assertEquals("myschema", props.getPropValue("currentSchema"));
    }

    @Test
    void testParseInvalidURI() throws IllegalAccessException {
        String url = "jdbc:postgresql://myhost:5432/mydb";

        DatabaseData props = factory.getParsed(url);

        assertEquals("myhost", props.getHost());
        assertEquals(5432, props.getPort());
        assertEquals("mydb", props.getDbName());
    }
}