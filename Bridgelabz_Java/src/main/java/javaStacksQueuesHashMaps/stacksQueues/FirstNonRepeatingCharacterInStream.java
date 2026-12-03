package javaStacksQueuesHashMaps.stacksQueues;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

/**
 * Problem 10 (First Non-repeating Character in a Stream)
 * After each character arrives, report the first character
 * seen exactly once so far.
 *
 * Author : Hemang
 * Date : 07-10-2026
 */

public class FirstNonRepeatingCharacterInStream {

    public static String findFirstNonRepeating(String stream) {
        Map<Character, Integer> frequencies = new HashMap<>();
        Queue<Character> candidates = new ArrayDeque<>();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < stream.length(); i++) {
            char current = stream.charAt(i);
            frequencies.put(current, frequencies.getOrDefault(current, 0) + 1);
            candidates.add(current);

            // Remove repeated characters from the front of the queue.
            while (!candidates.isEmpty()
                    && frequencies.get(candidates.peek()) > 1) {
                candidates.remove();
            }

            result.append(candidates.isEmpty() ? '#' : candidates.peek());
        }

        return result.toString();
    }

    public static void main(String[] args) {
        String stream = "aabc";

        System.out.println("Stream: " + stream);
        System.out.println("First Non-repeating Characters: "
                + findFirstNonRepeating(stream));
    }
}
