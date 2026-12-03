package javaMultithreading;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * Problem 8: Callable and Future Results
 * Submit calculations that return values from worker threads.
 *
 * Author : Hemang
 * Date   : 23-10-2026
 */
public class CallableFutureResults {

    public static void main(String[] args) {
        // Create a small pool for calculations that produce return values.
        ExecutorService executor = Executors.newFixedThreadPool(3);
        List<Future<Integer>> results = new ArrayList<>();

        // A Callable returns its square when the Future is collected.
        for (int number = 2; number <= 4; number++) {
            int value = number;
            Callable<Integer> calculation = () -> value * value;
            results.add(executor.submit(calculation));
        }

        try {
            // Future.get waits for each worker and retrieves its result.
            for (int index = 0; index < results.size(); index++) {
                System.out.println("Square result " + (index + 1)
                        + ": " + results.get(index).get());
            }
        } catch (InterruptedException exception) {
            // Cancel unfinished calculations and preserve the interrupt signal.
            executor.shutdownNow();
            Thread.currentThread().interrupt();
            System.out.println("Waiting for calculation results was interrupted.");
        } catch (ExecutionException exception) {
            // Report the worker failure rather than hiding the failed computation.
            executor.shutdownNow();
            System.out.println("A calculation failed: "
                    + exception.getCause().getMessage());
        } finally {
            // Shut down the pool after all results have been handled.
            executor.shutdown();
        }
    }
}
