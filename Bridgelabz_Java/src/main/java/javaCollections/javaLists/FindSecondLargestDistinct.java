package javaCollections.javaLists;

import java.util.Arrays;
import java.util.List;
import java.util.OptionalInt;

/**
 * Problem 10 (Lists - Find the Second Largest Distinct Value)
 * Find the second-largest value without sorting the list.
 *
 * Author : Hemang
 * Date   : 13-10-2026
 */
public class FindSecondLargestDistinct {

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(12, 45, 28, 45, 33, 12);
        Integer largest = null;
        Integer secondLargest = null;

        // Track the two largest different values in a single pass.
        for (int number : numbers) {
            if (largest == null || number > largest) {
                if (largest == null || number != largest) {
                    secondLargest = largest;
                }
                largest = number;
            } else if (number < largest
                    && (secondLargest == null || number > secondLargest)) {
                secondLargest = number;
            }
        }

        // Report the missing case instead of assuming two unique values exist.
        OptionalInt result = secondLargest == null
                ? OptionalInt.empty() : OptionalInt.of(secondLargest);
        if (result.isPresent()) {
            System.out.println("Second-largest distinct value: " + result.getAsInt());
        } else {
            System.out.println("The list does not contain two distinct values.");
        }
    }
}
