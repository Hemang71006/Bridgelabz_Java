package javaMultithreading;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Problem 10: Scheduled Task Manager
 * Run a repeated task on a schedule and shut down the scheduler cleanly.
 *
 * Author : Hemang
 * Date   : 23-10-2026
 */
public class ScheduledTaskManager {

    public static void main(String[] args) {
        // Use one scheduler thread for the repeated status task.
        ScheduledExecutorService scheduler =
                Executors.newSingleThreadScheduledExecutor();
        AtomicInteger completedRuns = new AtomicInteger();
        CountDownLatch allRunsFinished = new CountDownLatch(3);

        // Schedule three short status updates at a fixed interval.
        ScheduledFuture<?> scheduledTask = scheduler.scheduleAtFixedRate(() -> {
            int runNumber = completedRuns.incrementAndGet();
            System.out.println("Scheduled check " + runNumber + " completed.");
            allRunsFinished.countDown();
        }, 0, 100, TimeUnit.MILLISECONDS);

        try {
            // Wait with a timeout so an unexpected task failure cannot hang main.
            if (!allRunsFinished.await(2, TimeUnit.SECONDS)) {
                throw new IllegalStateException("Scheduled checks did not finish in time.");
            }
        } catch (InterruptedException exception) {
            // Cancel the repeating task if the coordinating thread is interrupted.
            scheduledTask.cancel(true);
            Thread.currentThread().interrupt();
            System.out.println("Waiting for scheduled checks was interrupted.");
        } finally {
            // Cancel future repetitions and release the scheduler's worker thread.
            scheduledTask.cancel(false);
            scheduler.shutdown();

            try {
                if (!scheduler.awaitTermination(2, TimeUnit.SECONDS)) {
                    scheduler.shutdownNow();
                }
            } catch (InterruptedException exception) {
                scheduler.shutdownNow();
                Thread.currentThread().interrupt();
                System.out.println("Scheduler shutdown was interrupted.");
            }
        }
    }
}
