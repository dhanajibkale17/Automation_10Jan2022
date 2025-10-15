package javaPackage;

public class MergeAlternate {
    public static void main(String[] args) {
        int arr1[] = {1, 2, 3, 4};
        int arr2[] = {6, 7, 8, 9};
        
        int n = arr1.length;
        int[] result = new int[n * 2];

        for (int i = 0; i < n; i++) {
            result[i * 2] = arr1[i];             // Even index: arr1 from start
            result[i * 2 + 1] = arr2[n - 1 - i]; // Odd index: arr2 from end
        }

        // Print the result
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i]);
            if (i != result.length - 1) {
                System.out.print(", ");
            }
        }
    }
}
//Output : 1, 9, 2, 8, 3, 7, 4, 6
