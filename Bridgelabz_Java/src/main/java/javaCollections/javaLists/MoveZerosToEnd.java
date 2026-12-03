package javaCollections.javaLists;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Problem 7 (Lists - Move Zeros to the End)
 * Move zero values without changing the order of other values.
 *
 * Author : Hemang
 * Date   : 13-10-2026
 */
public class MoveZerosToEnd {

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(0, 5, 0, 3, 8, 0, 2);
        List<Integer> rearranged = new ArrayList<>();
        int zeroCount = 0;

        // Copy non-zero values first, preserving their original order.
        for (int number : numbers) {
            if (number == 0) {
                zeroCount++;
            } else {
                rearranged.add(number);
            }
        }

        // Add the same number of zeros at the end of the result.
        for (int index = 0; index < zeroCount; index++) {
            rearranged.add(0);
        }

        System.out.println("After moving zeros: " + rearranged);
    }
}
