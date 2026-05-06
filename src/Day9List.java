import java.util.*;

public class Day9List {
    public static void main(String[] args) {

        // 1. ArrayList with Generics (Type-safety)
        // Default capacity is 10
        ArrayList<String> arrayList = new ArrayList<>(5);

        arrayList.add("Apple");
        arrayList.add("Banana");
        arrayList.add("Mango");
        arrayList.add("Apple"); // Duplicates allowed

        System.out.println("--- ArrayList Operations ---");
        System.out.println("ArrayList: " + arrayList);
        System.out.println("Access index 2: " + arrayList.get(2)); // O(1) complexity

        // 2. LinkedList (Efficient for manipulation)
        LinkedList<String> linkedList = new LinkedList<>();
        linkedList.add("Suresh");
        linkedList.add("Ramesh");
        linkedList.addFirst("Aditya"); // Special method for Deque
        linkedList.addLast("Venkat");

        System.out.println("\n--- LinkedList Operations ---");
        System.out.println("LinkedList: " + linkedList);
        linkedList.remove(2); // Removes Ramesh
        System.out.println("After Removal: " + linkedList);

        // 3. ListIterator (Bidirectional traversal)
        System.out.println("\n--- ListIterator (Forward & Backward) ---");
        ListIterator<String> listIterator = linkedList.listIterator();

        System.out.print("Forward: ");
        while (listIterator.hasNext()) {
            System.out.print(listIterator.next() + " -> ");
        }

        System.out.print("\nBackward: ");
        while (listIterator.hasPrevious()) {
            System.out.print(listIterator.previous() + " <- ");
        }
        System.out.println();

        // 4. Vector (Thread-safe/Synchronized)
        Vector<Integer> vector = new Vector<>();
        vector.add(10);
        vector.add(20);
        System.out.println("\nVector (Synchronized): " + vector);

        // 5. Arrays.asList() vs List.of() (Advanced)
        // Arrays.asList: Fixed size, but elements can be updated
        List<String> fixedList = Arrays.asList("Red", "Green", "Blue");
        fixedList.set(0, "Yellow"); // Works
        // fixedList.add("Pink"); // Throws UnsupportedOperationException

        // List.of: Truly Immutable (Java 9+)
        List<String> immutableList = List.of("Java", "Python", "C++");
        // immutableList.set(0, "C#"); // Throws Exception (Cannot modify)
        System.out.println("\nImmutable List: " + immutableList);

        // 6. Demonstrating Fail-Fast Iterator
        try {
            System.out.println("\n--- Testing Fail-Fast ---");
            for (String item : arrayList) {
                if (item.equals("Banana")) {
                    arrayList.add("Orange"); // Modifying while iterating
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Caught Exception: You cannot modify a List while iterating!");
        }
    }
}