package javaStacksQueuesHashMaps.stacksQueues;

import java.util.Arrays;
import java.util.Stack;

/**
 * Problem 8 (Find the Next Greater Element)
 * For each array value, find the first greater value to its right.
 *
 * Author : Hemang
 * Date : 07-10-2026
 */

public class NextGreaterElement {

    public static int[] findNextGreater(int[] numbers) {
        int[] result = new int[numbers.length];
        Arrays.fill(result, -1);
        Stack<Integer> indices = new Stack<>();

        for (int i = 0; i < numbers.length; i++) {
            // Resolve earlier values when a greater value is found.
            while (!indices.isEmpty()
                    && numbers[indices.peek()] < numbers[i]) {
                result[indices.pop()] = numbers[i];
            }
            indices.push(i);
        }

        return result;
    }

    public static void main(String[] args) {
        int[] numbers = {4, 5, 2, 10, 8};

        System.out.println("Next Greater Elements: "
                + Arrays.toString(findNextGreater(numbers)));
    }
}
