package Data_Structure;
import java.util.Arrays;

public class Selection2 {
    public static void selectionSort(int[] arr) {
        int n = arr.length;

        // Outer loop for each position in the array
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i; // assume current index has the smallest element

            // Inner loop to find the actual smallest element in the rest of the array
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j; // update minIndex if smaller found
                }
            }

            // Swap the found minimum element with the element at index i
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
    }

    public static void main(String[] args) {
        int[] data = {64, 25, 12, 22, 11};
        System.out.println("Before Sorting: " + Arrays.toString(data));

        selectionSort(data);

        System.out.println("After Sorting:  " + Arrays.toString(data));
    }
}
