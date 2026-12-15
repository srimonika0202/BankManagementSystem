package practice1_java;

public class CurrentAccount extends Account implements Transaction  {
	private double overdraftLimit = 2000;                
	CurrentAccount(int accountnumber, String name, double balance) {
        super(accountnumber,name,balance);
   }
	@Override
	synchronized void withdraw(double amount) {
	    double current = getBalance();
	    if (amount <= current + overdraftLimit) {
	        setBalance(current - amount);
	    } else {
	        System.out.println("Overdraft limit exceeded");
	    }
	}


	@Override
	public void calculateInterest() {

	    System.out.println("Current Account: No Interest");
	}
	public static void main(String[] args) {

	    Account a1 = new SavingsAccount(101, "Sri", 10000);
	    Account a2 = new CurrentAccount(102, "Moni", 1000);

	    a1.withdraw(9500);
	    a2.withdraw(2500);

	    a1.display();
	    a2.display();
	}
 }

