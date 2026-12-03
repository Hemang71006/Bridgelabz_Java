package javaStreams;

import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

/**
 * Problem: Count each word in a short announcement using streams.
 *
 * Author : Hemang
 * Date   : 15-10-2026
 */
public class WordFrequencyAnalysis {

    public static void main(String[] args) {
        // Normalize the text so words with different casing are counted together.
        String announcement =
                "Java streams make Java data tasks clear and data tasks concise";

        // Split into words, discard empty tokens, and count each word.
        Map<String, Long> wordCounts = Arrays.stream(
                        announcement.toLowerCase(Locale.ROOT).split("[^a-z0-9]+"))
                .filter(word -> !word.isEmpty())
                .collect(Collectors.groupingBy(
                        word -> word, Collectors.counting()));

        // Sort the result keys for predictable, readable output.
        new TreeMap<>(wordCounts).forEach((word, count) ->
                System.out.println(word + ": " + count));
    }
}
