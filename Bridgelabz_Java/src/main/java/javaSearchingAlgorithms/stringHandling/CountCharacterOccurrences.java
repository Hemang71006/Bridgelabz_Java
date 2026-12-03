package javaSearchingAlgorithms.stringHandling;

/**
 * Problem 7 (Count a Character in a String)
 * Count how many times a selected character appears in a string.
 *
 * Author : Hemang
 * Date : 09-10-2026
 */

public class CountCharacterOccurrences {

    // Visit each character once and count exact matches.
    public static int countCharacter(String input, char target) {
        int count = 0;

        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) == target) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        String input = "programming";
        char target = 'm';

        System.out.println("Character Count: "
                + countCharacter(input, target));
    }
}
