package javaSearchingAlgorithms.stringHandling;

/**
 * Problem 10 (Convert a Sentence to Title Case)
 * Capitalize the first letter of each word in a sentence.
 *
 * Author : Hemang
 * Date : 09-10-2026
 */

public class ConvertToTitleCase {

    public static String toTitleCase(String sentence) {
        String trimmedSentence = sentence.trim();

        if (trimmedSentence.isEmpty()) {
            return "";
        }

        String[] words = trimmedSentence.split("\\s+");
        StringBuilder result = new StringBuilder();

        // Capitalize each word while building the result.
        for (String word : words) {
            if (result.length() > 0) {
                result.append(' ');
            }

            result.append(Character.toUpperCase(word.charAt(0)));
            result.append(word.substring(1).toLowerCase());
        }

        return result.toString();
    }

    public static void main(String[] args) {
        String sentence = "java string handling practice";

        System.out.println("Title Case: " + toTitleCase(sentence));
    }
}
