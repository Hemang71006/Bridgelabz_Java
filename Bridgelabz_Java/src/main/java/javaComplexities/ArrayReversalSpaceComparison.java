package javaComplexities;

import java.util.Arrays;

/**
 * Problem 9 (Runtime Analysis - Array Reversal Space Usage)
 * Compare reversing an array in place with creating a reversed copy.
 * Both approaches take linear time but use different extra space.
 *
 * Author : Hemang
 * Date : 12-10-2026
 */

public class ArrayReversalSpaceComparison {

    // Swapping from both ends takes O(N) time and O(1) extra space.
    public static void reverseInPlace(int[] values) {
        int left = 0;
        int right = values.length - 1;

        while (left < right) {
            int temp = values[left];
            values[left] = values[right];
            values[right] = temp;
            left++;
            right--;
        }
    }

    // Filling a new array takes O(N) time and O(N) extra space.
    public static int[] reverseUsingCopy(int[] values) {
        int[] reversed = new int[values.length];

        for (int i = 0; i < values.length; i++) {
            reversed[i] = values[values.length - 1 - i];
        }

        return reversed;
    }

    public static void main(String[] args) {
        int[] original = {4, 8, 15, 16, 23, 42};
        int[] inPlaceValues = original.clone();

        reverseInPlace(inPlaceValues);
        int[] copiedValues = reverseUsingCopy(original);

        System.out.println("In-Place Result: "
                + Arrays.toString(inPlaceValues));
        System.out.println("Copied Result: "
                + Arrays.toString(copiedValues));
        System.out.println("Results Match: "
                + Arrays.equals(inPlaceValues, copiedValues));
        System.out.println("Original Unchanged by Copy: "
                + Arrays.equals(original, new int[]{4, 8, 15, 16, 23, 42}));
    }
}
