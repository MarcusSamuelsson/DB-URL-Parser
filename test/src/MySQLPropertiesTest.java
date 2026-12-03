import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class MySQLPropertiesTest {

    @Test
    void testMySQLProperties() {
        Map<String, String> additionalArgs = new HashMap<>();
        additionalArgs.put("user", "root");
        additionalArgs.put("password", "root");

        MySQLProperties props = new MySQLProperties("myhost", new ArrayList<>(), 3306, "mydb", additionalArgs);

        assertEquals("myhost", props.getHost());
        assertEquals(3306, props.getPort());
        assertEquals("mydb", props.getDbName());
        assertEquals("root", props.getPropValue("user"));
        assertEquals("root", props.getPropValue("password"));
    }

    @Test
    void testGetFailovers() {
        ArrayList<String> failovers = new ArrayList<>();
        failovers.add("failover1");
        failovers.add("failover2");

        MySQLProperties props = new MySQLProperties("myhost", failovers, 3306, "mydb", new HashMap<>());

        assertEquals(failovers, props.getFailovers());
    }

    @Test
    void testGetPropValueNonExistentKey() {
        MySQLProperties props = new MySQLProperties("myhost", new ArrayList<>(), 3306, "mydb", new HashMap<>());

        assertThrows(NullPointerException.class, () -> {
            props.getPropValue("nonexistent");
        });
    }
}