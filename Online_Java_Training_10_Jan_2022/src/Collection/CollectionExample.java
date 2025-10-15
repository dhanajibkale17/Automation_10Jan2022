package Collection;

import java.util.*;

public class CollectionExample {
    public static void main(String[] args) {
        // ---- List Example ----
        List<String> fruitsList = new ArrayList<>();
        fruitsList.add("Apple");
        fruitsList.add("Banana");
        fruitsList.add("Apple");  // Allows duplicates
        System.out.println("List: " + fruitsList);  // Maintains order, allows duplicates

        // ---- Set Example ----
        Set<String> fruitsSet = new HashSet<>();
        fruitsSet.add("Apple");
        fruitsSet.add("Banana");
        fruitsSet.add("Apple");  // Duplicate, will be ignored
        System.out.println("Set: " + fruitsSet);  // No duplicates, order not guaranteed

        // ---- Map Example ----
        Map<String, Integer> fruitMap = new HashMap<>();
        fruitMap.put("Apple", 2);
        fruitMap.put("Banana", 3);
        fruitMap.put("Apple", 4);  // Key "Apple" updated
        System.out.println("Map: " + fruitMap);  // Key-value pairs, keys must be unique

        // ---- Accessing Collection Data ----
        System.out.println("\n--- Iterating List ---");
        for (String fruit : fruitsList) {
            System.out.println(fruit);
        }

        System.out.println("\n--- Iterating Set ---");
        for (String fruit : fruitsSet) {
            System.out.println(fruit);
        }

        System.out.println("\n--- Iterating Map ---");
        for (Map.Entry<String, Integer> entry : fruitMap.entrySet()) {
            System.out.println(entry.getKey() + " => " + entry.getValue());
        }
    }
}

