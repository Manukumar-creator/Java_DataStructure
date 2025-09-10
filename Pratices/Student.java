package Pratices;



// Encapsulation using getter and setter

class Student {
	
    private double balance=4000;   // private: accessible only inside Student class
    
    public void setbalance(double deposit) {
    	  balance += deposit ;                                              // Setter method
     }
    
    public double getbalance() {           // Getter method
        return balance;
    }
    public void withdrawn(double amount) {
    	if(balance >= amount) {
    		balance -= amount;
    		System.out.println("The withdrawn amount: "+ amount);
    	}else {
    		System.out.println("Insuffiecient amount");
    		
    	}
    }


    public static void main(String[] args) {
        Student sc = new Student();     // Create object of Student
        sc.setbalance(1000);             // Set the name
        System.out.println("amount fixed of the student: " + sc.getbalance()); 
        
        
        sc.withdrawn(400);
        System.out.println("amount withdrwan and balnce is: " + sc.getbalance()); 

        
        
    }
}
