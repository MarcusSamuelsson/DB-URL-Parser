import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IllegalAccessException {
        DbParserFactory dbParserFactory = new DbParserFactory();
        String[] url = {
                "jdbc:postgresql:database",
                "jdbc:postgresql:/",
                "jdbc:postgresql://localhost/database",
                "jdbc:postgresql://localhost/",
                "jdbc:postgresql://localhost:5432/database",
                "jdbc:postgresql://localhost:5432/",
                "jdbc:postgresql://[::1]:5432/accounting",
                "jdbc:postgresql://192.168.1.1:5432/",
                "jdbc:postgresql://[2001:db8::ff00:42:8329]:5432/mydb",
                "jdbc:postgresql://db.example.com:5432/",
                "jdbc:postgresql://localhost:5432/mydb?user=user&password=pass",
                "jdbc:postgresql://localhost/mydb?ssl=true",
                "jdbc:postgresql://localhost:5432/mydb?currentSchema=myschema",
                "jdbc:postgresql://db.example.com:5432/?user=user&password=pass&ssl=true",
                "jdbc:postgresql://[::1]:5432/mydb?ssl=true&currentSchema=myschema",
                "jdbc:postgresql://192.168.1.1:5432/mydb?user=user&password=pass",
                "jdbc:postgresql://db.example.com:5432/mydb?ssl=true",
                "jdbc:postgresql://[2001:db8::ff00:42:8329]:5432/mydb?user=user&password=pass",
                "jdbc:postgresql://localhost:5432,mydb.example.com:5432/mydb?ssl=true&currentSchema=myschema",
                "jdbc:postgresql://db.example.com:5432,backup.example.com:5433/mydb?user=user&password=pass&ssl=true",
                "jdbc:mysql://localhost:3306/database",
                "jdbc:mysql://localhost/database",
                "jdbc:mysql://localhost/",
                "jdbc:mysql://localhost:3306/",
                "jdbc:mysql://[::1]:3306/accounting",
                "jdbc:mysql://192.168.1.1:3306/",
                "jdbc:mysql://db.example.com:3306/",
                "jdbc:mysql://localhost:3306/mydb?user=user&password=pass",
                "jdbc:mysql://localhost/mydb?useSSL=true",
                "jdbc:mysql://localhost:3306/mydb?serverTimezone=UTC",
                "jdbc:mysql://db.example.com:3306/?user=user&password=pass&useSSL=true",
                "jdbc:mysql://[::1]:3306/mydb?useSSL=true&serverTimezone=UTC",
                "jdbc:mysql://192.168.1.1:3306/mydb?user=user&password=pass",
                "jdbc:mysql://db.example.com:3306/mydb?useSSL=true",
                "jdbc:mysql://[2001:db8::ff00:42:8329]:3306/mydb?user=user&password=pass",
                "jdbc:mysql://localhost:3306,mydb.example.com:3306/mydb?useSSL=true&serverTimezone=UTC",
                "jdbc:mysql://db.example.com:3306,backup.example.com:3306/mydb?user=user&password=pass&useSSL=true",
                "jdbc:mysql://primary.example.com:3306,secondary.example.com:3306/mydb",
                "jdbc:mysql://primary.example.com:3306,secondary.example.com:3306/mydb?useSSL=true",
                "jdbc:mysql://primary.example.com:3306,secondary.example.com:3306,tertiary.example.com:3306/mydb?user=user&password=pass",
                "jdbc:mysql://address=(protocol=tcp)(host=localhost)(port=3306)/database",
                "jdbc:mysql://address=(protocol=tcp)(host=127.0.0.1)(port=3306)/mydb?user=user&password=pass",
                "jdbc:mysql://address=(protocol=tcp)(host=db.example.com)(port=3306)/mydb?useSSL=true",
                "jdbc:mysql://address=(protocol=tcp)(host=192.168.1.1)(port=3306)/?user=user&password=pass",
                "jdbc:mysql://address=(protocol=tcp)(host=[::1])(port=3306)/mydb?useSSL=true",
                "jdbc:mysql://address=(protocol=tcp)(host=db.example.com)(port=3306)/?useSSL=true&serverTimezone=UTC",
                "jdbc:mysql://address=(protocol=tcp)(host=myhost)(port=3306)/mydb?user=user&password=pass&useSSL=true",
                "jdbc:mysql://address=(protocol=tcp)(host=myhost)(port=3306),address=(protocol=tcp)(host=backuphost)(port=3306)/mydb?useSSL=true",
                "jdbc:mysql://address=(protocol=tcp)(host=primary-host)(port=3306),address=(protocol=tcp)(host=secondary-host)(port=3306)/mydb?user=user&password=pass",
                "jdbc:oracle:thin:@localhost:1521:orcl",
                "jdbc:oracle:thin:@localhost:1521/service",
                "jdbc:oracle:thin:@localhost:1521/",
                "jdbc:oracle:thin:@localhost:1521:xe",
                "jdbc:oracle:thin:@//myhost:1521/orcl",
                "jdbc:oracle:thin:@//myhost:1521/service",
                "jdbc:oracle:thin:@//localhost:1521/",
                "jdbc:oracle:thin:@myhost:1521:myservicename",
                "jdbc:oracle:thin:@//myhost:1521:orcl?oracle.net.CONNECT_TIMEOUT=15000",
                "jdbc:oracle:thin:@(DESCRIPTION=(ADDRESS=(PROTOCOL=TCP)(HOST=myhost)(PORT=1521))(CONNECT_DATA=(SERVER=DEDICATED)(SERVICE_NAME=myservice)))",
                "jdbc:oracle:thin:@(DESCRIPTION=(ADDRESS_LIST=(ADDRESS=(PROTOCOL=TCP)(HOST=primary-host)(PORT=1521))(ADDRESS=(PROTOCOL=TCP)(HOST=secondary-host)(PORT=1521)))(CONNECT_DATA=(SERVICE_NAME=mydb)))",
                "jdbc:oracle:thin:@(DESCRIPTION=(ADDRESS=(PROTOCOL=TCP)(HOST=myhost)(PORT=1521))(CONNECT_DATA=(SERVICE_NAME=myservice))(SECURITY=(SSL_SERVER_CERT_DN=\"CN=myhost, OU=MyUnit, O=MyOrg, L=MyCity, ST=MyState, C=MyCountry\")))",
                "jdbc:oracle:thin:@(DESCRIPTION=(ADDRESS=(PROTOCOL=TCP)(HOST=myhost)(PORT=1521))(CONNECT_DATA=(SERVICE_NAME=myservice))(CONNECT_TIMEOUT=5000)(RETRY_COUNT=3))",
                "jdbc:oracle:thin:@(DESCRIPTION=(ADDRESS_LIST=(LOAD_BALANCE=ON)(ADDRESS=(PROTOCOL=TCP)(HOST=host1)(PORT=1521))(ADDRESS=(PROTOCOL=TCP)(HOST=host2)(PORT=1521)))(CONNECT_DATA=(SERVICE_NAME=myservice)))",
                "jdbc:oracle:thin:@(DESCRIPTION=(LOAD_BALANCE=YES)(FAILOVER=ON)(ADDRESS=(PROTOCOL=TCP)(HOST=host1)(PORT=1521))(ADDRESS=(PROTOCOL=TCP)(HOST=host2)(PORT=1521))(CONNECT_DATA=(SERVICE_NAME=myservice)))",
                "jdbc:oracle:thin:@//primary-host:1521/mydb,secondary-host:1521/mydb",
                "jdbc:oracle:thin:@(DESCRIPTION=(ADDRESS_LIST=(ADDRESS=(PROTOCOL=TCP)(HOST=myhost)(PORT=1521))(ADDRESS=(PROTOCOL=TCP)(HOST=backuphost)(PORT=1521)))(CONNECT_DATA=(SERVICE_NAME=myservice)))",
                "jdbc:oracle:thin:@(DESCRIPTION=(ADDRESS=(PROTOCOL=TCP)(HOST=myhost)(PORT=1521))(CONNECT_DATA=(SERVICE_NAME=myservice))(LOAD_BALANCE=YES))",
                "jdbc:oracle:thin:@(DESCRIPTION=(ADDRESS_LIST=(LOAD_BALANCE=ON)(ADDRESS=(PROTOCOL=TCP)(HOST=host1)(PORT=1521))(ADDRESS=(PROTOCOL=TCP)(HOST=host2)(PORT=1521)))(CONNECT_DATA=(SERVICE_NAME=myservice))(FAILOVER=ON))",
                "jdbc:oracle:thin:@//localhost:1521/mydb?oracle.net.CONNECT_TIMEOUT=15000&oracle.jdbc.ReadTimeout=30000"
        };


        for (int i = 0; i < url.length; i++) {
            try {
                DatabaseData db = dbParserFactory.getParsed(url[i]);

                System.out.println("-------------------------------------");
                System.out.println("----- Test for index " + i + " ------");
                System.out.println(db.printAll());
                System.out.println("----- End of test for " + i + " -----");
                System.out.println("-------------------------------------");
                System.out.println();
            } catch (Exception e) {
                System.err.println("Error processing URL at index " + i + ": " + e.getMessage());
                e.printStackTrace(); // Print full stack trace for debugging
            }
        }
    }
}