import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.net.URI;

public class MySQLURLParser implements DbURLParser {
    private URI uri;
    private String host = "localhost";
    private int port = 3306;
    private String db = null;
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

    // Parse using regex for the "address-equals" and "key-value" form
    private void parseNonURI(String url) {
        // Extract and remove query parameters (everything after "?")
        String queryParams = "";
        int queryIndex = url.indexOf("?");
        if (queryIndex != -1) {
            queryParams = url.substring(queryIndex + 1);
            url = url.substring(0, queryIndex);
        }

        // Extract first HOST
        Pattern hostPattern = Pattern.compile("(?i)HOST=([^)]*)");
        Matcher hostMatcher = hostPattern.matcher(url);
        if (hostMatcher.find()) {
            host = hostMatcher.group(1);
            url = url.replaceFirst("(?i)HOST=" + Pattern.quote(host), "");
        }

        // Extract first PORT
        Pattern portPattern = Pattern.compile("(?i)PORT=(\\d+)");
        Matcher portMatcher = portPattern.matcher(url);
        if (portMatcher.find()) {
            port = Integer.parseInt(portMatcher.group(1));
            url = url.replaceFirst("(?i)PORT=" + port, "");
        }

        // Extract SERVICE_NAME
        Pattern dbPattern = Pattern.compile("/([^?/]+)$");
        Matcher dbMatcher = dbPattern.matcher(url);
        if (dbMatcher.find()) {
            db = dbMatcher.group(1);
            url = url.replaceFirst("/" + Pattern.quote(db) + "$", "");
        }

        // Extract all failover addresses
        Pattern failoverPattern = Pattern.compile("(?i)HOST=([^)]*).*?PORT=(\\d+)");
        Matcher failoverMatcher = failoverPattern.matcher(url);
        while (failoverMatcher.find()) {
            failovers.add(failoverMatcher.group(1) + ":" + failoverMatcher.group(2));
            url = url.replace(failoverMatcher.group(0), "");
        }

        // Extract properties before "?"
        Pattern propertiesPattern = Pattern.compile("(?i)(\\w+)=([^()]+)");
        Matcher propertiesMatcher = propertiesPattern.matcher(url);
        while (propertiesMatcher.find()) {
            properties.put(propertiesMatcher.group(1).toLowerCase(), propertiesMatcher.group(2));
        }

        // Extract query parameters after "?"
        Pattern queryParamsPattern = Pattern.compile("(?i)(\\w+)=([^&]+)");
        Matcher queryParamsMatcher = queryParamsPattern.matcher(queryParams);
        while (queryParamsMatcher.find()) {
            properties.put(queryParamsMatcher.group(1).toLowerCase(), queryParamsMatcher.group(2));
        }
    }

    @Override
    public MySQLProperties ParseURL(String url) {
        if(canHandleWithURI(url)) {
            try {
                parseWithURI(url);
            } catch (URISyntaxException e) {
                System.err.println("Invalid URI syntax: " + e.getInput() + ". Reason: " + e.getReason());
                e.printStackTrace();
            }
        } else {
            parseNonURI(url);
        }

        return new MySQLProperties(host, failovers.toArray(new String[failovers.size()]), port, db, properties);
    }
}
