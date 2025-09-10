package basics.java;
import java.util.Scanner;
public class Array_Str {

	public static void main(String[] args) {
     Scanner sc =new Scanner(System.in);
     System.out.println("Enter the length of array");
     int n=sc.nextInt();
     sc.nextLine();
     
     String Name[]=new String[n];
     for(int i=0;i<n;i++) {
    	 System.out.println("index of string array");
         Name[i]=sc.nextLine();
     }
     for(int i=0;i<n;i++) {
    	 System.out.println(Name[i]);
         
    	}
	}

}
