package javaPackage;

public class Array1 {

	public static void main(String[] args) {

		// Declaration of an array and Instantiation
		int a[] = new int[5];

		// Print default value of an array
		for (int i = 0; i < a.length; i++) {
			System.out.println(a[i]);
		}
		
		// Initialize an array
		a[0] = 65;
		a[4] = 1;
		a[2] = 3;
		a[1] = 89;
		a[3] = 10;
		
		// a[5] = 30; - java.lang.ArrayIndexOutOfBoundException
		
		System.out.println(a[2]); // 3
		
		//Print the length of an array
		System.out.println("Total length of an array :- " + a.length); // length is the property of an array
		
		// Print all array element
		for(int i = 0; i < a.length; i++) {
			System.out.println(a[i]);
		}
	}

}
