import java.util.*;

public class LibrarySystem {
    public static void main(String[] args) {

        // 1. HashSet: Storing unique book categories
        HashSet<String> categories = new HashSet<>();
        categories.add("Fiction");
        categories.add("Technology");
        categories.add("History");
        categories.add("Technology"); // Duplicate - will be ignored automatically

        System.out.println("--- Library Categories (HashSet) ---");
        System.out.println("Unique Categories: " + categories);

        // 2. HashMap: Storing Book ID and Book Title
        HashMap<Integer, String> bookMap = new HashMap<>();
        bookMap.put(101, "Java Programming");
        bookMap.put(102, "Python Basics");
        bookMap.put(103, "World History");
        bookMap.put(104, "Data Structures");

        System.out.println("\n--- Initial Books (HashMap) ---");
        System.out.println("Book List: " + bookMap);

        // 3. Iterator: Safely removing a book by its ID
        // Note: To iterate over a Map, we iterate over its 'entrySet'
        Iterator<Map.Entry<Integer, String>> it = bookMap.entrySet().iterator();

        while (it.hasNext()) {
            Map.Entry<Integer, String> entry = it.next();

            // Check if the Book ID is 103 to remove it
            if (entry.getKey() == 103) {
                System.out.println("\nRemoving Book: " + entry.getValue() + " (ID: 103)");
                it.remove(); // Safe removal using Iterator
            }
        }

        // 4. Advanced Iteration: Printing final list
        System.out.println("\n--- Final Book List After Removal ---");
        for (Map.Entry<Integer, String> entry : bookMap.entrySet()) {
            System.out.println("ID: " + entry.getKey() + " | Title: " + entry.getValue());
        }
    }
}