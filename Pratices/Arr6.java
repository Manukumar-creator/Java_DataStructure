package Pratices;
import java.util.Arrays;

public class Arr6 {
	public static void main (String args[]) {
	int arr[] = {32,53,65,77,98};
	Arrays.sort(arr);
	System.out.println("sorts arrays:"+Arrays.toString(arr));

	
	System.out.println("top 3 elemnts arrays:");
	for(int i=arr.length-1; i>=arr.length-3;i--) {
		System.out.println(arr[i] + " ");
	 }

  }
}
