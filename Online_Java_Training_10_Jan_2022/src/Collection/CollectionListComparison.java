package Collection;
import java.util.*;

public class CollectionListComparison {
    public static void main(String[] args) {
        // Using ArrayList   // List Is 
        List<String> arrayList = new ArrayList<>();
        arrayList.add("A");
        arrayList.add("B");
        arrayList.add("C");
        arrayList.add("C");
        System.out.println("ArrayList: " + arrayList);
        System.out.println("ArrayList get(1): " + arrayList.get(3)); // Fast access

        // Using LinkedList
        List<String> linkedList = new LinkedList<>();
        linkedList.add("A");
        linkedList.add("B");
        linkedList.add("C");
        linkedList.add("C");
        System.out.println("LinkedList: " + linkedList);
        System.out.println("LinkedList get(1): " + linkedList.get(1)); // Slower access
    }
}
