package Data_Structure;

public class SlidingWindow {
    
    static int maxSum(int[] arr, int k) {
        int n = arr.length;

        // length of array must be >= window size
        if (n < k) {
            System.out.println("Invalid");
            return -1;
        }

        // sum of first window
        int window_sum = 0;
        for (int i = 0; i < k; i++)
            window_sum += arr[i];

        int max_sum = window_sum;

        // sliding the window
        for (int i = k; i < n; i++) {
            window_sum += arr[i] - arr[i - k];
            max_sum = Math.max(window_sum, max_sum);
        }

         return max_sum;
    }

    public static void main(String[] args) {
        int k = 9;
        int arr[] = {16, 12, 9, 2, 5, 55};
        System.out.println("Maximum sum of subarray of size " + k + " = " + maxSum(arr, k));
    }
}
