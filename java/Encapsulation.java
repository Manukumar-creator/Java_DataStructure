package basics.java;

import java.util.Scanner;

public class Encapsulation {

	public static void main(String[] args) {
		Studen_encapsulation encapsulation=new Studen_encapsulation();
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Entre the student name:");
		String studentName=sc.next();
		
		System.out.println("Entre the student Age:");
		int StudentAge=sc.nextInt();
		
		System.out.println("Entre the student number:");
		long studentMobileNO =sc.nextInt();
		
		encapsulation.setstudentName(studentName);
		encapsulation.setStudentAge(StudentAge);
		encapsulation.setStudentMobileNO(studentMobileNO);
		
		
		
		System.out.println("student: "+encapsulation.getStudentAge());
		System.out.println("student: "+encapsulation.getStudentAge());
        System.out.println("student: "+encapsulation.getStudentMobileNO());
	
		
		
		
		
		
		
	

	}

}
