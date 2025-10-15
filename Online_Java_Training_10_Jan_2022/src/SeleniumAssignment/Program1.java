package SeleniumAssignment;

import java.util.Scanner;

public class Program1 {

	
    public static void main(String[] args) {
        // Create a scanner object to read user input
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter the number of people
        System.out.println("Enter the number of people:");
        int n = scanner.nextInt();

        // Validate the input
        if (n <= 0) {
            System.out.println("Invalid input. The number of people must be positive.");
            return;
        }

        // Find the highest power of 2 that is less than or equal to n
        int power = 1;
        while (power * 2 <= n) {
            power = power * 2;
        }

        // Find the remaining difference
        int diff = n - power;

        // Find the position that will survive
        int position = power + diff * 2;

        // Take the modulo by n to get the position in the range of 1 to n
        position = position % n;

        // If the position is zero, it means the last position will survive
        if (position == 0) {
            position = n;
        }

        // Print the result
        System.out.println("The position that will survive is: " + position);
    }
}


