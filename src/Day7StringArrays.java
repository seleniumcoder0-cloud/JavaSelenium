import java.util.Arrays;

public class Day7StringArrays {
    public static void main(String[] args) {

        // 1. STRING HANDLING (IMMUTABLE)
        String city = "Hyderabad";
        String upperCity = city.toUpperCase(); // Creates a new object
        System.out.println("Original String: " + city); // Remains "Hyderabad"
        System.out.println("Upper Case: " + upperCity);

        // 2. STRINGBUILDER (MUTABLE)
        StringBuilder message = new StringBuilder("Welcome");
        System.out.println("before Message: " + message);
        message.append(" to").append(" Java").append(" Training");
        System.out.println("Mutable Message: " + message);

        // 3. 1D ARRAY & SORTING (Real-time: Product Prices)
        int[] prices = {1200, 450, 900, 3100, 150};
        System.out.println("Before Sorting: " + Arrays.toString(prices));
        Arrays.sort(prices); // Sorting from Low to High
        System.out.println("After Sorting: " + Arrays.toString(prices));

        // 4. STRING SPLIT (Real-time: Data Parsing)
        String csvData = "Java,Python,C++,JavaScript";
        String[] languages = csvData.split(",");
        System.out.println("Language at Index 1: " + languages[1]);

        // 5. 2D ARRAY (Real-time: Theater Seats)
        // 3 rows and 3 columns
        int[][] seats = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        System.out.println("Middle Seat Value: " + seats[1][1]); // Accessing Row 1, Col 1

        // 6. SORTING A STRING (Mixed Logic)
        String unsorted = "expert";
        char[] charArray = unsorted.toCharArray();
        Arrays.sort(charArray);
        String sorted = new String(charArray);
        System.out.println("Sorted String: " + sorted);
    }
}