package Collection;

import java.util.*;

public class CollectionMapComparison {
    public static void main(String[] args) {
        // HashMap
        Map<String, Integer> hashMap = new HashMap<>();
        hashMap.put("Banana", 3);
        hashMap.put("Apple", 5);
        hashMap.put("Orange", 2);
        System.out.println("HashMap (no order): " + hashMap);

        // LinkedHashMap
        Map<String, Integer> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("Banana", 3);
        linkedHashMap.put("Apple", 5);
        linkedHashMap.put("Orange", 2);
        System.out.println("LinkedHashMap (insertion order): " + linkedHashMap);

        // TreeMap
        Map<String, Integer> treeMap = new TreeMap<>();
        treeMap.put("Banana", 3);
        treeMap.put("Apple", 5);
        treeMap.put("Orange", 2);
        System.out.println("TreeMap (sorted by keys): " + treeMap);
    }
}
