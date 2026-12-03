package javaMultithreading;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Problem 6: Thread Lifecycle Demonstration
 * Observe common thread states using bounded coordination and locks.
 *
 * Author : Hemang
 * Date   : 23-10-2026
 */
public class ThreadLifecycleDemonstration {

    // Wait briefly between state checks instead of spinning continuously.
    private static void waitForState(Thread thread, Thread.State expectedState)
            throws InterruptedException {
        long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(2);

        while (thread.getState() != expectedState
                && System.nanoTime() < deadline) {
            Thread.sleep(5);
        }

        if (thread.getState() != expectedState) {
            throw new IllegalStateException(
                    "Timed out waiting for state " + expectedState);
        }
    }

    private static void demonstrateStates() throws InterruptedException {
        Object waitMonitor = new Object();
        Object sharedLock = new Object();
        CountDownLatch waitingThreadStarted = new CountDownLatch(1);
        CountDownLatch lockOwnerStarted = new CountDownLatch(1);
        CountDownLatch releaseLockOwner = new CountDownLatch(1);
        CountDownLatch blockedThreadStarted = new CountDownLatch(1);
        CountDownLatch timedThreadStarted = new CountDownLatch(1);
        AtomicReference<Thread.State> observedRunnableState =
                new AtomicReference<>();

        // This thread records RUNNABLE, then waits on a monitor.
        Thread waitingThread = new Thread(() -> {
            observedRunnableState.set(Thread.currentThread().getState());
            waitingThreadStarted.countDown();

            synchronized (waitMonitor) {
                try {
                    waitMonitor.wait();
                } catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                }
            }
        }, "Waiting-Thread");

        // This thread keeps a monitor while waiting on a latch.
        Thread lockOwner = new Thread(() -> {
            synchronized (sharedLock) {
                lockOwnerStarted.countDown();
                try {
                    releaseLockOwner.await();
                } catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                }
            }
        }, "Lock-Owner");

        // This thread becomes BLOCKED while the lock owner holds the monitor.
        Thread blockedThread = new Thread(() -> {
            blockedThreadStarted.countDown();
            synchronized (sharedLock) {
                System.out.println("Blocked thread acquired the lock.");
            }
        }, "Blocked-Thread");

        // Sleeping places this thread in TIMED_WAITING until it is interrupted.
        Thread timedThread = new Thread(() -> {
            timedThreadStarted.countDown();
            try {
                Thread.sleep(TimeUnit.SECONDS.toMillis(5));
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }
        }, "Timed-Thread");

        Thread[] threads = {waitingThread, lockOwner, blockedThread, timedThread};

        try {
            // A thread that has not been started is in the NEW state.
            System.out.println("NEW: " + waitingThread.getState());
            waitingThread.start();
            waitingThreadStarted.await();
            System.out.println("RUNNABLE: " + observedRunnableState.get());

            // Wait until the worker has entered Object.wait().
            waitForState(waitingThread, Thread.State.WAITING);
            System.out.println("WAITING: " + waitingThread.getState());

            // Notify the waiting thread so it can complete.
            synchronized (waitMonitor) {
                waitMonitor.notifyAll();
            }
            waitingThread.join();
            System.out.println("TERMINATED: " + waitingThread.getState());

            // Hold the monitor before starting a thread that needs the same lock.
            lockOwner.start();
            lockOwnerStarted.await();
            blockedThread.start();
            blockedThreadStarted.await();
            waitForState(blockedThread, Thread.State.BLOCKED);
            System.out.println("BLOCKED: " + blockedThread.getState());

            // Release the monitor so both threads can terminate normally.
            releaseLockOwner.countDown();
            lockOwner.join();
            blockedThread.join();

            // Observe a timed sleep, then interrupt it instead of waiting five seconds.
            timedThread.start();
            timedThreadStarted.await();
            waitForState(timedThread, Thread.State.TIMED_WAITING);
            System.out.println("TIMED_WAITING: " + timedThread.getState());
            timedThread.interrupt();
            timedThread.join();
        } finally {
            // Release all coordination points if the main thread exits early.
            releaseLockOwner.countDown();
            synchronized (waitMonitor) {
                waitMonitor.notifyAll();
            }

            for (Thread thread : threads) {
                if (thread.isAlive()) {
                    thread.interrupt();
                }
            }
        }
    }

    public static void main(String[] args) {
        try {
            demonstrateStates();
        } catch (InterruptedException exception) {
            // Restore the main thread's interrupt status after coordination stops.
            Thread.currentThread().interrupt();
            System.out.println("Lifecycle demonstration interrupted.");
        }
    }
}
