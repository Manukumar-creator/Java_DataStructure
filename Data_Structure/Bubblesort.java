package Data_Structure;
import java.util.Arrays;


public class Bubblesort{
		
public static void Bubblesort(int [] data) {
			int n=data.length;
			boolean swap=false;
			 for (int i = 0; i < n- 1; i++) {           
		         for (int j = 0; j < n - i - 1; j++) {
		        	 
		        	 if(data[j]>data[j+1]) {
		        		 int temp = data[j];
		        	     data[j]  =data[j+1];
		        		 data[j+1] = temp;
		        		 swap=true;
		         }
		       }if(!swap) {
		   		break;  
		}
		}
		}
		public static void main (String args[]) {
			
			int[] data = {10,20,5,30,50};
			
			for(int num:data) {
				System.out.println("Array Before Sorting: "+num);	
				
			}     
			Bubblesort.Bubblesort(data);
			System.out.println("Soarted data :"+ Arrays.toString(data));
			
			
		                }
		            }
		        
		





