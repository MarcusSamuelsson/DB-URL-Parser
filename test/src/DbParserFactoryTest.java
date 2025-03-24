import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DbParserFactoryTest {

    @Test
    void testGetParserPostgres() throws IllegalAccessException {
        String url = "jdbc:postgresql://localhost:5432/mydb";
        DbURLParser parser = DbParserFactory.getParser(url);
        assertTrue(parser instanceof PostgresURLParser);
    }

    @Test
    void testGetParserMySQL() throws IllegalAccessException {
        String url = "jdbc:mysql://localhost:3306/mydb";
        DbURLParser parser = DbParserFactory.getParser(url);
        assertTrue(parser instanceof MySQLURLParser);
    }

    @Test
    void testGetParserOracleThin() throws IllegalAccessException {
        String url = "jdbc:oracle:thin:@localhost:1521:orcl";
        DbURLParser parser = DbParserFactory.getParser(url);
        assertTrue(parser instanceof OracleURLParser);
    }

    @Test
    void testGetParserUnsupportedOracleType() {
        String url = "jdbc:oracle:other:@localhost:1521:orcl";
        Exception exception = assertThrows(IllegalAccessException.class, () -> {
            DbParserFactory.getParser(url);
        });

        String expectedMessage = "Unsupported oracle type";
        String actualMessage = exception.getMessage();
        assertTrue(actualMessage.contains(expectedMessage));
    }

    @Test
    void testGetParserUnsupportedDatabase() {
        String url = "jdbc:unsupported://localhost:1521:orcl";
        Exception exception = assertThrows(IllegalAccessException.class, () -> {
            DbParserFactory.getParser(url);
        });

        String expectedMessage = "Unsupported database type";
        String actualMessage = exception.getMessage();
        assertTrue(actualMessage.contains(expectedMessage));
    }
}