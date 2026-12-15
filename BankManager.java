package practice1_java;

import java.util.ArrayList;
public class BankManager {

    private ArrayList<Account> accounts = new ArrayList<>();

    // Add account
    public void addAccount(Account account) {

        accounts.add(account);

        System.out.println("Account created successfully!");
    }

    // Search account
    public Account findAccount(int accountNumber) {

        for (Account account : accounts) {

            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }

        return null;
    }

    // Display all accounts
    public void displayAllAccounts() {

        if (accounts.isEmpty()) {

            System.out.println("No accounts available.");

        } else {

            for (Account account : accounts) {

                account.display();
            }
        }
    }

    // Deposit
    public void deposit(int accountNumber, double amount) {

        Account account = findAccount(accountNumber);

        if (account != null) {

            account.deposit(amount);

        } else {

            System.out.println("Account not found!");
        }
    }

    // Withdraw
    public void withdraw(int accountNumber, double amount) {

        Account account = findAccount(accountNumber);

        if (account != null) {

            account.withdraw(amount);

        } else {

            System.out.println("Account not found!");
        }
    }

    // Check balance
    public void checkBalance(int accountNumber) {

        Account account = findAccount(accountNumber);

        if (account != null) {

            System.out.println("Current Balance: "
                    + account.getBalance());

        } else {

            System.out.println("Account not found!");
        }
    }

    // Calculate interest
    public void calculateInterest(int accountNumber) {

        Account account = findAccount(accountNumber);

        if (account != null) {

            account.calculateInterest();

        } else {

            System.out.println("Account not found!");
        }
    }
}
