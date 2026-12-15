package practice1_java;

import java.util.Scanner;

public class demo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankManager manager = new BankManager();
        int choice;

        do {

            System.out.println("\n===== BANK ACCOUNT MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Savings Account");
            System.out.println("2. Create Current Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Check Balance");
            System.out.println("6. Display All Accounts");
            System.out.println("7. Calculate Interest");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

            case 1:

                System.out.print("Enter Account Number: ");
                int savingsNumber = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter Name: ");
                String savingsName = sc.nextLine();
                System.out.println();

                System.out.print("Enter Initial Balance: ");
                double savingsBalance = sc.nextDouble();

                Account savings =new SavingsAccount(savingsNumber,savingsName,savingsBalance);

                manager.addAccount(savings);

                break;


            case 2:

                System.out.println("Enter Account Number: ");
                int currentNumber = sc.nextInt();
                sc.nextLine();

                System.out.println("Enter Name: ");
                String currentName = sc.nextLine();

                System.out.println("Enter Initial Balance: ");
                double currentBalance = sc.nextDouble();

                Account current=new CurrentAccount(currentNumber,currentName,currentBalance);

                manager.addAccount(current);

                break;


            case 3:

                System.out.print("Enter Account Number: ");
                int depositNumber = sc.nextInt();

                System.out.print("Enter Amount: ");
                double depositAmount = sc.nextDouble();

                manager.deposit(depositNumber,depositAmount);

                break;


            case 4:

                System.out.print("Enter Account Number: ");
                int withdrawNumber = sc.nextInt();

                System.out.print("Enter Amount: ");
                double withdrawAmount = sc.nextDouble();

                manager.withdraw(withdrawNumber,withdrawAmount);

                break;


            case 5:

                System.out.print("Enter Account Number: ");
                int balanceNumber = sc.nextInt();

                manager.checkBalance(balanceNumber);

                break;


            case 6:

                manager.displayAllAccounts();

                break;


            case 7:

                System.out.print("Enter Account Number: ");
                int interestNumber = sc.nextInt();

                manager.calculateInterest(interestNumber);

                break;


            case 8:

                System.out.println("Thank you for using the Bank System!");

                break;


            default:

                System.out.println("Invalid choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}
