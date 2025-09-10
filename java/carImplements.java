package basics.java;

public class carImplements extends car {
	
	public void twowheeler() {
		System.out.println("Honda motorcycle");
		
	}
	public void fourwheeler() {
		System.out.println(" Maruthi");
		
	}
	public static void main (String args[]) {
		
		carImplements CarImplements=new carImplements();
		CarImplements.twowheeler();
		CarImplements.fourwheeler();
		
	}

}
