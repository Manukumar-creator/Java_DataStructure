package Pratices;
  //over riding
class SavingAccount {
	 void Deposit(double amount) {
		System.out.println("Saving Acount: "+amount);
		
		}
}
	
	
 class CurrentAccount extends SavingAccount{
	 @Override
	 void Deposit(double amount) {
			System.out.println("Current Acount: "+amount);

			 
	}
}

public class polymerphasim{
	public static void main (String args[] ){
		SavingAccount sca = new CurrentAccount();
		sca.Deposit(400);

	}
}
	

