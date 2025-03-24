import java.util.Map;

public class DatabaseURLParser {
    private String url;
    private DbURLParser parser;
    private DatabaseData dbProps;

    public DatabaseURLParser(String url) throws IllegalAccessException {
        this.url = url;
        this.parser = DbParserFactory.getParser(url); // Grabs the relevant parser from the factory
        this.dbProps = this.parser.ParseURL(url); // Parse the URL and set the new object as dbProps
    }

    public String getRawURL() {
        return url;
    }

    public String getScheme() {
        return dbProps.getScheme();
    }

    public String getHost() {
        return dbProps.getHost();
    }

    public int getPort() {
        return dbProps.getPort();
    }

    public String getDB() {
        return dbProps.getDbName();
    }

    public String getFailover(int index) {
        try {
            return dbProps.getFailover(index);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.err.println("Failed to get failover: " + e.getMessage());
        }

        return null;
    }

    public String[] getFailovers() {
        return dbProps.getFailovers();
    }

    public String getProp(String prop) {
        try {
            return dbProps.getPropValue(prop.toLowerCase());
        } catch (NullPointerException e) {
            System.err.println("Failed to get property value: " + e.getMessage());
        }

        return null;
    }

    public Map<String, String> getProps() {
        return dbProps.getProps();
    }

    public int getPropCount() {
        return dbProps.getPropCount();
    }

    public int getFailoverCount() {
        return dbProps.getFailoverCount();
    }

    public boolean hasFailovers() {
        return dbProps.hasFailovers();
    }

    public boolean hasProps() {
        return dbProps.hasProps();
    }

    public DatabaseData getDbProps (){
        return dbProps;
    }

    public String printAll() {
        return dbProps.printAll();
    }
}
