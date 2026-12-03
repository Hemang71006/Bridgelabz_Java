package javaSortingAlgorithms;

/**
 * Problem 9 (Radix Sort - Sort Non-negative Integer Values)
 * Sort non-negative integer values by processing digits from right to left.
 *
 * Author : Hemang
 * Date : 08-10-2026
 */

public class RadixSortPhoneNumbers {

    public static void radixSort(int[] numbers) {
        int maximum = 0;

        for (int number : numbers) {
            if (number < 0) {
                throw new IllegalArgumentException(
                        "Radix sort requires non-negative values.");
            }
            maximum = Math.max(maximum, number);
        }

        int[] output = new int[numbers.length];

        // Sort by each decimal digit, starting with the ones place.
        for (long place = 1; maximum / place > 0; place *= 10) {
            int[] counts = new int[10];

            for (int number : numbers) {
                int digit = (int) ((number / place) % 10);
                counts[digit]++;
            }

            for (int i = 1; i < counts.length; i++) {
                counts[i] += counts[i - 1];
            }

            for (int i = numbers.length - 1; i >= 0; i--) {
                int digit = (int) ((numbers[i] / place) % 10);
                output[--counts[digit]] = numbers[i];
            }

            System.arraycopy(output, 0, numbers, 0, numbers.length);
        }
    }

    public static void main(String[] args) {
        int[] values = {987654321, 415555012, 212555019, 650123456};

        radixSort(values);

        System.out.print("Sorted Integer Values: ");
        for (int value : values) {
            System.out.print(value + " ");
        }
    }
}
