package Data_Structure;
import java.util.Arrays;

public class Selectionsort {
    // Method to perform Selection Sort and return sorted array
    public static int[] selectionSort() {
        int[] arr = {64, 25, 12, 22, 11};
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;

            // Find the index of the minimum element
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            // Swap the found minimum element with arr[i]
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }

        return arr; // return sorted array
    }

    public static void main(String[] args) {
        System.out.println("Array elements after Selection Sort: " + Arrays.toString(selectionSort()));
    }
}
