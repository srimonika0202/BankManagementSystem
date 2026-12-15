

package practice1_java;

public class Multithreading_test {

    public static void main(String[] args)
            throws InterruptedException {

        // Create one shared bank account
        SavingsAccount account =
                new SavingsAccount(101, "Sri", 10000);

        // Thread 1
        Thread t1 = new Thread(() -> {
            account.withdraw(7000);
        });

        // Thread 2
        Thread t2 = new Thread(() -> {
            account.withdraw(7000);
        });

        // Start both threads
        t1.start();
        t2.start();

        // Wait for both threads
        t1.join();
        t2.join();

        // Display final balance
        System.out.println(
            "Final Balance: " + account.getBalance()
        );
    }
}
