package javaStacksQueuesHashMaps.hashMaps;

import java.util.HashMap;
import java.util.Map;

/**
 * Problem 13 (Count Distinct Elements in Each Window)
 * Count the different values in every fixed-size array window.
 *
 * Author : Hemang
 * Date : 07-10-2026
 */

public class CountDistinctElementsInWindow {

    public static int[] countDistinct(int[] numbers, int windowSize) {
        if (windowSize <= 0 || windowSize > numbers.length) {
            throw new IllegalArgumentException("Invalid window size.");
        }

        Map<Integer, Integer> frequencies = new HashMap<>();
        int[] counts = new int[numbers.length - windowSize + 1];

        for (int i = 0; i < windowSize; i++) {
            frequencies.put(numbers[i],
                    frequencies.getOrDefault(numbers[i], 0) + 1);
        }
        counts[0] = frequencies.size();

        for (int end = windowSize; end < numbers.length; end++) {
            int outgoing = numbers[end - windowSize];
            int outgoingCount = frequencies.get(outgoing);

            if (outgoingCount == 1) {
                frequencies.remove(outgoing);
            } else {
                frequencies.put(outgoing, outgoingCount - 1);
            }

            int incoming = numbers[end];
            frequencies.put(incoming,
                    frequencies.getOrDefault(incoming, 0) + 1);
            counts[end - windowSize + 1] = frequencies.size();
        }

        return counts;
    }

    public static void main(String[] args) {
        int[] numbers = {1, 2, 1, 3, 4, 2, 3};
        int windowSize = 4;

        System.out.println("Distinct Counts: "
                + java.util.Arrays.toString(
                        countDistinct(numbers, windowSize)));
    }
}
