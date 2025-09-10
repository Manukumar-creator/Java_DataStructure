package basics.java;
import java.util.Scanner;

public class EncapStudent_2 {

	public static void main(String[] args) {
		EncapStudent_1 Deatils=new EncapStudent_1();
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Entre the student name:");
		String S=sc.next();
		
		System.out.println("Entre the student Age:");
		int A=sc.nextInt();
		
		Deatils.setName(S);
		Deatils.setAge(A);
		
		
		System.out.println("Entre the student name:"+Deatils.getName());
		System.out.println("Entre the student Age:"+Deatils.getAge());


		

	}

}
