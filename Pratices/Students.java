package Pratices;

// Inheritance means extend parent class to child class

 class Demo {
	public void person1() {
		System.out.println("the person name is: Manu ");
		
		}
}
	
	
 class Marks extends Demo{
	public void person2() {
		System.out.println("the person second name is: kumar ");

			 
	}
}

public class Students{
	public static void main (String args[] ){
		Marks d = new Marks();
		d.person1();
		d.person2();

	}
}
	


	


