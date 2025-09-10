package Pratices;
import java.util.Scanner;

public class Arr10 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int arr[][] = new int[2][3];   // 2 rows, 3 columns
        System.out.println("enter the number to Add");

        for(int i=0; i<arr.length; i++) {           // row loop
            for(int j=0; j<arr[i].length; j++) {    // column loop
                arr[i][j] = sc.nextInt();           // input element
                System.out.print(arr[i][j] + " ");  // print immediately
            }
            System.out.println(); // new line after each row
        }
    }
}
