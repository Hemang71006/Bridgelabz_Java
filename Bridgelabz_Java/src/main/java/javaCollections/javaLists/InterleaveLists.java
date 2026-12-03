package javaCollections.javaLists;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Problem 9 (Lists - Interleave Two Lists)
 * Alternate values from two lists, including any leftover values.
 *
 * Author : Hemang
 * Date   : 13-10-2026
 */
public class InterleaveLists {

    public static void main(String[] args) {
        List<String> names = Arrays.asList("Asha", "Dev", "Mira");
        List<Integer> scores = Arrays.asList(82, 91);
        List<Object> interleaved = new ArrayList<>();
        int sharedLength = Math.min(names.size(), scores.size());

        // Add one value from each list while both have remaining elements.
        for (int index = 0; index < sharedLength; index++) {
            interleaved.add(names.get(index));
            interleaved.add(scores.get(index));
        }

        // Preserve remaining values when the input lists have different sizes.
        for (int index = sharedLength; index < names.size(); index++) {
            interleaved.add(names.get(index));
        }
        for (int index = sharedLength; index < scores.size(); index++) {
            interleaved.add(scores.get(index));
        }

        System.out.println("Interleaved values: " + interleaved);
    }
}
