import java.util.Map;

public interface DatabaseData {
    String getScheme();
    String getHost();
    String getDbName();
    String getFailover(int index);
    String getPropValue(String prop);

    String[] getFailovers();

    Map<String, String> getProps();

    int getPort();
    int getPropCount();
    int getFailoverCount();

    boolean hasFailovers();
    boolean hasProps();

    String printAll();
}
