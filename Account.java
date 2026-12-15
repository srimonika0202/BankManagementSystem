package practice1_java;

public abstract class Account {
	  public abstract void calculateInterest();
	    private int accountNumber;
	    private String name;
	    private double balance;
       
	    Account(int accountNumber,String name,double balance ){
	    	 this.accountNumber=accountNumber;
	    	 this.name=name;
	    	 this.balance=balance;
	    }
	    synchronized void deposit(double amount) {
	        balance = balance + amount;
	    }
	    synchronized void withdraw(double amount) {
	    	if (amount <= balance) {
	    	    balance = balance - amount;
	    	}
	    	else {
	    	    System.out.println("Insufficient balance");
	    	}
	    }
	    public synchronized double getBalance() {
	        return balance;
	    }
	    public synchronized void setBalance(double balance) {
	        this.balance=balance;
	    }
	    void display() {

	   	 System.out.println("AccNo: "+accountNumber);

	   	 System.out.println("Name: "+name);

	   	 System.out.println("Balance: "+balance);

	    }
	    
}
