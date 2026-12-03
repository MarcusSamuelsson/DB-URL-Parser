import java.util.List;
import java.util.Map;

public interface DatabaseData {
    String getScheme();
    String getHost();
    String getDbName();
    String getFailover(int index);
    String getPropValue(String prop);

    List<String> getFailovers();

    Map<String, String> getProps();

    int getPort();
    int getPropCount();
    int getFailoverCount();

    boolean hasFailovers();
    boolean hasProps();

    String printAll();

    void setHost(String host);
    void setDbName(String dbName);
    void setFailover(int index, String failover);
    void setPropValue(String prop, String value);
    void setPort(int port);

    void addFailover(String failover);
    void addProp(String prop, String value);
    void removeFailover(int index);
    void removeProp(String prop);
}
