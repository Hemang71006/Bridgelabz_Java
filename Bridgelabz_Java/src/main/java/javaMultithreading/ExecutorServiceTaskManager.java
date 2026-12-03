package javaMultithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Problem 7: Executor Service Task Manager
 * Run independent jobs on a fixed-size worker pool.
 *
 * Author : Hemang
 * Date   : 23-10-2026
 */
public class ExecutorServiceTaskManager {

    public static void main(String[] args) {
        // Limit concurrent workers while allowing submitted tasks to be queued.
        ExecutorService executor = Executors.newFixedThreadPool(2);

        // Submit four small jobs for the pool to distribute among its workers.
        for (int taskNumber = 1; taskNumber <= 4; taskNumber++) {
            int currentTask = taskNumber;
            executor.submit(() -> {
                System.out.println("Task " + currentTask + " started by "
                        + Thread.currentThread().getName());

                try {
                    Thread.sleep(100);
                } catch (InterruptedException exception) {
                    // Allow the executor to cancel this task during shutdown.
                    Thread.currentThread().interrupt();
                    System.out.println("Task " + currentTask + " interrupted.");
                    return;
                }

                System.out.println("Task " + currentTask + " completed.");
            });
        }

        // Stop accepting new work and wait for submitted tasks to finish.
        executor.shutdown();
        try {
            if (!executor.awaitTermination(3, TimeUnit.SECONDS)) {
                System.out.println("Tasks exceeded the wait; cancelling remaining work.");
                executor.shutdownNow();
            }
        } catch (InterruptedException exception) {
            // Request cancellation and preserve the main thread's interruption.
            executor.shutdownNow();
            Thread.currentThread().interrupt();
            System.out.println("Task manager interrupted.");
        }
    }
}
