package Collection;

import static org.testng.Assert.ARRAY_MISMATCH_TEMPLATE;

public class ExceptionsHandle_Unchecked_MultipalCatchBlock {
	public static void main(String[] args) {

		System.out.println("Program Started..........");
		String s=null;

		try {
			
			System.out.println(s.length()); // ArithmeticException
			
	  /*} catch (ArithmeticException e) {
			System.out.println("Exception Handled....");
			System.out.println(e.getMessage());
		} catch (NullPointerException e) {
			System.out.println("Exception Handled....");
			System.out.println(e.getMessage());
		} catch (NumberFormatException e) {
			System.out.println("Exception Handled....");
			System.out.println(e.getMessage()); */
		}catch (Exception e) {
			System.out.println("Exception Handled....");
			System.out.println(e.getMessage());
		}

		System.out.println("Program Finished.....");
	}
}
