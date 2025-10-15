package SeleniumAssignment;

public class KillOdd {
	
	  // A method to find the last person remaining after killing every odd number position

	
	public static int findLastPerson(int n) {
        // Base case: if n is 1, return 1
        if (n == 1) {
            return 1;
        }
        // Recursive case: if n is even, return 2 * findLastPerson(n/2)
        // If n is odd, return 2 * findLastPerson((n-1)/2) + 1
        return n % 2 == 0 ? 2 * findLastPerson(n / 2) : 2 * findLastPerson((n - 1) / 2) + 1;
    }

    // A main method to test the findLastPerson method
    public static void main(String[] args) {
        // Test case 1: n = 100
        int n = 100;
        System.out.println("The last person remaining for n = " + n + " is " + findLastPerson(n));
        // Test case 2: n = 10
        n = 10;
        System.out.println("The last person remaining for n = " + n + " is " + findLastPerson(n));
        // Test case 3: n = 1
        n = 1;
        System.out.println("The last person remaining for n = " + n + " is " + findLastPerson(n));
    }
}
	
