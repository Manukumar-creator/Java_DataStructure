package Pratices;

import java.util.Arrays;

public class check {

	public static void main(String[] args) {
		int arr[] = {32,53,65,77,98};
		Arrays.sort(arr);
		for(int i=arr.length-1; i>=arr.length-5;i--) {
			System.out.print(arr[i] + " ");
		}

	}
}













