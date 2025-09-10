package Data_Structure;
import java.util.Arrays;


public class GreedyAlgorithm {
	
	    static int minCoins(int[] coins, int amount) { 
	        int n = coins.length; 
	        
	        // Sort coins in ascending order
	        Arrays.sort(coins);   
	        
	        int res = 0; 
	        
	        // Traverse coins from highest to lowest denomination
	        for (int i = n - 1; i >= 0; i--) { 
	            
	            // Check if current coin can be used
	            if (amount >= coins[i]) { 
	                
	                // Find the maximum number of current coin we can use 
	                int cnt = (amount / coins[i]); 
	                
	                // Add count of coins to result 
	                res += cnt; 
	                
	                // Subtract the equivalent value from amount 
	                amount -= (cnt * coins[i]); 
	            } 
	            
	            // Stop if no amount is left
	            if (amount == 0) 
	                break; 
	        } 
	        return res; 
	    } 
	    
	    public static void main(String[] args) { 
	        int[] coins = {5, 2, 10, 1}; 
	        int amount = 39; 
	        
	        // Print minimum number of coins required
	        System.out.println(minCoins(coins, amount)); 
	    } 
	}



