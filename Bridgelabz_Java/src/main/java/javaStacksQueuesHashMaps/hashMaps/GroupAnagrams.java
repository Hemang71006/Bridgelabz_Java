package javaStacksQueuesHashMaps.hashMaps;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Problem 11 (Group Anagrams)
 * Group words that contain the same characters using a HashMap.
 *
 * Author : Hemang
 * Date : 07-10-2026
 */

public class GroupAnagrams {

    public static List<List<String>> groupWords(String[] words) {
        Map<String, List<String>> groups = new LinkedHashMap<>();

        for (String word : words) {
            char[] characters = word.toCharArray();
            Arrays.sort(characters);
            String key = new String(characters);

            groups.computeIfAbsent(key, ignored -> new ArrayList<>())
                    .add(word);
        }

        return new ArrayList<>(groups.values());
    }

    public static void main(String[] args) {
        String[] words = {"eat", "tea", "tan", "ate", "nat", "bat"};

        System.out.println("Anagram Groups: " + groupWords(words));
    }
}
