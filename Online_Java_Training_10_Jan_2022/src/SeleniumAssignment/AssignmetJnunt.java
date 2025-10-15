package SeleniumAssignment;

import static org.testng.Assert.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.testng.annotations.Test;

public class AssignmetJnunt {

	@Test
	public void testMain() {
		// Initialize the number of people
		int n = 100;
		// Create an array to store the positions of the people
		int[] arr = new int[n];
		// Fill the array with the positions from 1 to n
		for (int i = 0; i < n; i++) {
			arr[i] = i + 1;
		}
		// Declare a variable to keep track of the number of elements in the array
		int size = n;
		// Declare a variable to keep track of the current round
		int round = 1;
		// Loop until only one element remains in the array
		while (size > 1) {
			// Print the current round
			System.out.println("Round " + round + ":");
			// Declare a variable to keep track of the index of the array
			int index = 0;
			// Loop over the array and remove the odd positions
			for (int i = 0; i < size; i++) {
				// If the position is odd, print it and skip it
				if ((i + 1) % 2 == 1) {
					System.out.print(arr[i] + " ");
				}
				// If the position is even, copy it to the next available index
				else {
					arr[index] = arr[i];
					index++;
				}
			}
			// Print a new line
			System.out.println();
			// Update the size of the array to the number of elements left
			size = index;
			// Increment the round
			round++;
		}
		// Print the last element left in the array
		System.out.println("The last person left is at position " + arr[0]);
	}

}
