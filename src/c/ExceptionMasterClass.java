package c;

import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

// 1. Custom Exception (User-defined)
class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message, Throwable cause) {
        super(message, cause); // Chaining the cause
    }
}

public class ExceptionMasterClass {

    // 2. Throws keyword: Warning that this method might throw a checked exception
    public static void processBanking(int balance, int withdrawal) throws InsufficientFundsException {
        try {
            // 3. Nested Try Block
            try {
                if (withdrawal > balance) {
                    // 4. Throw keyword: Manually triggering an exception
                    // 5. Chained Exception: Linking ArithmeticException as the cause
                    throw new InsufficientFundsException("Withdrawal failed", new ArithmeticException("Balance is negative"));
                }
            } catch (ArithmeticException ae) {
                System.out.println("Inner Catch: Logical cause found -> " + ae.getMessage());
                throw ae; // Re-throwing for the outer block
            }
        } catch (ArithmeticException e) {
            // Wrapping the original exception into our Custom Exception (Chaining)
            throw new InsufficientFundsException("Banking Logic Error", e);
        }
    }

    public static void main(String[] args) {

        // 6. Try-with-resources: Automatically closes the Scanner
        try (Scanner scanner = new Scanner(System.in)) {

            System.out.println("Enter Account Balance:");
            int balance = scanner.nextInt();

            System.out.println("Enter Withdrawal Amount:");
            int amount = scanner.nextInt();

            // Calling method that propagates exceptions
            processBanking(balance, amount);

        }
        // 7. Multi-catch Block (Java 7+)
        catch (InsufficientFundsException | ArrayIndexOutOfBoundsException e) {
            System.err.println("Caught an Error: " + e.getMessage());
            // 8. Chained Exception: Retrieving the original cause
            System.err.println("Original Cause: " + e.getCause());
        }
        // 9. General Catch Block (Must be at the bottom)
        catch (Exception e) {
            System.err.println("General Exception: " + e);
        }
        // 10. Finally Block: Always runs
        finally {
            System.out.println("\n--- Session Ended. Cleanup completed automatically. ---");
        }
    }
}