import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DbParserFactoryTest {

    @Test
    void testGetParserPostgres() throws IllegalAccessException {
        String url = "jdbc:postgresql://localhost:5432/mydb";
        DatabaseData parser = DbParserFactory.getParsed(url);
        assertTrue(parser instanceof PostgresProperties);
    }

    @Test
    void testGetParserMySQL() throws IllegalAccessException {
        String url = "jdbc:mysql://localhost:3306/mydb";
        DatabaseData parser = DbParserFactory.getParsed(url);
        assertTrue(parser instanceof MySQLProperties);
    }

    @Test
    void testGetParserOracleThin() throws IllegalAccessException {
        String url = "jdbc:oracle:thin:@localhost:1521:orcl";
        DatabaseData parser = DbParserFactory.getParsed(url);
        assertTrue(parser instanceof OracleProperties);
    }

    @Test
    void testGetParserUnsupportedOracleType() {
        String url = "jdbc:oracle:other:@localhost:1521:orcl";
        Exception exception = assertThrows(IllegalAccessException.class, () -> {
            DbParserFactory.getParsed(url);
        });

        String expectedMessage = "Unsupported oracle type";
        String actualMessage = exception.getMessage();
        assertTrue(actualMessage.contains(expectedMessage));
    }

    @Test
    void testGetParserUnsupportedDatabase() {
        String url = "jdbc:unsupported://localhost:1521:orcl";
        Exception exception = assertThrows(IllegalAccessException.class, () -> {
            DbParserFactory.getParsed(url);
        });

        String expectedMessage = "Unsupported database type";
        String actualMessage = exception.getMessage();
        assertTrue(actualMessage.contains(expectedMessage));
    }
}