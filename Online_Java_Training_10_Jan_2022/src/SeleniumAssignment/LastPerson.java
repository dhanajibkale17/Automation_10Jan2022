package SeleniumAssignment;

public class LastPerson {

	// A method to find the last person standing
    public static int findLastPerson(int n) {
        // If n is 1, return 1
        if (n == 1) {
            return 1;
        }
        // If n is even, return 2 * findLastPerson(n/2)
        if (n % 2 == 0) {
            return 2 * findLastPerson(n / 2);
        }
        // If n is odd, return 2 * findLastPerson((n-1)/2) - 1
        else {
            return 2 * findLastPerson((n - 1) / 2) - 1;
        }
    }

    // A main method to test the program
    public static void main(String[] args) {
        // The number of people in the line
        int n = 100;
        // The last person standing
        int last = findLastPerson(n);
        // Print the result
        System.out.println("The last person standing is at position " + last);

	}

}
