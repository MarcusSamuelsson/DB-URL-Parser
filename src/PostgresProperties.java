import java.util.List;
import java.util.Map;

public class PostgresProperties implements DatabaseData {
    private static final String scheme = "postgresql";
    private String host;
    private List<String> failovers;
    private int port;
    private String db;
    private Map<String, String> props;

    public PostgresProperties(String host, List<String> failovers, int port, String db, Map<String, String> props) {
        this.host = host;
        this.failovers = failovers;
        this.port = port;
        this.db = db;
        this.props = props;
    }

    @Override
    public String getScheme() {
        return scheme;
    }

    @Override
    public String getHost() {
        return host;
    }

    @Override
    public String getFailover(int index) {
        if (index < 0 || index >= failovers.size()) {
            throw new ArrayIndexOutOfBoundsException("Index out of bounds: " + index);
        }

        return failovers.get(index);
    }

    @Override
    public List<String> getFailovers() {
        return failovers;
    }

    @Override
    public String getPropValue(String prop) {
        if (!props.containsKey(prop)) {
            throw new NullPointerException("Property not found: " + prop);
        }

        return props.get(prop);
    }

    @Override
    public Map<String, String> getProps() {
        return props;
    }

    @Override
    public int getPort() {
        return port;
    }

    @Override
    public String getDbName() {
        return db;
    }

    @Override
    public int getPropCount() {
        return props.size();
    }

    @Override
    public int getFailoverCount() {
        return failovers.size();
    }

    @Override
    public boolean hasFailovers() {
        return failovers.size() > 0;
    }

    @Override
    public boolean hasProps() {
        return props.size() > 0;
    }

    @Override
    public String printAll() {
        StringBuilder sb = new StringBuilder();
        sb.append("Scheme: ").append(scheme).append("\n");
        sb.append("Host: ").append(host).append("\n");
        sb.append("Failovers: ");
        if (getFailoverCount() > 0) {
            for (String failover : failovers) {
                sb.append(failover).append(" ");
            }
        } else {
            sb.append("None");
        }
        sb.append("\n");
        sb.append("Port: ").append(port).append("\n");
        sb.append("Database: ").append(db).append("\n");
        sb.append("Properties: \n");
        if (getPropCount() > 0) {
            for (Map.Entry<String, String> entry : props.entrySet()) {
                sb.append("  ").append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
            }
        } else {
            sb.append("None");
        }

        return sb.toString();
    }

    @Override
    public void setHost(String host) {
        this.host = host;
    }

    @Override
    public void setDbName(String dbName) {
        this.db = dbName;
    }

    @Override
    public void setFailover(int index, String failover) {
        this.failovers.set(index, failover);
    }

    @Override
    public void setPropValue(String prop, String value) {
        this.props.put(prop, value);
    }

    @Override
    public void setPort(int port) {
        this.port = port;
    }

    @Override
    public void addFailover(String failover) {
        this.failovers.add(failover);
    }

    @Override
    public void addProp(String prop, String value) {
        this.props.put(prop, value);
    }

    @Override
    public void removeFailover(int index) {
        if (index < 0 || index >= failovers.size()) {
            throw new ArrayIndexOutOfBoundsException("Index out of bounds: " + index);
        }
        this.failovers.remove(index);
    }

    @Override
    public void removeProp(String prop) {
        if (!props.containsKey(prop)) {
            throw new NullPointerException("Property not found: " + prop);
        }
        this.props.remove(prop);
    }
}
