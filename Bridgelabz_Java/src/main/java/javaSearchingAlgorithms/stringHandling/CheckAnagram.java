package javaSearchingAlgorithms.stringHandling;

import java.util.Arrays;
import java.util.Locale;

/**
 * Problem 9 (Check Whether Two Strings Are Anagrams)
 * Check whether two strings contain the same characters,
 * ignoring spaces and letter case.
 *
 * Author : Hemang
 * Date : 09-10-2026
 */

public class CheckAnagram {

    public static boolean areAnagrams(String first, String second) {
        char[] firstCharacters =
                first.replaceAll("\\s+", "").toLowerCase(Locale.ROOT)
                        .toCharArray();
        char[] secondCharacters =
                second.replaceAll("\\s+", "").toLowerCase(Locale.ROOT)
                        .toCharArray();

        // Sorted character arrays are equal when both strings are anagrams.
        Arrays.sort(firstCharacters);
        Arrays.sort(secondCharacters);

        return Arrays.equals(firstCharacters, secondCharacters);
    }

    public static void main(String[] args) {
        String first = "listen";
        String second = "silent";

        System.out.println("Are Anagrams: "
                + areAnagrams(first, second));
    }
}
