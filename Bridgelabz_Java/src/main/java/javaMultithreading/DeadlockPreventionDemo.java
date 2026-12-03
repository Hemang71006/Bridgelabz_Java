package javaMultithreading;

/**
 * Problem 9: Deadlock Prevention with Consistent Lock Ordering
 * Opposite lock orders can deadlock; always acquire account locks
 * in the same order to prevent circular waiting.
 *
 * Author : Hemang
 * Date   : 23-10-2026
 */
public class DeadlockPreventionDemo {

    static class Account {
        private static int nextLockOrder = 1;
        private final int lockOrder;
        private int balance;

        Account(int balance) {
            synchronized (Account.class) {
                lockOrder = nextLockOrder++;
            }
            this.balance = balance;
        }

        // Lock accounts in their unique order, even for opposite transfers.
        static void transfer(Account from, Account to, int amount) {
            if (from == to || amount <= 0) {
                return;
            }

            Account firstLock = from.lockOrder < to.lockOrder ? from : to;
            Account secondLock = firstLock == from ? to : from;

            synchronized (firstLock) {
                synchronized (secondLock) {
                    if (from.balance >= amount) {
                        from.balance -= amount;
                        to.balance += amount;
                    }
                }
            }
        }

        synchronized int getBalance() {
            return balance;
        }
    }

    public static void main(String[] args) {
        // Both workers transfer in opposite directions to exercise lock ordering.
        Account firstAccount = new Account(1000);
        Account secondAccount = new Account(1000);

        Thread firstWorker = new Thread(() -> {
            for (int transfer = 0; transfer < 100; transfer++) {
                Account.transfer(firstAccount, secondAccount, 1);
            }
        }, "First-Transfer");

        Thread secondWorker = new Thread(() -> {
            for (int transfer = 0; transfer < 100; transfer++) {
                Account.transfer(secondAccount, firstAccount, 1);
            }
        }, "Second-Transfer");

        // Consistent ordering prevents the workers from waiting in a cycle.
        firstWorker.start();
        secondWorker.start();

        try {
            firstWorker.join();
            secondWorker.join();
        } catch (InterruptedException exception) {
            firstWorker.interrupt();
            secondWorker.interrupt();
            Thread.currentThread().interrupt();
            System.out.println("Transfer wait interrupted.");
        }

        // The total remains unchanged after the concurrent transfers.
        System.out.println("First account balance: " + firstAccount.getBalance());
        System.out.println("Second account balance: " + secondAccount.getBalance());
        System.out.println("Combined balance: "
                + (firstAccount.getBalance() + secondAccount.getBalance()));
    }
}
