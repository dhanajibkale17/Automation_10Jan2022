package javaPackage;

public class Array4 {

	public static void main(String[] args) {

		// Definition of multi dimensional array
		int a[][] = { { 1, 2, 3, 7 }, { 4, 5, 6, 8 }, { 7, 8, 9, 6 } };

		// Total Rows
		int row = a.length;
		System.out.println("Total Rows :- " + row); // 3

		// Total Columns
		int column = a[0].length;
		System.out.println("Total columns :- " + column);

		// Print all data from multi dimensional array
		// Outer loop
		for (int i = 0; i < row; i++) {

			// Inner loop
			for (int j = 0; j < column; j++) {
				System.out.print(a[i][j] + "  ");
			}
			System.out.println();
		}

	}

}
