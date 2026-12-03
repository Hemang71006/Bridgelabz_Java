package javaRegex;

import java.util.regex.Pattern;

/**
 * Problem: Validate three-digit and six-digit hexadecimal color codes.
 *
 * Author : Hemang
 * Date   : 17-10-2026
 */
public class HexColorCodeValidator {

    // Require a leading # and either three or six hexadecimal digits.
    private static final Pattern COLOR_PATTERN =
            Pattern.compile("^#(?:[0-9A-Fa-f]{3}|[0-9A-Fa-f]{6})$");

    public static boolean isValidColor(String colorCode) {
        return colorCode != null && COLOR_PATTERN.matcher(colorCode).matches();
    }

    public static void main(String[] args) {
        // Test both supported lengths and a code containing a non-hex character.
        System.out.println("#A3F valid: " + isValidColor("#A3F"));
        System.out.println("#12ABEF valid: " + isValidColor("#12ABEF"));
        System.out.println("#12XZEF valid: " + isValidColor("#12XZEF"));
    }
}
