public class Day3LoopsControlStatements {
    /**
     * DAY 3: LOOPS & CONTROL STATEMENTS
     * This program covers every detail of:
     * 1. For Loop (Simple & Nested)
     * 2. While Loop
     * 3. Do-While Loop
     * 4. Break Statement
     * 5. Continue Statement
     */

        public static void main(String[] args) {

            // --- 1. FOR LOOP (When you know exactly how many times to repeat) ---
            // Syntax: for(initialization; condition; increment/decrement)
            System.out.println("--- 1. Simple For Loop (Printing 1 to 3) ---");
            for (int i = 1; i <= 3; i++) {
                System.out.println("Iteration: " + i);
            }

            //for loop in collections
            String[] cars ={"BMW","TATA","XUV"};
            for(String car: cars){
                System.out.println(car);
            }

            // --- 2. NESTED FOR LOOP (Loop inside a Loop) ---
            // Common for tables, matrices, or pattern printing
            System.out.println("\n--- 2. Nested For Loop (Creating a 2x3 Grid) ---");
            for (int row = 1; row <= 2; row++) {      // Outer Loop
                for (int col = 1; col <= 3; col++) {
                    System.out.print("R" + row + "C" + col + " ");  //R1C1  R1C3  --> R2C1  R2C2 R2C3
                }
                System.out.println(); // Moves to next line after inner loop finishes
            }


            // --- 3. WHILE LOOP (When you repeat based on a condition) ---
            // Syntax: while(condition) { code }
            System.out.println("\n--- 3. While Loop (Repeating while count < 3) ---");
            int count = 1;
            while (count <= 3) {
                System.out.println("While Count: " + count);
                count++; // Crucial: Updating variable to avoid Infinite Loop
            }


            // --- 4. DO-WHILE LOOP (Executes AT LEAST ONCE even if condition is false) ---
            // Syntax: do { code } while(condition);
            System.out.println("\n--- 4. Do-While Loop (Condition is false from start) ---");
            int x = 10;
            do {
                System.out.println("This prints once even though x is " + x);
                x++;
            } while (x < 5); // Condition fails here, but code already ran once


            // --- 5. CONTINUE STATEMENT (Skip current step) ---
            System.out.println("\n--- 5. For Loop with Continue (Skipping number 2) ---");
            for (int j = 1; j <= 4; j++) {
                if (j == 2) {
                    // Skips the rest of the loop for j=2 and jumps to j=3
                    continue;
                }
                System.out.println("Current value: " + j);
            }


            // --- 6. BREAK STATEMENT (Stop the loop completely) ---
            System.out.println("\n--- 6. For Loop with Break (Stopping at 3) ---");
            for (int k = 1; k <= 10; k++) {
                if (k == 3) {
                    // Terminates the loop immediately when k is 3
                    break;
                }
                System.out.println("Processing: " + k);
            }
            System.out.println("Loop exited due to break.");

        }
    }