package javaSearchingAlgorithms.stringHandling;

/**
 * Problem 5 (Count Words in a Sentence)
 * Count the words in a sentence separated by spaces.
 *
 * Author : Hemang
 * Date : 09-10-2026
 */

public class CountWordsInSentence {

    // Split on one or more whitespace characters to count words.
    public static int countWords(String sentence) {
        String trimmedSentence = sentence.trim();

        if (trimmedSentence.isEmpty()) {
            return 0;
        }

        return trimmedSentence.split("\\s+").length;
    }

    public static void main(String[] args) {
        String sentence = "Java strings are easy to practice";

        System.out.println("Sentence: " + sentence);
        System.out.println("Word Count: " + countWords(sentence));
    }
}
