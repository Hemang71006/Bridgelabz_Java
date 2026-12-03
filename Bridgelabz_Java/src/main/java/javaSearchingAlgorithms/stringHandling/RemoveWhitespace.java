package javaSearchingAlgorithms.stringHandling;

/**
 * Problem 8 (Remove Whitespace from a String)
 * Create a new string without whitespace characters.
 *
 * Author : Hemang
 * Date : 09-10-2026
 */

public class RemoveWhitespace {

    public static String removeWhitespace(String input) {
        StringBuilder result = new StringBuilder();

        // Copy only characters that are not whitespace.
        for (int i = 0; i < input.length(); i++) {
            char current = input.charAt(i);
            if (!Character.isWhitespace(current)) {
                result.append(current);
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        String input = "Java strings are simple";

        System.out.println("Without Whitespace: "
                + removeWhitespace(input));
    }
}
