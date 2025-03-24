import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.net.URI;

public class PostgresURLParser implements DbURLParser {
    private URI uri;
    private String host = "localhost";
    private int port = 5432;
    private String db = "postgres";
    private Map<String, String> properties = new HashMap<>();
    private List<String> failovers = new ArrayList<>();

    private boolean canHandleWithURI(String url) {
        // Check if the URL is in a format that can be handled by URI.create()
        return !url.matches(".*\\(.*\\).*");
    }

    // Parse using the java.net.URI instead of just regex
    private void parseWithURI(String url) throws URISyntaxException {
        String cleanURI = url.substring(5);

        // Regex to extract the first host and port
        Pattern pattern = Pattern.compile("//([^/,]+)(.*)/");
        Matcher matcher = pattern.matcher(cleanURI);

        String failoverAddresses = "";
        if (matcher.find()) {
            failoverAddresses = matcher.group(2);

            if(!failoverAddresses.equals("")) {
                cleanURI = cleanURI.replace(failoverAddresses, "");
                failoverAddresses = failoverAddresses.substring(1);
            }
        }

        String[] failoverList = new String[0];

        // Split the failover addresses
        if(!failoverAddresses.equals(""))
            failoverList = failoverAddresses.split(",");

        for (String failover : failoverList) {
            failovers.add(failover);
        }

        uri = URI.create(cleanURI);

        if (uri.getHost() != null) {
            host = uri.getHost();
        }

        if (uri.getPort() != -1) {
            port = uri.getPort();
        }

        if (uri.getPath() != null && !uri.getPath().equals("/")) {
            db = uri.getPath().substring(1);
        }

        String query = uri.getQuery();
        if (query != null) {
            String[] queryPairs = query.split("&");
            for (String queryPair : queryPairs) {
                String[] querySplit = queryPair.split("=");
                properties.put(querySplit[0], querySplit[1]);
            }
        }
    }

    @Override
    public PostgresProperties ParseURL(String url) {
        if(canHandleWithURI(url)) {
            try {
                parseWithURI(url);
            } catch (URISyntaxException e) {
                System.err.println("Invalid URI syntax: " + e.getInput() + ". Reason: " + e.getReason());
                e.printStackTrace();
            }
        }

        return new PostgresProperties(host, failovers.toArray(new String[failovers.size()]), port, db, properties);
    }
}