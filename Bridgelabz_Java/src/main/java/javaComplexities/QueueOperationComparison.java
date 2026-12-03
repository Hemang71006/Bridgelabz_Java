package javaComplexities;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem 7 (Runtime Analysis - Removing Items from the Front)
 * Compare front removal from an array with removal from an ArrayDeque.
 * Both approaches remove the same values but have different time complexity.
 *
 * Author : Hemang
 * Date : 12-10-2026
 */

public class QueueOperationComparison {

    // Shifting the remaining elements makes each front removal O(N).
    // Removing all N elements takes O(N^2) time and O(1) extra space.
    public static long removeFromArray(int[] values) {
        int size = values.length;
        long sum = 0;

        while (size > 0) {
            sum += values[0];

            for (int i = 1; i < size; i++) {
                values[i - 1] = values[i];
            }

            size--;
        }

        return sum;
    }

    // ArrayDeque removes from the front in amortized O(1) time.
    // Removing all N elements takes O(N) time; the existing queue uses O(N) space.
    public static long removeFromQueue(Deque<Integer> queue) {
        long sum = 0;

        while (!queue.isEmpty()) {
            sum += queue.removeFirst();
        }

        return sum;
    }

    public static void main(String[] args) {
        int size = 12000;
        int[] values = new int[size];
        Deque<Integer> queue = new ArrayDeque<>();

        for (int i = 0; i < size; i++) {
            values[i] = i + 1;
            queue.addLast(i + 1);
        }

        long start = System.nanoTime();
        long arraySum = removeFromArray(values);
        long arrayTime = System.nanoTime() - start;

        start = System.nanoTime();
        long queueSum = removeFromQueue(queue);
        long queueTime = System.nanoTime() - start;

        System.out.println("Array Front Removal Time: " + arrayTime + " ns");
        System.out.println("ArrayDeque Removal Time: " + queueTime + " ns");
        System.out.println("Same Values Removed: " + (arraySum == queueSum));
    }
}
