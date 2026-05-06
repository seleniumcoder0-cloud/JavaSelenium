import java.util.*;

public class SetMethodsMastery {
    public static void main(String[] args) {
        // 1. Initialization
        Set<String> setA = new HashSet<>();
        Set<String> setB = new HashSet<>();
        //LinkedHashSet<String> orderSet = new LinkedHashSet<>();

        // --- SECTION 1: Basic Operations ---

        // add(E e): Adds an element if it is not already present
        setA.add("Java");
        setA.add("Python");
        setA.add("C++");
        setA.add("JavaScript");


        // size(): Returns the number of elements
        LinkedHashSet<String> orderSet = new LinkedHashSet<>();
        orderSet.add("Java");
        orderSet.add("Python");
        orderSet.add("C++");
        orderSet.add("JavaScript");

        System.out.println("Set A Size: " + setA);
        System.out.println("Set A Size: " + orderSet);


        // contains(Object o): Returns true if element exists
        System.out.println("Contains 'Java'?: " + setA.contains("Java"));

        // remove(Object o): Removes specific element
        setA.remove("C++");
        System.out.println("After removal: " + setA);

        // isEmpty(): Checks if set has no elements
        System.out.println("Is Set A empty?: " + setA.isEmpty());


        // --- SECTION 2: Bulk Operations (Mathematical Set Theory) ---

        setB.add("Java");
        setB.add("Ruby");
        setB.add("Swift");

        // addAll(Collection c): Union of two sets
        Set<String> unionSet = new HashSet<>(setA);
        unionSet.addAll(setB);
        System.out.println("Union (A + B): " + unionSet);

        // retainAll(Collection c): Intersection (Common elements)
        Set<String> intersectionSet = new HashSet<>(setA);
        intersectionSet.retainAll(setB);
        System.out.println("Intersection (Common): " + intersectionSet);

        // removeAll(Collection c): Difference (Elements in A but not in B)
        Set<String> differenceSet = new HashSet<>(setA);
        differenceSet.removeAll(setB);
        System.out.println("Difference (A - B): " + differenceSet);

        // containsAll(Collection c): Checks if set is a subset
        System.out.println("Does A contain all of B?: " + setA.containsAll(setB));


        // --- SECTION 3: Conversion & Utility ---

        // toArray(): Converts Set to an Array
        Object[] array = setA.toArray();
        System.out.println("Array format: " + Arrays.toString(array));

        // clear(): Removes all elements
        setB.clear();
        System.out.println("Set B after clear: " + setB + " (Size: " + setB.size() + ")");


        // --- SECTION 4: Iteration Methods ---

        System.out.println("\n--- Iterating over Set A ---");

        // Method A: Iterator
        Iterator<String> it = setA.iterator();
        while(it.hasNext()){
            String iTA =it.next();

            if(iTA.equals("Python")){
                it.remove();
            }
        }
        System.out.println("Iterator Item: " + setA);

        // Method B: forEach (Java 8 Lambda)
        setA.forEach(item -> System.out.println("Lambda Item: " + item));
    }
}