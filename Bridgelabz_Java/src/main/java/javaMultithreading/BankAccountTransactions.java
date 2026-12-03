package javaMultithreading;

/**
 * Problem 4: Synchronized Bank Account Transactions
 * Protect a shared account balance while multiple threads withdraw money.
 *
 * Author : Hemang
 * Date   : 23-10-2026
 */
public class BankAccountTransactions {

    // This balance is shared by all transaction threads.
    static class BankAccount {
        private int balance;

        BankAccount(int openingBalance) {
            balance = openingBalance;
        }

        // Synchronization makes the balance check and update one safe operation.
        synchronized boolean withdraw(int amount) {
            if (amount <= 0 || amount > balance) {
                return false;
            }

            balance -= amount;
            return true;
        }

        synchronized int getBalance() {
            return balance;
        }
    }

    public static void main(String[] args) {
        // Both workers compete to withdraw from the same limited balance.
        BankAccount account = new BankAccount(100);
        Runnable withdrawal = () -> {
            int amount = 70;
            if (account.withdraw(amount)) {
                System.out.println(Thread.currentThread().getName()
                        + " withdrew $" + amount);
            } else {
                System.out.println(Thread.currentThread().getName()
                        + " could not withdraw $" + amount);
            }
        };

        Thread firstCustomer = new Thread(withdrawal, "Customer-1");
        Thread secondCustomer = new Thread(withdrawal, "Customer-2");

        // Start both requests and wait for both account operations to finish.
        firstCustomer.start();
        secondCustomer.start();

        try {
            firstCustomer.join();
            secondCustomer.join();
        } catch (InterruptedException exception) {
            firstCustomer.interrupt();
            secondCustomer.interrupt();
            Thread.currentThread().interrupt();
            System.out.println("Transaction wait interrupted.");
        }

        // The synchronized getter reports the final consistent balance.
        System.out.println("Remaining balance: $" + account.getBalance());
    }
}
