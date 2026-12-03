package javaCollections.javaQueues;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

/**
 * Problem 9 (Queues - First Non-Repeating Character)
 * Track the earliest character that has appeared only once so far.
 *
 * Author : Hemang
 * Date   : 13-10-2026
 */
public class FirstNonRepeatingCharacter {

    public static void main(String[] args) {
        String input = "aabc";
        Map<Character, Integer> frequencies = new HashMap<>();
        Queue<Character> candidates = new ArrayDeque<>();

        // Add each character and update its occurrence count as it arrives.
        for (char character : input.toCharArray()) {
            frequencies.put(character,
                    frequencies.getOrDefault(character, 0) + 1);
            candidates.offer(character);

            // Repeated characters cannot remain at the front as candidates.
            while (!candidates.isEmpty()
                    && frequencies.get(candidates.peek()) > 1) {
                candidates.poll();
            }

            if (candidates.isEmpty()) {
                System.out.println("After '" + character + "': none");
            } else {
                System.out.println("After '" + character + "': "
                        + candidates.peek());
            }
        }
    }
}
