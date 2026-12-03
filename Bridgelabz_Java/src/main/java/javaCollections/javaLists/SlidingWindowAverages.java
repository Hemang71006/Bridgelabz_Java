package javaCollections.javaLists;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Problem 8 (Lists - Sliding Window Averages)
 * Calculate each fixed-size window average using a running sum.
 *
 * Author : Hemang
 * Date   : 13-10-2026
 */
public class SlidingWindowAverages {

    public static void main(String[] args) {
        List<Integer> temperatures = Arrays.asList(18, 20, 22, 24, 21, 19);
        int windowSize = 3;
        List<Double> averages = new ArrayList<>();

        if (windowSize <= 0 || windowSize > temperatures.size()) {
            System.out.println("Window size must be between 1 and the list size.");
            return;
        }

        // Calculate the first window sum once before sliding through the list.
        int windowSum = 0;
        for (int index = 0; index < windowSize; index++) {
            windowSum += temperatures.get(index);
        }
        averages.add((double) windowSum / windowSize);

        // Remove the outgoing value and add the incoming value for each step.
        for (int index = windowSize; index < temperatures.size(); index++) {
            windowSum -= temperatures.get(index - windowSize);
            windowSum += temperatures.get(index);
            averages.add((double) windowSum / windowSize);
        }

        System.out.println("Window averages: " + averages);
    }
}
