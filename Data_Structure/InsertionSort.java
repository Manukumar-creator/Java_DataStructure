package Data_Structure;
import java.util.Arrays;

public class InsertionSort {
	void insertionSort(int array[]) {
		int size = array.length;
		
		for(int step = 1; step < size; step++) {
			int key = array[step];
			int j = step -1;
			
			//compare key with each elements on the left of it until an elements smaller than 
			//it is found
			//for descending order, change key<array[j] to key> arr[j].
			while (j >= 0 && key < array[j]) {
				array[j+1] = array[j];
				--j;
			}
			
			//place key at after the elements just smaller than it
			array[j + 1] = key;
		}
		
	}
	
	    public static void main(String args[]) {
		int [] data = {9, 5, 1, 4, 3};
		InsertionSort is =new InsertionSort();
		is.insertionSort(data);
		System.out.println("Sorted Array from in Ascending order");
		System.out.println(Arrays.toString(data));
		
	}

}
