package Pratices;

public class Arr1 {

	public static void main(String[] args) {
		int arr[] = {32,53,65,77,98};
		for(int i=0;i<arr.length;i++) {
			System.out.println("elements of index: " + i + " : " + arr[i]  );
		}

	
        System.out.println("2nd method");
        	//for loop

		int arr1[] = {32,53,65,77,98};
		for(int num : arr1) {
			System.out.println("elements of index  :" + num );
		}

	}

}
