package Collection;

public class ExceptionsHandle_Unchecked_FinallyBlock {
	
	public static void main(String[] args) {

		System.out.println("Program Started..........");
	    String s=null;
	    
		 //3-No Exception then Finally block executed.
        //String s="Exception";  
		try {
			
			System.out.println(s.length()); // ArithmeticException	  
		}
		//1- Catch Block Exceception Handled -- Finally Block Executed
//		catch (NullPointerException e) {      
//			System.out.println(" Catch Block Exception Handled....");
//			System.out.println(e.getMessage());
//		}
		//2- catch Block Exception Not Handled --- Finally Block Executed
		catch (NumberFormatException e) {
			System.out.println(" Catch Block Exception Handled....");
			System.out.println(e.getMessage());
		}
		finally	
		{
			
			System.out.println("you entered into finally Block....");
		}

		System.out.println("Program Finished.....");
	}
	
}

