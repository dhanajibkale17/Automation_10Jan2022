package SeleniumAssignment;

import java.util.ArrayList;

public class OddNumList {

	public static void main(String[] args) {
		ArrayList<Integer> oddNumbers = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {
            if (i % 2 != 0) {
                oddNumbers.add(i);
            }
        }

        System.out.println("Odd numbers from 1 to 100:");
        for (int oddNumber : oddNumbers) {
            System.out.print(oddNumber +",");
        }

	}

}
