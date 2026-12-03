package javaGenerics;

import java.util.Arrays;
import java.util.List;

/**
 * Problem Statement:
 * Find the largest value in lists of different comparable types
 * using one bounded generic method.
 *
 * Author: Hemang
 * Date: 14-10-2026
 */
public class GenericMethodUtility {

    // The bound guarantees that values can be compared with each other.
    static <T extends Comparable<? super T>> T findMaximum(List<T> values) {
        if (values.isEmpty()) {
            throw new IllegalArgumentException("The list must not be empty.");
        }

        T maximum = values.get(0);

        // Compare each value and keep the largest one found so far.
        for (T value : values) {
            if (value.compareTo(maximum) > 0) {
                maximum = value;
            }
        }

        return maximum;
    }

    public static void main(String[] args) {
        // The same method works with numbers and text.
        List<Integer> temperatures = Arrays.asList(18, 24, 21, 29);
        List<String> roomNames = Arrays.asList("Oak", "Maple", "Cedar");

        System.out.println("Highest temperature: "
                + findMaximum(temperatures));
        System.out.println("Alphabetically last room: "
                + findMaximum(roomNames));
    }
}
