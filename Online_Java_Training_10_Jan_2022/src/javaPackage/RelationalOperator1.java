package javaPackage;

public class RelationalOperator1 {

	public static void main(String[] args) {

		int a = 300; // Local Variable
		int b = 300; // Local Variable

		if (a != b) {
			System.out.println("a is not equal to b");
		} else {
			System.out.println("a and b are equal");
		}

		String p = "Hello SElenium";
		String q = "Hello Selenium";

		// String Comparison - 1st Way is not correct
		// We use == for number comparison - Case Sensitive
		if (p == q) {
			System.out.println("p and q are equal for 1st way");
		} else {
			System.out.println("p and q are not equal for 1st way");
		}

		// String Comparison - 2nd Way is not appropriate - Case Sensitive
		if (p.equals(q)) {
			System.out.println("p and q are equal for 2nd way");
		} else {
			System.out.println("p and q are not equal for 2nd way");
		}

		// String Comparison - 3rd Way is correct - Not Case Sensitive
		if (p.equalsIgnoreCase(q)) {
			System.out.println("p and q are equal for 3rd way");
		} else {
			System.out.println("p and q are not equal for 3rd way");
		}

	}

}
