package javaCollections.javaQueues;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * Problem 8 (Queues - Recent Request Counter)
 * Count requests that arrived within the latest time window.
 *
 * Author : Hemang
 * Date   : 13-10-2026
 */
public class RecentRequestCounter {

    private static final long WINDOW_SECONDS = 10;

    public static void main(String[] args) {
        Queue<Long> requestTimes = new ArrayDeque<>();
        long[] incomingTimes = {1, 3, 8, 12, 14};

        // Process request timestamps in chronological order.
        for (long currentTime : incomingTimes) {
            requestTimes.offer(currentTime);

            // Discard requests that are older than the active time window.
            while (!requestTimes.isEmpty()
                    && currentTime - requestTimes.peek() > WINDOW_SECONDS) {
                requestTimes.poll();
            }

            System.out.println("Requests in the last "
                    + WINDOW_SECONDS + " seconds: " + requestTimes.size());
        }
    }
}
