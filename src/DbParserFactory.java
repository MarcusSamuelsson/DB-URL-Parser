public class DbParserFactory {
    public static DbURLParser getParser(String url) throws IllegalAccessException {
        String[] urlSplit = url.split(":");

        switch (urlSplit[1]) {
            case "postgresql":
                return new PostgresURLParser();
            case "mysql":
                return new MySQLURLParser();
            case "oracle":
                switch (urlSplit[2]) {
                    case "thin":
                        return new OracleURLParser();

                    default:
                        throw new IllegalAccessException("Unsupported oracle type");
                }


            default:
                throw new IllegalAccessException("Unsupported database type");
        }
    }
}
