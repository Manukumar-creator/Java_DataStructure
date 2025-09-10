package Pratices;

  //over_load
class Account {
	 void Deposit (double amount) {
		System.out.println("Saving Acount: "+amount);
		
		}

	
	
	
	void Deposits(double amount) {
			System.out.println("Current Acount: "+amount+ "|Note:" );

			 
	}
}

public class ploymerphism{
	public static void main (String args[] ){
		Account sca = new Account();
		sca.Deposit(400);
		sca.Deposits(1400);


	}
}
	


