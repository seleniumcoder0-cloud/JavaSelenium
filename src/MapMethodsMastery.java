import java.util.*;

public class MapMethodsMastery {
    public static void main(String[] args) {
        // 1. Initialization
        Map<String, Integer> inventory = new HashMap<>();

        // --- SECTION 1: Adding & Updating ---

        // put(K, V): Adds or replaces a value
        inventory.put("Apple", 50);
        inventory.put("Banana", 20);
        inventory.put("Orange", 30);

        // putIfAbsent(K, V): Adds only if key doesn't exist
        inventory.putIfAbsent("Apple", 100); // Won't change (Apple exists)
        inventory.putIfAbsent("Mango", 40);  // Will add Mango

        // replace(K, V): Updates value only if key exists
        inventory.replace("Banana", 25);


        // --- SECTION 2: Retrieval & Checking ---

        // get(Object key): Returns value or null
        System.out.println("Apple Count: " + inventory.get("Apple"));

        // getOrDefault(K, defaultValue): Prevents NullPointerException
        System.out.println("Grapes Count: " + inventory.getOrDefault("Grapes", 0));

        // containsKey(K) & containsValue(V)
        System.out.println("Has Mango? " + inventory.containsKey("Mango"));
        System.out.println("Has quantity 30? " + inventory.containsValue(30));

        // size() & isEmpty()
        System.out.println("Total Items: " + inventory.size());


        // --- SECTION 3: Views (Extracting Data) ---

        // keySet(): Returns a Set of all keys
        Set<String> keys = inventory.keySet();
        System.out.println("All Keys: " + keys);

        // values(): Returns a Collection of all values
        Collection<Integer> values = inventory.values();
        System.out.println("All Values: " + values);

        // entrySet(): Returns a Set of Key-Value pairs (Map.Entry)
        System.out.println("All Entries: " + inventory.entrySet());


        // --- SECTION 4: Deletion ---

        // remove(K): Removes key-value pair
        inventory.remove("Orange");

        // remove(K, V): Removes only if key is mapped to specific value
        inventory.remove("Apple", 10); // Won't remove (Apple is 50)


        // --- SECTION 5: Iteration ---

        System.out.println("\n--- Iterating using EntrySet ---");
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // Java 8 forEach
        System.out.println("\n--- Iterating using Lambda ---");
        inventory.forEach((key, value) -> System.out.println(key + " : " + value));


        // --- SECTION 6: Clearing ---
        inventory.clear();
        System.out.println("Map after clear: " + inventory.isEmpty());
    }
}