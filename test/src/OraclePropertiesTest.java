import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class OraclePropertiesTest {

    @Test
    void testOracleProperties() {
        Map<String, String> additionalArgs = new HashMap<>();
        additionalArgs.put("user", "admin");
        additionalArgs.put("password", "secret");

        OracleProperties props = new OracleProperties("localhost", new ArrayList<>(), 1521, "orcl", additionalArgs);

        assertEquals("localhost", props.getHost());
        assertEquals(1521, props.getPort());
        assertEquals("orcl", props.getDbName());
        assertEquals("admin", props.getPropValue("user"));
        assertEquals("secret", props.getPropValue("password"));
    }

    @Test
    void testGetFailovers() {
        ArrayList<String> failovers = new ArrayList<>();
        failovers.add("failover1");
        failovers.add("failover2");

        OracleProperties props = new OracleProperties("localhost", failovers, 1521, "orcl", new HashMap<>());

        assertEquals(failovers, props.getFailovers());
    }

    @Test
    void testGetPropValueNonExistentKey() {
        OracleProperties props = new OracleProperties("localhost", new ArrayList<>(), 1521, "orcl", new HashMap<>());

        assertThrows(NullPointerException.class, () -> {
            props.getPropValue("nonexistent");
        });
    }
}