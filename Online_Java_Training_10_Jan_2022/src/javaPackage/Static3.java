package javaPackage;

public class Static3 {

	int roll; // Global Variable
	String name; // Global Variable
	static String college = "Singhad College"; // static variable

	Static3(int r, String n) {
		roll = r;
		name = n;
	}

	public void getResult() {
		System.out.println(roll + " " + name + " " + college);
	}

}
