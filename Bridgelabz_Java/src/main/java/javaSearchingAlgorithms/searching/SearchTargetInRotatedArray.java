package javaSearchingAlgorithms.searching;

/**
 * Problem 10 (Search for a Target in a Rotated Sorted Array)
 * Search for a target in a rotated sorted array containing
 * distinct values.
 *
 * Author : Hemang
 * Date : 09-10-2026
 */

public class SearchTargetInRotatedArray {

    // Each binary-search step identifies which half remains sorted.
    public static int search(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;

        while (left <= right) {
            int middle = left + (right - left) / 2;

            if (numbers[middle] == target) {
                return middle;
            }

            if (numbers[left] <= numbers[middle]) {
                if (numbers[left] <= target && target < numbers[middle]) {
                    right = middle - 1;
                } else {
                    left = middle + 1;
                }
            } else if (numbers[middle] < target
                    && target <= numbers[right]) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] numbers = {6, 7, 8, 1, 2, 3, 4, 5};
        int target = 3;

        System.out.println("Target Index: " + search(numbers, target));
    }
}
