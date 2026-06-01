import java.io.*;
import java.util.*;

public class Main {

    static Map<String, String> corpus = new HashMap<>();

    // Load corpus
    public static void loadCorpus(String filePath) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader(filePath));
        String line;
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(":");
            if (parts.length == 2) {
                corpus.put(parts[0].trim().toLowerCase(), parts[1].trim());
            }
        }
        br.close();
    }

    // Detect request type
    public static String getRequestType(String query) {
        query = query.toLowerCase();

        if (query.contains("password") || query.contains("login"))
            return "account_issue";
        else if (query.contains("charged") || query.contains("billing"))
            return "billing_issue";
        else if (query.contains("fraud") || query.contains("hack"))
            return "fraud_issue";

        return "general_query";
    }

    // Detect product
    public static String getProduct(String query) {
        query = query.toLowerCase();

        if (query.contains("visa"))
            return "Visa";
        else if (query.contains("claude"))
            return "Claude";

        return "HackerRank"; // default
    }

    // Decide action
    public static String getAction(String requestType) {
        if (requestType.equals("fraud_issue") || requestType.equals("billing_issue"))
            return "escalate";

        return "reply";
    }

    // Retrieve response from corpus
    public static String getResponse(String query) {
        query = query.toLowerCase();

        for (String key : corpus.keySet()) {
            if (query.contains(key)) {
                return corpus.get(key);
            }
        }
        return "Please refer to support documentation.";
    }

    public static void main(String[] args) {
        try {
            loadCorpus("data/corpus.txt");

            BufferedReader br = new BufferedReader(new FileReader("data/support_issues.csv"));
            BufferedWriter writer = new BufferedWriter(new FileWriter("output.csv"));
            BufferedWriter log = new BufferedWriter(new FileWriter("log.txt"));

            writer.write("ticket_id,request_type,product_area,action,response\n");

            String line = br.readLine(); // skip header

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",", 2);

                String ticketId = parts[0];
                String query = parts[1];

                String requestType = getRequestType(query);
                String product = getProduct(query);
                String action = getAction(requestType);
                String response = getResponse(query);

                writer.write(ticketId + "," + requestType + "," + product + "," + action + "," + response + "\n");

                log.write("Processed Ticket ID: " + ticketId + "\n");
            }

            br.close();
            writer.close();
            log.close();

            System.out.println("✅ Processing Complete! Check output.csv");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}