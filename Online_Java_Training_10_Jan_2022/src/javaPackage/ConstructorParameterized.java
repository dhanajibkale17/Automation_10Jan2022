package javaPackage;

public class ConstructorParameterized {

	int id;
	String name;
	String address;

	// Default constructor
	ConstructorParameterized() {
		System.out.println("Hello Default Constructor");
	}

	// Parameterized constructor
	ConstructorParameterized(int a, String b, String c) {
		id = a;
		name = b;
		address = c;
	}

	// Non static method
	public void displayInfo() {
		System.out.println(id + "  " + name + "  " + address);
	}

	public static void main(String[] args) {

		// Default Constructor Calling
		ConstructorParameterized pc = new ConstructorParameterized();

		// Parameterized Constructor Calling
		ConstructorParameterized pc1 = new ConstructorParameterized(1, "Ram", "Pune");
		ConstructorParameterized pc2 = new ConstructorParameterized(2, "John", "Pune");

		pc1.displayInfo();
		pc2.displayInfo();
	}

}
