import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class PostgresPropertiesTest {

    @Test
    void testPostgresProperties() {
        Map<String, String> additionalArgs = new HashMap<>();
        additionalArgs.put("ssl", "true");
        additionalArgs.put("user", "postgres");

        PostgresProperties props = new PostgresProperties("localhost", new ArrayList<>(), 5432, "mydb", additionalArgs);

        assertEquals("localhost", props.getHost());
        assertEquals(5432, props.getPort());
        assertEquals("mydb", props.getDbName());
        assertEquals("true", props.getPropValue("ssl"));
        assertEquals("postgres", props.getPropValue("user"));
    }

    @Test
    void testGetFailovers() {
        ArrayList<String> failovers = new ArrayList<>();
        failovers.add("failover1");
        failovers.add("failover2");

        PostgresProperties props = new PostgresProperties("localhost", failovers, 5432, "mydb", new HashMap<>());

        assertEquals(failovers, props.getFailovers());
    }

    @Test
    void testGetPropValueNonExistentKey() {
        PostgresProperties props = new PostgresProperties("localhost", new ArrayList<>(), 5432, "mydb", new HashMap<>());

        assertThrows(NullPointerException.class, () -> {
            props.getPropValue("nonexistent");
        });
    }
}