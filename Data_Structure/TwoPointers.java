package Data_Structure;

class TwoPointers { 

	    // Function to check whether any pair exists 
	    // whose sum is equal to the given target value 
	    static boolean twoSum(int[] arr, int target) { 
	        int n = arr.length; 
	 
	        // Iterate through each element in the array 
	        for (int i = 0; i < n; i++) { 
	            
	            // For each element arr[i], check every other element arr[j] 
	            // that comes after it 
	            for (int j = i + 1; j < n; j++) { 
	                
	                // Check if the sum of the current pair equals the target 
	                if (arr[i] + arr[j] == target) { 
	                    return true; 
	                } 
	            } 
	        } 
	        
	        // If no pair is found after checking all possibilities 
	        return false; 
	    } 
	 
	    public static void main(String[] args) { 
	 
	        // Input array 
	        int[] arr = { 10, 20, 2, 16, 20 }; 
	        
	        // Target sum to check 
	        int target = 40; 
	 
	        // Call the twoSum function and print the result 
	        if (twoSum(arr, target)) 
	            System.out.println("true"); 
	        else 
	            System.out.println("false"); 
	    } 
	}
