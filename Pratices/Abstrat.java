package Pratices;

abstract class bike{
	abstract void owner();
		
	
}
class Car extends bike{
	@Override
	void owner() {
		System.out.println("Water vehicals");
	}
		
}

public class Abstrat {
	public static void main (String args[]) {
		bike bk	= new Car();
		bk.owner();
	}

}
