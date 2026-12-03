package javaStacksQueuesHashMaps.hashMaps;

import java.util.HashMap;
import java.util.Map;

/**
 * Problem 12 (Find the First Unique Character)
 * Find the first character in a string that appears only once.
 *
 * Author : Hemang
 * Date : 07-10-2026
 */

public class FirstUniqueCharacter {

    public static Character findFirstUnique(String input) {
        Map<Character, Integer> frequencies = new HashMap<>();

        for (int i = 0; i < input.length(); i++) {
            char current = input.charAt(i);
            frequencies.put(current, frequencies.getOrDefault(current, 0) + 1);
        }

        // Scan in original order to find the first character with count one.
        for (int i = 0; i < input.length(); i++) {
            char current = input.charAt(i);
            if (frequencies.get(current) == 1) {
                return current;
            }
        }

        return null;
    }

    public static void main(String[] args) {
        String input = "swiss";
        Character result = findFirstUnique(input);

        System.out.println("First Unique Character: "
                + (result == null ? "None" : result));
    }
}
