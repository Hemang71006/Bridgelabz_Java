package javaRegex;

import java.util.regex.Pattern;

/**
 * Problem: Validate a simple website URL using a regular expression.
 *
 * Author : Hemang
 * Date   : 17-10-2026
 */
public class UrlRegexValidator {

    // Accept an optional web scheme, domain, and simple slash-separated path.
    private static final Pattern URL_PATTERN =
            Pattern.compile("^(https?://)?([A-Za-z0-9-]+\\.)+[A-Za-z]{2,}"
                    + "(/[A-Za-z0-9._~-]*)*$");

    // Return true only when the complete URL matches the expected structure.
    public static boolean isValidUrl(String url) {
        return url != null && URL_PATTERN.matcher(url).matches();
    }

    public static void main(String[] args) {
        // Check a valid HTTPS URL and one malformed URL.
        System.out.println("https://example.com/store valid: "
                + isValidUrl("https://example.com/store"));
        System.out.println("htp://bad url valid: "
                + isValidUrl("htp://bad url"));
    }
}
