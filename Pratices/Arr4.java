package Pratices;

public class Arr4 {
	public static void main(String [] args) {
		int arr[]= {23,45,67,45,34};
		int max=0,min=arr[0];
		
		for(int num : arr) {
			if(max < num) max=num;
			if(min > num) min=num;
		}
			
				System.out.println("Maximum elements of arrys:" +max);
				System.out.println("min elements of arrys:" +min);	


		
	}

}
