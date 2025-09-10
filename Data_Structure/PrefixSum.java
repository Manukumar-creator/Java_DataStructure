package Data_Structure;
import java.util.ArrayList;


public class PrefixSum {
	    
	    // Function to find the prefix sum array
	    public static ArrayList<Integer> prefSum(int[] arr) {
	        int n = arr.length;
	        
	        // To store prefix sum
	        ArrayList<Integer> prefixSum = new ArrayList<>();
	        
	        // Initialize the first element
	        prefixSum.add(arr[0]);
	        
	        // Add each element with the previous prefix sum
	        for (int i = 1; i < n; i++) {
	            prefixSum.add(prefixSum.get(i - 1) + arr[i]);
	        }
	        
	        return prefixSum;
	    }
	    
	    public static void main(String[] args) {
	        int[] arr = {10, 20, 10, 5, 15};
	        
	        ArrayList<Integer> prefixSum = prefSum(arr);
	        
	        // Print prefix sum array
	        for (int val : prefixSum) {
	            System.out.print(val + " ");
	        }
	    }
	}

	
	
	
	
	
	



