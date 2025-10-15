package Collection;

public class ExceptionHandle_Uncheked_ThrowKeyword {

	
	 public static void main(String[] args) {
	        int age = 21;

	        try {
	            if (age < 18) {
	                throw new IllegalArgumentException("Not eligible to vote"); // Exception thrown
	            }
	            System.out.println("Eligible to vote");
	        } catch (IllegalArgumentException e) {
	            // Exception handled
	            System.out.println("Exception handled: " + e.getMessage());
	        }

	        System.out.println("Program Execute done...");
	    }
	
}
