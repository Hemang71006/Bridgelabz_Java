package javaCollections.javaMaps;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Problem 10 (Maps - Sort Entries by Value)
 * Display a score map from the highest score to the lowest.
 *
 * Author : Hemang
 * Date   : 13-10-2026
 */
public class SortMapEntriesByValue {

    public static void main(String[] args) {
        Map<String, Integer> scores = new HashMap<>();
        scores.put("Mira", 89);
        scores.put("Asha", 96);
        scores.put("Dev", 89);

        // Copy entries to a list because maps do not promise sorted iteration.
        List<Map.Entry<String, Integer>> sortedEntries =
                new ArrayList<>(scores.entrySet());

        // Sort by descending score, then alphabetically when scores are equal.
        sortedEntries.sort(Comparator
                .comparing(Map.Entry<String, Integer>::getValue)
                .reversed()
                .thenComparing(Map.Entry::getKey));

        for (Map.Entry<String, Integer> entry : sortedEntries) {
            System.out.println(entry.getKey() + " scored " + entry.getValue());
        }
    }
}
