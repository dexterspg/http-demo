import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

/**
 * RAW HTTP CLIENT - Shows exactly what we send and receive
 *
 * Think of this as writing a letter, putting it in an envelope,
 * and then opening the response letter.
 */
public class RawClient {

    public static void main(String[] args) throws Exception {

        System.out.println("\n" + "=".repeat(60));
        System.out.println("BUILDING HTTP REQUEST - Step by Step");
        System.out.println("=".repeat(60));

        // ============================================================
        // STEP 1: Create the JSON body (the "letter content")
        // ============================================================
        System.out.println("\nSTEP 1: Creating JSON body (the data we want to send)");
        System.out.println();

        // This is the JSON we're sending - it's just a STRING!
        // JSON format rules:
        //   - Objects use { }
        //   - Arrays use [ ]
        //   - Key-value pairs use "key": "value"
        //   - Strings must be in double quotes
        //   - Numbers don't need quotes
        //   - Boolean: true or false (no quotes)

        String jsonBody = "{\n" +
            "  \"companyCode\": \"ALL\",\n" +
            "  \"includeInactive\": false,\n" +
            "  \"filters\": {\n" +
            "    \"country\": \"US\",\n" +
            "    \"year\": 2024\n" +
            "  }\n" +
            "}";

        System.out.println("   JSON we're sending:");
        System.out.println("   " + "-".repeat(40));
        // Print each line with indentation
        for (String line : jsonBody.split("\n")) {
            System.out.println("   " + line);
        }
        System.out.println("   " + "-".repeat(40));

        // ============================================================
        // STEP 2: Build the HTTP Request (the "envelope + letter")
        // ============================================================
        System.out.println("\nSTEP 2: Building HTTP request (envelope + headers)");
        System.out.println();

        HttpRequest request = HttpRequest.newBuilder()

            // --- THE URL (Where we're sending the request) ---
            // Format: http://host:port/path
            .uri(URI.create("http://localhost:8080/api/companies"))

            // --- THE METHOD (What action we want) ---
            // GET    = "Give me data"
            // POST   = "Here's new data, process it"
            // PUT    = "Update this existing data"
            // DELETE = "Remove this data"
            .POST(HttpRequest.BodyPublishers.ofString(jsonBody))

            // --- THE HEADERS (Metadata about our request) ---
            // Content-Type: Tells server what format our body is in
            .header("Content-Type", "application/json")

            // Accept: Tells server what format we want the response in
            .header("Accept", "application/json")

            // Custom authentication headers (like in your project)
            .header("j_username", "budget_service")
            .header("j_token", "abc123xyz789")
            .header("j_role", "DEMO_POWER")

            // Custom header to identify our application
            .header("X-Client-App", "BudgetSystem")

            // Timeout: How long to wait before giving up
            .timeout(Duration.ofSeconds(30))

            .build();

        // Show what we built
        System.out.println("   Request URL:    " + request.uri());
        System.out.println("   Request Method: " + request.method());
        System.out.println();
        System.out.println("   Request Headers (the envelope labels):");
        request.headers().map().forEach((name, values) -> {
            System.out.println("      " + name + ": " + String.join(", ", values));
        });

        // ============================================================
        // WHAT THE RAW HTTP REQUEST LOOKS LIKE ON THE WIRE
        // ============================================================
        System.out.println("\nSTEP 3: What actually gets sent over the network");
        System.out.println("   (This is the raw text that travels through the internet)");
        System.out.println();
        System.out.println("   " + "-".repeat(50));

        // This is approximately what the raw HTTP looks like
        String rawHttpRequest =
            "   POST /api/companies HTTP/1.1\n" +
            "   Host: localhost:8080\n" +
            "   Content-Type: application/json\n" +
            "   Accept: application/json\n" +
            "   j_username: budget_service\n" +
            "   j_token: abc123xyz789\n" +
            "   j_role: DEMO_POWER\n" +
            "   X-Client-App: BudgetSystem\n" +
            "   Content-Length: " + jsonBody.length() + "\n" +
            "\n" +
            "   " + jsonBody.trim().replace("\n", "\n   ");

        System.out.println(rawHttpRequest);
        System.out.println("   " + "-".repeat(50));

        // ============================================================
        // STEP 4: Send the request and get response
        // ============================================================
        System.out.println("\nSTEP 4: Sending request...\n");

        HttpClient client = HttpClient.newHttpClient();

        try {
            HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()  // We want the response as a String
            );

            System.out.println("=".repeat(60));
            System.out.println("RECEIVED HTTP RESPONSE");
            System.out.println("=".repeat(60));

            // --------------------------------------------------------
            // RESPONSE STATUS
            // --------------------------------------------------------
            System.out.println("\nStatus Code: " + response.statusCode());
            System.out.println("   Meaning: " + getStatusMeaning(response.statusCode()));

            // --------------------------------------------------------
            // RESPONSE HEADERS
            // --------------------------------------------------------
            System.out.println("\nResponse Headers:");
            response.headers().map().forEach((name, values) -> {
                System.out.println("   " + name + ": " + String.join(", ", values));
            });

            // --------------------------------------------------------
            // RESPONSE BODY (The JSON data we received)
            // --------------------------------------------------------
            System.out.println("\nResponse Body (JSON data received):");
            System.out.println("   " + "-".repeat(40));

            String responseBody = response.body();
            for (String line : responseBody.split("\n")) {
                System.out.println("   " + line);
            }
            System.out.println("   " + "-".repeat(40));

            // ============================================================
            // WHAT THE RAW HTTP RESPONSE LOOKS LIKE
            // ============================================================
            System.out.println("\nWhat the raw HTTP response looked like:");
            System.out.println("   " + "-".repeat(50));

            String rawHttpResponse =
                "   HTTP/1.1 200 OK\n" +
                "   Content-Type: application/json\n" +
                "   Content-Length: " + responseBody.length() + "\n" +
                "\n" +
                "   " + responseBody.trim().replace("\n", "\n   ");

            System.out.println(rawHttpResponse);
            System.out.println("   " + "-".repeat(50));

        } catch (java.net.ConnectException e) {
            System.out.println("ERROR: Could not connect to server!");
            System.out.println("   Make sure RawServer is running first.");
            System.out.println("   Run: java RawServer.java");
        }

        System.out.println("\nDemo complete!\n");
    }

    /**
     * Helper method to explain HTTP status codes
     */
    private static String getStatusMeaning(int code) {
        switch (code) {
            case 200: return "OK - Request successful";
            case 201: return "Created - New resource was created";
            case 400: return "Bad Request - Server didn't understand our request";
            case 401: return "Unauthorized - Need to login first";
            case 403: return "Forbidden - Not allowed to access this";
            case 404: return "Not Found - The resource doesn't exist";
            case 500: return "Internal Server Error - Something broke on server";
            default: return "Unknown status code";
        }
    }
}
