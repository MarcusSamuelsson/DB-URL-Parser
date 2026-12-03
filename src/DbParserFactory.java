public class DbParserFactory {
    public static DatabaseData getParsed(String url) throws IllegalAccessException {
        String[] urlSplit = url.split(":");

        switch (urlSplit[1]) {
            case "postgresql":
                return new PostgresURLParser().parseURL(url);
            case "mysql":
                return new MySQLURLParser().parseURL(url);
            case "oracle":
                switch (urlSplit[2]) {
                    case "thin":
                        return new OracleURLParser().parseURL(url);

                    default:
                        throw new IllegalAccessException("Unsupported oracle type");
                }


            default:
                throw new IllegalAccessException("Unsupported database type");
        }
    }
}
