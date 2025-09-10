package Pratices;

public class arrys7 {

	public static void main(String[] args) {
	int arr[] = {32,53,65,77,98};
	
	int first = Integer.MIN_VALUE;
	int second = Integer.MIN_VALUE;
	int third = Integer.MIN_VALUE;
	
	for(int num : arr) {
		if(num > first) {
			third = second;
			second = first;
			first = num;
		}
		else if(num > second) {
			third = second;
			second = num;
		}
		else if(num > second) {
			third = num;

		}
	}
		
		System.out.println("top 3 are");
		System.out.println(first+ " " +second + " "+third);

			
		
		
	}


}
