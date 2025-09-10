package Data_Structure;

import java.util.Scanner;

public class Fact_tecnique {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Enter a number (-1 to exit): ");
            int n = sc.nextInt();

            if (n == -1) break; // exit loop

            int fact = 1;
            for (int i = 1; i <= n; i++) fact *= i;

            System.out.println("Factorial of " + n + " = " + fact);
        }

        sc.close();
    }
}


