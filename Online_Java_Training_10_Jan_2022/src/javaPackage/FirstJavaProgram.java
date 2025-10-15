package javaPackage;

public class FirstJavaProgram {

	int a = 5; // Global Variable

	static int c = 10; // static variable

	// main method or main function - double slash is used to comment line
	// Shortcut for main method - Type ma inside class body and press cntrl + space
	public static void main(String[] args) {

		// Shortcut to write System.out.println :- Write syso inside method body and
		// press cntrl + space
		System.out.println("Hello Selenium"); // Printing the string
		System.out.println("12345");
		System.out.print("Hello Automation Test Engineer");
		System.out.println("Hello Java");
		aMethod();
		bMethod();
	}

	// User Defined Static method
	public static void aMethod() {
		System.out.println("Hi A Method");
	}

	// User Defined Static method
	public static void bMethod() {
		System.out.println("Hi B Method");

		int b = 4; // local variable

	}

}
