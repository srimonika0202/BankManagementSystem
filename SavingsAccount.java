package practice1_java;

public class SavingsAccount extends Account implements Transaction,BillPayment  {
    SavingsAccount(int accountnumber, String name, double balance) {
         super(accountnumber,name,balance);
    }
    
@Override
synchronized void withdraw(double amount) {

    double current = getBalance();

    if (amount > 0 && current - amount >= 500) {

        setBalance(current - amount);

        System.out.println("Withdrawal successful: " + amount);

    } else {

        System.out.println(
            "Minimum balance of 500 must be maintained"
        );
    }
}

    @Override
    public void calculateInterest() {

        double interest = getBalance() * 0.05;

        System.out.println("Savings Interest: " + interest);
    }
    @Override
    public void transfer(double amount) {

        System.out.println("Transferred: " + amount);
    }
    @Override
    public void payBill(double amount) {
        System.out.println("Bill paid: " + amount);
    }

    
    public static void main(String[] args) {
    	SavingsAccount s1 = new SavingsAccount(123, "Sri", 10000);

    	s1.display();

    	s1.withdraw(9000);
    	s1.display();

    	s1.withdraw(1000);
    	s1.display();
	 	   
}
}
