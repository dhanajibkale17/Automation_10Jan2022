package Collection;

import java.util.*;

public class CollectionAll {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Apple");  // Duplicates allowed
        System.out.println("List: " + list);

        Set<String> set = new HashSet<>();
        set.add("Apple");
        set.add("Banana");
        set.add("Apple");  // Duplicates ignored
        System.out.println("Set: " + set);

        Map<String, Integer> map = new HashMap<>();
        map.put("Apple", 10);
        map.put("Banana", 20);
        map.put("Apple", 30);  // Duplicates Overwrites value
        System.out.println("Map: " + map);
    }
}
