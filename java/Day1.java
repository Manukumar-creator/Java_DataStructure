package basics.java;
import java.util.Scanner;

public class Day1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
	    System.out.println("enter string:  ");
	   
		String msg =sc.next();
		int id_name=sc.nextInt();
		float height=sc.nextFloat();
		long numbers=sc.nextLong();
		System.out.println("Name :"+msg);
		
	    System.out.println("enter id:  ");
	    System.out.println("ID_Numaber :"+id_name);
        
	    System.out.println("enter height:  ");
        System.out.println("height of me :"+height);
        
        
	    System.out.println("enter phone number:  ");
        System.out.println("your mobile number:"+numbers);


	}

}
