package Data_Structure;

import java.util.Scanner;

public class Factorials {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);  // create scanner object

        System.out.print("Enter a number: ");
        int n = sc.nextInt();  // take user input

        int factorial = 1;

        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }

        System.out.println("Factorial of " + n + " = " + factorial);

        sc.close();  // close scanner
    }
}
