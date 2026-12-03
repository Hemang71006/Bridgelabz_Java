package javaRegex;

import java.util.regex.Pattern;

/**
 * Problem: Check a date's DD-MM-YYYY format and basic day/month ranges.
 *
 * Author : Hemang
 * Date   : 17-10-2026
 */
public class DateFormatRegexValidator {

    // This pattern checks field ranges and format, not calendar combinations.
    private static final Pattern DATE_PATTERN =
            Pattern.compile("^(0[1-9]|[12]\\d|3[01])-(0[1-9]|1[0-2])-\\d{4}$");

    public static boolean hasValidDateFormat(String date) {
        return date != null && DATE_PATTERN.matcher(date).matches();
    }

    public static void main(String[] args) {
        // Compare a date in the required format with an impossible month value.
        System.out.println("23-10-2026 valid format: "
                + hasValidDateFormat("23-10-2026"));
        System.out.println("23-19-2026 valid format: "
                + hasValidDateFormat("23-19-2026"));
    }
}
