import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.*;
import java.net.InetSocketAddress;
import java.util.Map;
import java.util.List;

/**
 * RAW HTTP SERVER - Shows exactly what arrives from the client
 *
 * Think of this server as a "letter receiver" that opens every letter
 * and shows you exactly what's inside.
 */
public class RawServer {

    public static void main(String[] args) throws IOException {

        // ============================================================
        // STEP 1: Create a server listening on port 8080
        // ============================================================
        // This is like setting up a mailbox at address "localhost:8080"
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        // ============================================================
        // STEP 2: Define what happens when someone sends to "/api/companies"
        // ============================================================
        // This is like saying "if letter is addressed to /api/companies, do this..."
        server.createContext("/api/companies", new HttpHandler() {

            @Override
            public void handle(HttpExchange exchange) throws IOException {

                System.out.println("\n" + "=".repeat(60));
                System.out.println("INCOMING HTTP REQUEST - RAW VIEW");
                System.out.println("=".repeat(60));

                // --------------------------------------------------------
                // PART A: THE REQUEST LINE (First line of any HTTP request)
                // --------------------------------------------------------
                // Format: METHOD PATH HTTP_VERSION
                // Example: POST /api/companies HTTP/1.1
                System.out.println("\nREQUEST LINE:");
                System.out.println("   Method: " + exchange.getRequestMethod());  // GET, POST, PUT, DELETE
                System.out.println("   Path:   " + exchange.getRequestURI());     // /api/companies
                System.out.println("   From:   " + exchange.getRemoteAddress());  // Client's address

                // --------------------------------------------------------
                // PART B: THE HEADERS (Metadata about the request)
                // --------------------------------------------------------
                // Headers are like the "envelope" - they describe what's inside
                // Format: Header-Name: Header-Value
                System.out.println("\nREQUEST HEADERS:");
                System.out.println("   (These are like labels on an envelope)");
                System.out.println();

                // Loop through all headers and print them
                for (Map.Entry<String, List<String>> header : exchange.getRequestHeaders().entrySet()) {
                    String headerName = header.getKey();
                    String headerValue = String.join(", ", header.getValue());
                    System.out.println("   " + headerName + ": " + headerValue);
                }

                // --------------------------------------------------------
                // PART C: THE BODY (The actual content/data)
                // --------------------------------------------------------
                // The body is like the "letter inside the envelope"
                // For JSON APIs, this contains the JSON data
                System.out.println("\nREQUEST BODY (The actual JSON data):");

                // Read the raw bytes from the request
                InputStream inputStream = exchange.getRequestBody();
                String requestBody = new String(inputStream.readAllBytes());

                if (requestBody.isEmpty()) {
                    System.out.println("   (empty - no body sent)");
                } else {
                    System.out.println("   " + requestBody);
                }

                // --------------------------------------------------------
                // NOW WE CREATE THE RESPONSE
                // --------------------------------------------------------
                System.out.println("\n" + "=".repeat(60));
                System.out.println("OUTGOING HTTP RESPONSE - RAW VIEW");
                System.out.println("=".repeat(60));

                // --------------------------------------------------------
                // RESPONSE PART A: Status Code
                // --------------------------------------------------------
                // Common codes: 200 = OK, 404 = Not Found, 500 = Server Error
                int statusCode = 200;
                System.out.println("\nSTATUS CODE: " + statusCode + " (OK)");

                // --------------------------------------------------------
                // RESPONSE PART B: Response Headers
                // --------------------------------------------------------
                // Tell the client what type of data we're sending back
                System.out.println("\nRESPONSE HEADERS:");
                System.out.println("   Content-Type: application/json");
                exchange.getResponseHeaders().set("Content-Type", "application/json");

                // --------------------------------------------------------
                // RESPONSE PART C: Response Body (JSON)
                // --------------------------------------------------------
                // This is the actual data we send back

                // Building JSON manually so you can see the structure
                String jsonResponse = "{\n" +
                    "  \"companies\": [\n" +
                    "    {\n" +
                    "      \"companyCode\": \"US01\",\n" +
                    "      \"companyName\": \"US Company\",\n" +
                    "      \"country\": \"United States\"\n" +
                    "    },\n" +
                    "    {\n" +
                    "      \"companyCode\": \"UK01\",\n" +
                    "      \"companyName\": \"UK Company\",\n" +
                    "      \"country\": \"United Kingdom\"\n" +
                    "    }\n" +
                    "  ],\n" +
                    "  \"totalCount\": 2,\n" +
                    "  \"timestamp\": \"" + java.time.Instant.now().toString() + "\"\n" +
                    "}";

                System.out.println("\nRESPONSE BODY (JSON we're sending back):");
                System.out.println(jsonResponse);

                // --------------------------------------------------------
                // SEND THE RESPONSE
                // --------------------------------------------------------
                // sendResponseHeaders(statusCode, contentLength)
                byte[] responseBytes = jsonResponse.getBytes();
                exchange.sendResponseHeaders(statusCode, responseBytes.length);

                // Write the body
                OutputStream outputStream = exchange.getResponseBody();
                outputStream.write(responseBytes);
                outputStream.close();

                System.out.println("\nResponse sent!");
                System.out.println("=".repeat(60) + "\n");
            }
        });

        // ============================================================
        // STEP 3: Start the server
        // ============================================================
        server.setExecutor(null); // Use default executor
        server.start();

        System.out.println("Server started on http://localhost:8080");
        System.out.println("Endpoint available: POST http://localhost:8080/api/companies");
        System.out.println("\nWaiting for requests... (Run RawClient.java in another terminal)\n");
    }
}
