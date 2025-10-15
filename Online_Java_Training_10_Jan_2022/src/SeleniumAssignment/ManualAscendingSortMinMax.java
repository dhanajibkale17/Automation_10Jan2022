package SeleniumAssignment;


public class ManualAscendingSortMinMax {
    public static void main(String[] args) {
        int[] arr = {3, 56, 11, 2, 3, 100};

        // Manual sorting using simple bubble sort
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Swap arr[j] and arr[j+1]
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        // Print the sorted array
        System.out.print("Sorted Array (Ascending): ");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        // First element is min, last is max after sorting
        int min = arr[0];
        int max = arr[arr.length - 1];

        System.out.println("\nMinimum Value: " + min);
        System.out.println("Maximum Value: " + max);
    }
}
