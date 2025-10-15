package javaPackage;

public class EH3 {

	public static void main(String[] args) {

		try {
			int c = 5 / 0; // ArithmeticException
		} catch (ArithmeticException a) {
			a.printStackTrace();
		} catch (ArrayIndexOutOfBoundsException b) {
			b.printStackTrace();
		} catch (NullPointerException n) {
			n.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}

		System.out.println("Exception Handled");

	}

}
