package javaPackage;

public abstract class AbstractClass1 {

	static int a = 5; // static variable
	int b = 5; // Global Variable
	final int c = 10; // final variable

	// Default Constructor
	AbstractClass1() {
		System.out.println("Hello abstract class");
	}

	// Abstract method
	abstract void eat();

	// Non Abstract Method
	public void a() {
		System.out.println("Hello non abstract method");
	}

}
