package javaPackage;

import java.util.Scanner;

public class NumberFormat {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		// Prompt the user to enter a 10-digit number
		System.out.print("Enter a 10-digit number: ");
		String number = scanner.nextLine();

		// Validate that the input is exactly 10 digits long
		if (number.length() != 10 || !number.matches("[0-9]+")) {
			System.out.println("Invalid input! Please enter a 10-digit number.");
		} else {
			StringBuilder result = new StringBuilder();

			// Loop through each digit of the number
			for (int i = 0; i < number.length(); i++) {
				int digit = Character.getNumericValue(number.charAt(i));

				// Convert digit to corresponding letter
				if (digit >= 1 && digit <= 9) {
					char letter = (char) ('A' + digit - 1);
					result.append(letter);
				} else if (digit == 0) {
					// Handle 0 separately (if needed)
					result.append('Z'); // For example, mapping 0 to 'Z'
				}
			}

			System.out.println("The corresponding letters are: " + result.toString());
		}

		scanner.close();
	}

}
