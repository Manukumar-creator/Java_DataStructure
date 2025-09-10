package Data_Structure;
import java.util.Arrays;
import java.util.Scanner;

public class Userinput_Selection {
	
	    public static int[] selectionSort(int[] arr) {
	        int n = arr.length;

	        for (int i = 0; i < n; i++) {
	            int minIndex = i;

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
	        Scanner sc = new Scanner(System.in);

	        // Take size of array
	        System.out.print("Enter number of elements: ");
	        int n = sc.nextInt();

	        int[] arr = new int[n];

	        // Take array input
	        System.out.println("Enter " + n + " elements:");
	        for (int i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	        }

	        System.out.println("Before Sorting: " + Arrays.toString(arr));

	        // Call selection sort
	        int[] sortedArr = selectionSort(arr);

	        System.out.println("After Sorting (Selection Sort): " + Arrays.toString(sortedArr));

	        sc.close();
	    }
	}



