package Collection;

import java.util.Scanner;

public class ExceptionsHandle_Unchecked_Example1_ArithmeticException {

	public static void main(String[] args) {

		System.out.println("Progtam is Stareted ............");
		Scanner sc = new Scanner(System.in);

		// Example1--ArithmeticException

		try {
			System.out.println("Enter a number");  // 0 (zero) input to Exception Occure
			int num = sc.nextInt();
			System.out.println(100 / num);          // ArithmeticException
		} catch (ArithmeticException a) {
			System.out.println("Invalid Data...");
		}

		System.out.println("Program is completed..");
		System.out.println("Program is exited..");

	}

}
