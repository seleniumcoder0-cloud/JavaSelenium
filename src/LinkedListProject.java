import java.util.*;

// Renamed from Student to Enrollment to avoid duplication/naming conflicts
class Enrollment {
    int id;
    String studentName;
    double score;

    // Constructor to initialize the Enrollment object
    public Enrollment(int id, String studentName, double score) {
        this.id = id;
        this.studentName = studentName;
        this.score = score;
    }

    // Overriding toString for professional data display
    @Override
    public String toString() {
        return "Enrollment [ID=" + id + ", Name=" + studentName + ", Score=" + score + "]";
    }
}

public class LinkedListProject {
    public static void main(String[] args) {

        // 1. Initialization using LinkedList
        // This is efficient for frequent insertions at the beginning or end
        LinkedList<Enrollment> enrollmentList = new LinkedList<>();

        // 2. CREATE (Adding data)
        enrollmentList.add(new Enrollment(201, "Alice", 92.5));
        enrollmentList.add(new Enrollment(202, "Bob", 88.0));

        // Special LinkedList method: Adding to the very front (O(1) time)
        enrollmentList.addFirst(new Enrollment(200, "Charlie", 95.0));

        // Special LinkedList method: Adding to the very end
        enrollmentList.addLast(new Enrollment(203, "David", 84.5));

        System.out.println("Current Enrollment Size: " + enrollmentList.size());

        // 3. READ (Iterating through the list)
        System.out.println("\n--- All Enrollments ---");
        for (Enrollment e : enrollmentList) {
            System.out.println(e);
        }

        // 4. UPDATE (Modifying a record at a specific index)
        // Changing Bob's record (index 2)
        enrollmentList.set(2, new Enrollment(202, "Bob Smith", 89.5));

        // 5. DELETE (Fast removal from ends)
        enrollmentList.removeFirst(); // Removes Charlie
        enrollmentList.removeLast();  // Removes David

        System.out.println("\n--- After Fast Deletions (First & Last) ---");
        enrollmentList.forEach(System.out::println);

        // 6. PEAKING (Retrieving data without removing it)
        Enrollment currentTop = enrollmentList.peekFirst();
        System.out.println("\nNext Record to process: " + currentTop);

        // 7. SORTING (Using Lambda Expression)
        // Sorting by score in descending order (Highest first)
        enrollmentList.sort((e1, e2) -> Double.compare(e2.score, e1.score));

        System.out.println("\n--- Sorted by Score (High to Low) ---");
        enrollmentList.forEach(System.out::println);

        // 8. CLEAR (Memory cleanup)
        enrollmentList.clear();
        System.out.println("\nList empty: " + enrollmentList.isEmpty());
    }
}