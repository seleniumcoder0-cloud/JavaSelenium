// Step 1: Importing required classes
import java.util.Scanner;    // For Keyboard Input
import java.util.ArrayList;  // To show Wrapper Classes in Collections

/**
 * TOPICS COVERED:
 * 1. Architecture (JDK, JRE, JVM) - Explained in Comments
 * 2. Variables: Static, Instance, Local
 * 3. Variable Shadowing & 'this' keyword
 * 4. Data Types (Primitive & Non-Primitive)
 * 5. Type Casting (Widening & Narrowing)
 * 6. Wrapper Classes (Autoboxing & Unboxing)
 * 7. Scanner Class for User Input
 */

    public class Day1VariablesDatatypes {
    // --- STATIC VARIABLE (Stored in Static Area Memory) ---
    // Only one copy exists for the whole class (Same for all users, like a Bank Name)
    static String bankName = "SBI Global Bank";

    // --- INSTANCE VARIABLES (Stored in Heap Memory) ---
    // Created when an object is made. Unique for every user.
    String accountHolder; // Default value: null
    double balance;       // Default value: 0.0

    // Method to explain Shadowing and the 'this' keyword
    public void updateAccount(String accountHolder, double balance) {
        // Here 'accountHolder' is a Local Variable (Shadowing occurs)
        // 'this.accountHolder' refers to the Instance Variable above

        this.accountHolder = accountHolder; // Using 'this' to pass data into the Instance variable
        this.balance = balance+11;

        System.out.println("\n[System] Account Updated for: " + this.balance);
    }

    public static void main(String[] args) {

        // --- 1. SCANNER CLASS (For Input) ---
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Welcome to " + bankName + " ===");

        System.out.print("Enter Name: ");
        String nameInput = sc.nextLine();

        System.out.print("Enter Initial Deposit: ");
        double depositInput = sc.nextDouble();

        // --- 2. OBJECT CREATION ---
        // Memory is allocated in the Heap as soon as 'new' is used
        Day1VariablesDatatypes userObj = new Day1VariablesDatatypes();
        userObj.updateAccount(nameInput, depositInput);

        // --- 3. LOCAL VARIABLE (Stored in Stack Memory) ---
        // Only works inside this method. Does not have a default value.
        int transactionTax = 50;
        System.out.println("Local Transaction Fee: " + transactionTax);

        // --- 4. TYPE CASTING ---
        // Widening (Implicit): Small to Large (Automatic)
        int smallVal = 100;
        double bigVal = smallVal;

        // Narrowing (Explicit): Large to Small (Manual - Data Loss may occur)
        double price = 99.99;
        int roundedPrice = (int) price; // Here .99 is lost (truncated)
        System.out.println("\nType Casting: Double " + price + " became Int " + roundedPrice);

        // --- 5. WRAPPER CLASSES (Boxing/Unboxing) ---
        // Autoboxing: Converting Primitive 'int' to 'Integer' Object
        Integer wrappedTax = transactionTax;

        // Unboxing: Getting the primitive value back from the Object
        int normalTax = wrappedTax;

        // Using Wrapper Class in Collections (ArrayList cannot store 'int')
        ArrayList<Integer> transactionHistory = new ArrayList<>();
        transactionHistory.add(500); // Autoboxing
        transactionHistory.add((int)depositInput); // Casting + Boxing

        System.out.println("Transaction History (ArrayList): " + transactionHistory);

        // --- 6. ARCHITECTURE RECAP (Quick Notes in Output) ---
        System.out.println("\n--- Quick Technical Recap ---");
        System.out.println("1. JVM: Runs this code by converting it to machine language.");
        System.out.println("2. JRE: Provided the libraries to use Scanner and ArrayList.");
        System.out.println("3. JDK: Tool we used to compile (javac) and run (java) this file.");

        sc.close(); // Best practice to close the Scanner
    }
}