public class SimpleExceptionDemo {

    public static void main(String[] args) {
       try {
            methodB();//
           // Call method B
        } catch (Exception e) {
            System.out.println("Message: " + e.getMessage());
            System.out.println("Root Cause: " + e.getCause());
            // e.printStackTrace(); // Uncomment this to see the full "Caused by" chain
        }
    }

    // Propagation: This method passes the error up to main
    public static void methodB() throws Exception {
        try {
            methodA(); // Call method A
        } catch (ArithmeticException e) {
            // Chaining: Wrapping ArithmeticException inside a general Exception
            throw new Exception("Method B failed", e);
        }

    }

    // The root of the error
    public static void methodA() {
        int result = 10 / 0; // Throws ArithmeticException
    }

    public static void methodC() {
        int result = 10 +1; // Throws ArithmeticException
    }
}