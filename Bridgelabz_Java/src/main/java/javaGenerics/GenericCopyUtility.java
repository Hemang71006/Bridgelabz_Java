package javaGenerics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Problem Statement:
 * Copy values from a producer list into a destination that can accept
 * the values, using upper- and lower-bounded wildcards.
 *
 * Author: Hemang
 * Date: 14-10-2026
 */
public class GenericCopyUtility {

    // Read from an extending source and write to a supertype destination.
    static <T> void copyAll(List<? extends T> source,
                            List<? super T> destination) {
        for (T value : source) {
            destination.add(value);
        }
    }

    public static void main(String[] args) {
        // Integers are produced by the source list.
        List<Integer> dailyCounts = Arrays.asList(12, 18, 25);

        // Number is a supertype of Integer and can safely receive each value.
        List<Number> combinedCounts = new ArrayList<>();
        copyAll(dailyCounts, combinedCounts);

        // Display the copied values from the destination list.
        System.out.println("Combined counts: " + combinedCounts);
    }
}
