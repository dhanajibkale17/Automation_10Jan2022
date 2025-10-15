package SeleniumAssignment;



public class ManualDescendingSortMinMax {
    public static void main(String[] args) {
        int[] arr = {3, 56, 11, 2, 3, 100};

        // Manual sorting in descending order using selection sort
        for (int i = 0; i < arr.length - 1; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] > arr[maxIndex]) {
                    maxIndex = j;
                }
            }
            // Swap arr[i] and arr[maxIndex]
            int temp = arr[i];
            arr[i] = arr[maxIndex];
            arr[maxIndex] = temp;
        }

        // Print the sorted array
        System.out.print("Sorted Array (Descending): ");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        // After descending sort: max is first, min is last
        int max = arr[0];
        int min = arr[arr.length - 1];

        System.out.println("\nMaximum Value: " + max);
        System.out.println("Minimum Value: " + min);
    }
}

