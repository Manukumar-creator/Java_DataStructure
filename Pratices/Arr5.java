package Pratices;

public class Arr5 {
	public static void main(String [] args) {
		int arr[]= {23,45,667,45,34};
		int max=0;
		
		for(int num : arr) {
			if(max < num) max=num;
			
		}
			
				System.out.println("Maximum elements of arrys:" +max);


		
	}


}
