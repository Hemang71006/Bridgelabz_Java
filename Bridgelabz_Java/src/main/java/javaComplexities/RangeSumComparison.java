package javaComplexities;

/**
 * Problem 8 (Runtime Analysis - Repeated Range Sum Queries)
 * Compare scanning an array for every range sum with using a prefix-sum array.
 * Prefix sums use extra memory to make each query faster.
 *
 * Author : Hemang
 * Date : 12-10-2026
 */

public class RangeSumComparison {

    // Preprocessing takes O(N) time and the prefix array uses O(N) space.
    public static long[] buildPrefixSums(int[] values) {
        long[] prefixSums = new long[values.length + 1];

        for (int i = 0; i < values.length; i++) {
            prefixSums[i + 1] = prefixSums[i] + values[i];
        }

        return prefixSums;
    }

    // A prefix-sum range query takes O(1) time.
    public static long sumUsingPrefix(
            long[] prefixSums, int start, int end) {
        validateRange(prefixSums.length - 1, start, end);
        return prefixSums[end + 1] - prefixSums[start];
    }

    // Scanning each requested range takes O(K) time for a range of length K.
    public static long sumByScanning(int[] values, int start, int end) {
        validateRange(values.length, start, end);
        long sum = 0;

        for (int i = start; i <= end; i++) {
            sum += values[i];
        }

        return sum;
    }

    private static void validateRange(int length, int start, int end) {
        if (start < 0 || end < start || end >= length) {
            throw new IllegalArgumentException("Invalid array range.");
        }
    }

    public static void main(String[] args) {
        int[] values = new int[20000];

        for (int i = 0; i < values.length; i++) {
            values[i] = i + 1;
        }

        long start = System.nanoTime();
        long[] prefixSums = buildPrefixSums(values);
        long preprocessingTime = System.nanoTime() - start;

        int rangeStart = 5000;
        int rangeEnd = 15000;
        int queries = 1000;
        long scannedTotal = 0;
        long prefixTotal = 0;

        start = System.nanoTime();
        for (int i = 0; i < queries; i++) {
            scannedTotal += sumByScanning(values, rangeStart, rangeEnd);
        }
        long scanTime = System.nanoTime() - start;

        start = System.nanoTime();
        for (int i = 0; i < queries; i++) {
            prefixTotal += sumUsingPrefix(
                    prefixSums, rangeStart, rangeEnd);
        }
        long prefixTime = System.nanoTime() - start;

        System.out.println("Prefix Build Time: " + preprocessingTime + " ns");
        System.out.println("Repeated Scan Time: " + scanTime + " ns");
        System.out.println("Prefix Query Time: " + prefixTime + " ns");
        System.out.println("Same Query Results: "
                + (scannedTotal == prefixTotal));
    }
}
