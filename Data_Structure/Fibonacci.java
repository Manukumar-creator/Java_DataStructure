package Data_Structure;
                                                          //  //Recursive method  under  fibonacii
public class Fibonacci {
	    static int fibonacci(int n) {
	        if (n == 0) return 0; // base case
	        if (n == 1) return 1; // base case
	        return fibonacci(n - 1) + fibonacci(n - 2); // recursive case
	    }

	    public static void main(String[] args) {
	        int n = 7;
	        System.out.println("Fibonacci of " + n + " = " + fibonacci(n));
	    }
	}


