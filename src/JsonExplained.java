/**
 * JSON STRUCTURE EXPLAINED
 *
 * JSON = JavaScript Object Notation
 * It's just a text format for representing data - think of it as
 * a universal language that different systems can all understand.
 *
 * Before JSON, systems used XML which was verbose:
 *   <company><code>US01</code><name>US Company</name></company>
 *
 * JSON is simpler:
 *   {"code": "US01", "name": "US Company"}
 */
public class JsonExplained {

    public static void main(String[] args) {

        System.out.println("=".repeat(60));
        System.out.println("           JSON STRUCTURE TUTORIAL");
        System.out.println("=".repeat(60));

        // ============================================================
        // RULE 1: JSON Objects use curly braces { }
        // ============================================================
        System.out.println("\n");
        System.out.println("RULE 1: Objects use { }");
        System.out.println("-".repeat(50));
        System.out.println("An object is a collection of key-value pairs.");
        System.out.println("Think of it like a dictionary or a labeled box.");
        System.out.println("\nExample - A single company:");

        String simpleObject =
            "{\n" +
            "  \"companyCode\": \"US01\",\n" +
            "  \"companyName\": \"US Company\",\n" +
            "  \"employeeCount\": 500,\n" +
            "  \"isActive\": true\n" +
            "}";
        System.out.println(simpleObject);

        System.out.println("\nBreaking it down:");
        System.out.println("  { } = Start and end of object");
        System.out.println("  \"companyCode\" = Key (always in quotes)");
        System.out.println("  : = Separates key from value");
        System.out.println("  \"US01\" = String value (in quotes)");
        System.out.println("  500 = Number value (no quotes)");
        System.out.println("  true = Boolean value (no quotes)");
        System.out.println("  , = Separates each pair (no comma after last one!)");

        // ============================================================
        // RULE 2: JSON Arrays use square brackets [ ]
        // ============================================================
        System.out.println("\n");
        System.out.println("RULE 2: Arrays use [ ]");
        System.out.println("-".repeat(50));
        System.out.println("An array is a list of items.");
        System.out.println("Think of it like a numbered list.");
        System.out.println("\nExample - List of companies:");

        String arrayExample =
            "{\n" +
            "  \"companies\": [\n" +
            "    { \"code\": \"US01\", \"name\": \"US Company\" },\n" +
            "    { \"code\": \"UK01\", \"name\": \"UK Company\" },\n" +
            "    { \"code\": \"JP01\", \"name\": \"Japan Company\" }\n" +
            "  ]\n" +
            "}";
        System.out.println(arrayExample);

        System.out.println("\nBreaking it down:");
        System.out.println("  [ ] = Start and end of array");
        System.out.println("  Each item separated by comma");
        System.out.println("  Array can contain objects, strings, numbers, etc.");

        // ============================================================
        // RULE 3: Nesting - Objects inside Objects
        // ============================================================
        System.out.println("\n");
        System.out.println("RULE 3: Nesting (objects inside objects)");
        System.out.println("-".repeat(50));
        System.out.println("Objects can contain other objects.");
        System.out.println("Like folders inside folders.");
        System.out.println("\nExample - Company with address:");

        String nestedExample =
            "{\n" +
            "  \"company\": {\n" +
            "    \"code\": \"US01\",\n" +
            "    \"name\": \"US Company\",\n" +
            "    \"address\": {\n" +
            "      \"street\": \"123 Main St\",\n" +
            "      \"city\": \"New York\",\n" +
            "      \"zipCode\": \"10001\"\n" +
            "    },\n" +
            "    \"contacts\": [\n" +
            "      { \"name\": \"John\", \"role\": \"CEO\" },\n" +
            "      { \"name\": \"Jane\", \"role\": \"CFO\" }\n" +
            "    ]\n" +
            "  }\n" +
            "}";
        System.out.println(nestedExample);

        // ============================================================
        // REAL EXAMPLES FROM YOUR PROJECT
        // ============================================================
        System.out.println("\n");
        System.out.println("=".repeat(60));
        System.out.println("REAL EXAMPLES FROM BUDGET-LEASING COMMUNICATION");
        System.out.println("=".repeat(60));

        // Example 1: Budget -> Leasing Request
        System.out.println("\n");
        System.out.println("REQUEST: Budget system asking for company list");
        System.out.println("-".repeat(50));

        String request1 =
            "{\n" +
            "  \"companyCode\": \"ALL\",\n" +
            "  \"includeInactive\": false\n" +
            "}";
        System.out.println(request1);

        System.out.println("\nSimple request with:");
        System.out.println("  Which companies to get (\"ALL\")");
        System.out.println("  Whether to include inactive ones (false)");

        // Example 2: Leasing -> Budget Response
        System.out.println("\n");
        System.out.println("RESPONSE: Leasing system returning company list");
        System.out.println("-".repeat(50));

        String response1 =
            "{\n" +
            "  \"success\": true,\n" +
            "  \"data\": {\n" +
            "    \"companies\": [\n" +
            "      {\n" +
            "        \"companyCode\": \"US01\",\n" +
            "        \"companyName\": \"US Company\",\n" +
            "        \"currency\": \"USD\"\n" +
            "      },\n" +
            "      {\n" +
            "        \"companyCode\": \"UK01\",\n" +
            "        \"companyName\": \"UK Company\",\n" +
            "        \"currency\": \"GBP\"\n" +
            "      }\n" +
            "    ],\n" +
            "    \"totalCount\": 2\n" +
            "  },\n" +
            "  \"timestamp\": \"2024-01-15T10:30:00Z\"\n" +
            "}";
        System.out.println(response1);

        // Example 3: Expense Posting
        System.out.println("\n");
        System.out.println("REQUEST: Leasing posting an expense to Budget");
        System.out.println("-".repeat(50));

        String expenseRequest =
            "{\n" +
            "  \"budgetId\": \"BUD-2024-001\",\n" +
            "  \"expense\": {\n" +
            "    \"amount\": 5000.00,\n" +
            "    \"currency\": \"USD\",\n" +
            "    \"description\": \"Monthly office lease\",\n" +
            "    \"category\": \"LEASE\",\n" +
            "    \"date\": \"2024-01-15\"\n" +
            "  },\n" +
            "  \"department\": {\n" +
            "    \"code\": \"IT\",\n" +
            "    \"costCenter\": \"CC-1001\"\n" +
            "  }\n" +
            "}";
        System.out.println(expenseRequest);

        System.out.println("\n");
        System.out.println("RESPONSE: Budget system confirming the expense");
        System.out.println("-".repeat(50));

        String expenseResponse =
            "{\n" +
            "  \"success\": true,\n" +
            "  \"transactionId\": \"TXN-2024-00123\",\n" +
            "  \"budget\": {\n" +
            "    \"budgetId\": \"BUD-2024-001\",\n" +
            "    \"originalAmount\": 500000.00,\n" +
            "    \"spentAmount\": 5000.00,\n" +
            "    \"remainingAmount\": 495000.00\n" +
            "  },\n" +
            "  \"message\": \"Expense posted successfully\"\n" +
            "}";
        System.out.println(expenseResponse);

        // ============================================================
        // COMMON MISTAKES
        // ============================================================
        System.out.println("\n");
        System.out.println("=".repeat(60));
        System.out.println("COMMON JSON MISTAKES TO AVOID");
        System.out.println("=".repeat(60));
        System.out.println();
        System.out.println("WRONG: Single quotes for strings");
        System.out.println("       { 'name': 'John' }           X");
        System.out.println("       { \"name\": \"John\" }           OK");
        System.out.println();
        System.out.println("WRONG: Trailing comma after last item");
        System.out.println("       { \"a\": 1, \"b\": 2, }          X");
        System.out.println("       { \"a\": 1, \"b\": 2 }           OK");
        System.out.println();
        System.out.println("WRONG: Unquoted keys");
        System.out.println("       { name: \"John\" }             X");
        System.out.println("       { \"name\": \"John\" }           OK");
        System.out.println();
        System.out.println("WRONG: Comments (JSON doesn't allow them!)");
        System.out.println("       { \"name\": \"John\" // comment } X");
        System.out.println();
        System.out.println("WRONG: Using undefined or NaN");
        System.out.println("       { \"value\": undefined }        X");
        System.out.println("       { \"value\": null }             OK");

        // ============================================================
        // DATA TYPES SUMMARY
        // ============================================================
        System.out.println("\n");
        System.out.println("=".repeat(60));
        System.out.println("JSON DATA TYPES SUMMARY");
        System.out.println("=".repeat(60));
        System.out.println();
        System.out.println("Type        | Example              | Notes");
        System.out.println("------------|----------------------|-------------------------");
        System.out.println("String      | \"hello\"              | Always double quotes");
        System.out.println("Number      | 42 or 3.14           | No quotes, can be decimal");
        System.out.println("Boolean     | true or false        | Lowercase, no quotes");
        System.out.println("Null        | null                 | Lowercase, no quotes");
        System.out.println("Object      | {\"key\": \"value\"}     | Curly braces");
        System.out.println("Array       | [1, 2, 3]            | Square brackets");
        System.out.println();
    }
}
