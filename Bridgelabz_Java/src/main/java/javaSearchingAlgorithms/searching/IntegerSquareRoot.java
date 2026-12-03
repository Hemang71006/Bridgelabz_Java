package javaSearchingAlgorithms.searching;

/**
 * Problem 9 (Find the Integer Square Root Using Binary Search)
 * Find the greatest integer whose square is less than
 * or equal to a non-negative input number.
 *
 * Author : Hemang
 * Date : 09-10-2026
 */

public class IntegerSquareRoot {

    // Binary search takes O(log N) time and O(1) extra space.
    public static int floorSquareRoot(int number) {
        if (number < 0) {
            throw new IllegalArgumentException(
                    "Number must be non-negative.");
        }

        int left = 0;
        int right = number;
        int result = 0;

        while (left <= right) {
            int middle = left + (right - left) / 2;

            // Use long multiplication to avoid integer overflow.
            long square = (long) middle * middle;

            if (square == number) {
                return middle;
            } else if (square < number) {
                result = middle;
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int number = 30;

        System.out.println("Floor Square Root of " + number + ": "
                + floorSquareRoot(number));
    }
}
