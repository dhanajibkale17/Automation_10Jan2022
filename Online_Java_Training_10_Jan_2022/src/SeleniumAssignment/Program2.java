package SeleniumAssignment;

import java.util.ArrayList;
import java.util.List;

public class Program2 {

	public static void main(String[] args) {
		int n = 100; // number of people
        List<Integer> people = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            people.add(i);
        }

        int k = 1; // starting position
        while (people.size() > 1) {
            people.remove(k - 1);
            k = (k + 1) % people.size();
        }

        System.out.println("The last person standing is: " + people.get(0));

	}

}
