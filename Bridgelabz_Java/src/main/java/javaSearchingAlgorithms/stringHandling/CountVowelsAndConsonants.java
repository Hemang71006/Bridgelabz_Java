package javaSearchingAlgorithms.stringHandling;

/**
 * Problem 6 (Count Vowels and Consonants)
 * Count the vowels and consonants in a string, ignoring non-letters.
 *
 * Author : Hemang
 * Date : 09-10-2026
 */

public class CountVowelsAndConsonants {

    public static void countLetters(String input) {
        int vowels = 0;
        int consonants = 0;

        // Check each letter and ignore spaces, digits, and punctuation.
        for (int i = 0; i < input.length(); i++) {
            char current = Character.toLowerCase(input.charAt(i));

            if (Character.isLetter(current)) {
                if (current == 'a' || current == 'e'
                        || current == 'i' || current == 'o'
                        || current == 'u') {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }

        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
    }

    public static void main(String[] args) {
        countLetters("Java strings!");
    }
}
