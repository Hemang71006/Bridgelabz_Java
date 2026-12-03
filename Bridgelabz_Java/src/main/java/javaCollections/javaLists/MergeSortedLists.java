package javaCollections.javaLists;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Problem 6 (Lists - Merge Two Sorted Lists)
 * Combine two sorted lists into one sorted result.
 *
 * Author : Hemang
 * Date   : 13-10-2026
 */
public class MergeSortedLists {

    public static void main(String[] args) {
        List<Integer> first = Arrays.asList(1, 4, 7, 10);
        List<Integer> second = Arrays.asList(2, 3, 8, 11);
        List<Integer> merged = new ArrayList<>();

        int firstIndex = 0;
        int secondIndex = 0;

        // Compare current elements and append the smaller one each time.
        while (firstIndex < first.size() && secondIndex < second.size()) {
            if (first.get(firstIndex) <= second.get(secondIndex)) {
                merged.add(first.get(firstIndex++));
            } else {
                merged.add(second.get(secondIndex++));
            }
        }

        // Append any remaining values after one list has been fully read.
        while (firstIndex < first.size()) {
            merged.add(first.get(firstIndex++));
        }
        while (secondIndex < second.size()) {
            merged.add(second.get(secondIndex++));
        }

        System.out.println("Merged sorted list: " + merged);
    }
}
