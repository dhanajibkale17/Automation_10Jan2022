package javaPackage;

public class EH1 {

	public static void main(String[] args) {

		try {
			int a = 5 / 0; // ArithmeticException
		} catch (ArithmeticException a) {
			a.printStackTrace();
			System.out.println(a);
		} catch (NullPointerException n) {
			System.out.println(n);
		} catch (ArrayIndexOutOfBoundsException b) {
			System.out.println(b);
		} catch (Exception e) {
			e.printStackTrace();
		}
		        System.out.println("Exception Handled");
		
		
		try 
		{
		  // (int i < 11)
		}
		catch (Exception e)
		{
			
		}
		
		
		

		try {
			int a = 10 / 0; // ArithmeticException
		} catch (Exception e) {
			e.printStackTrace();
		}

		finally {
			System.out.println("finally will execute always");
		}
	}
}
