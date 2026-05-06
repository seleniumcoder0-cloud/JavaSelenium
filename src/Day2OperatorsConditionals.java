public class Day2OperatorsConditionals {

    /**
     * DAY 2: OPERATORS & CONTROL STATEMENTS
     * This program covers:
     * 1. Unary Operators (++, --)
     * 2. Arithmetic & Modulus (%)
     * 3. Relational (==, !=, <, >) & Logical (&&, ||, !)
     * 4. Ternary Operator (Condition ? True : False)
     * 5. If-Else and Nested If-Else
     * 6. Switch Case with Break and Default
     */

    public static void main(String[] args) {

        // --- 1. UNARY OPERATORS (++, --) ---
        int lives = 3;
        int x=2;
        //lives++;  Increment: Increases value by 1 (lives becomes 4)
        System.out.println("Lives Post Increment: " + lives++); //4
        System.out.println("Lives Pre Increment: " + ++lives); //5

       // lives--;  Decrement: Decreases value by 1 (lives becomes 3 again)
        System.out.println("Lives Post Decrement: " + x--); //1
        System.out.println("Lives Pre Decrement: " + --x); //0


        // --- 2. ARITHMETIC & MODULUS (%) ---
        int totalApples = 10;
        int basketSize = 3;
        // Modulus (%) gives the REMAINDER of a division
        int leftOver = totalApples % basketSize; // 10 divided by 3 leaves a remainder of 1
        System.out.println("Remaining apples after packing: " + leftOver);


        // --- 3. RELATIONAL & LOGICAL OPERATORS ---
        int age = 20;
        boolean hasVoterCard = true;

        // Logical AND (&&): Both conditions must be true
        // Relational (>=): Checks if age is greater than or equal to 18
        if (age >= 18 && hasVoterCard == true) {
            System.out.println("Status: You are a valid voter.");
        }


        // --- 4. NESTED IF-ELSE (Condition inside a Condition) ---
        int atmPin = 1236;
        double accountBalance = 5000.0;
        double withdrawalAmount = 2000.0;

        if (atmPin == 1234) { // Outer If: Check PIN first
            System.out.println("Error: Incorrect PIN entered");
        } else if (atmPin == 1235) {
            System.out.println("Error: Incorrect PIN entered.");
        } else if (atmPin == 1236) {
            if (accountBalance >= withdrawalAmount) { // Inner If: Check Balance second
                System.out.println("Success: Please collect your cash.");
            } else {
                System.out.println("Error: Insufficient funds.");
            }
        } else {
            System.out.println("Error: Incorrect PIN entered.");
        }


        // --- 5. TERNARY OPERATOR (Short-hand If-Else) ---
        int marks = 45;
        // Syntax: (Condition) ? "Value if True" : "Value if False"
        String result = (marks >= 35) ? "Pass" : "Fail";
        System.out.println("Examination Result: " + result);


        // --- 6. SWITCH CASE (Selection from Options) ---
        String Name = "Mahesh";

        System.out.println("\n--- ATM Menu ---");
        switch (Name) {
            case "Subbu":
                System.out.println("Action: Withdraw Cash selected.");
                break; // 'break' stops the switch so other cases don't run
            case "Mahesh":
                System.out.println("Action: Balance Enquiry selected.");
                break;
               default:
                // 'default' runs if none of the cases (1, 2, or 3) match
                System.out.println("Action: Invalid choice entered.");
        }


        // --- 7. LOGICAL NOT (!) & OR (||) ---
        boolean isRainy = false;
        boolean hasUmbrella = true;

        // Logical NOT (!) reverses the value (true becomes false)
        // Logical OR (||) is true if AT LEAST ONE condition is true
        if (!isRainy || hasUmbrella) {
            System.out.println("\nTravel Advice: You can go outside.");
        }

    }
}