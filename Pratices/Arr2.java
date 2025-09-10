package Pratices;
import java.util.Scanner;
import java.util.Arrays;

public class Arr2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the arr of number");
		int arr[] = new int[5];
		for(int i=0; i<arr.length;i++)
		 arr[i] = sc.nextInt();
		
		System.out.println("Arrays are given by users  : " +Arrays.toString(arr));
		
		
		
		System.out.println("2nd method");
		// 2nd method
		
		
		
		Scanner sc2 = new Scanner(System.in);
		int arrs[] = new int[5];
		
		for (int i = 0; i < arr.length; i++) {
            System.out.print("Enter element " + (i+1) + ": ");
            arrs[i] = sc.nextInt();
            
        }
		
		System.out.println("your elemnts");
		for(int num : arrs) System.out.print(num+ " ");




	}

}
