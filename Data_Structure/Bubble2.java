package Data_Structure;
import java.util.Arrays;

public class Bubble2 {
    public static int[] bubbleSort() {
        int[] arr = {43, 56, 54, 3, 56, 67};
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {     // only n-1 passes needed
            boolean swap = false;             // reset swap flag for each pass

            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {    // compare neighbors
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swap = true;
                }
            }

            // if no elements were swapped, array is already sorted
            if (!swap) {
                break;
            }
        }
        return arr;
    }

    public static void main(String[] args) {
        System.out.println("Array elements after sorting: " + Arrays.toString(bubbleSort()));
    }
}
