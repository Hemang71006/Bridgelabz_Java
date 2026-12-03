package javaRegex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Problem: Parse a structured log line into date, level, module, and message.
 *
 * Author : Hemang
 * Date   : 17-10-2026
 */
public class LogEntryParser {

    // Capture each field so it can be displayed or processed separately.
    private static final Pattern LOG_PATTERN =
            Pattern.compile("^(\\d{4}-\\d{2}-\\d{2})\\s+"
                    + "(INFO|WARN|ERROR)\\s+\\[([A-Za-z0-9_-]+)\\]\\s+(.+)$");

    public static void main(String[] args) {
        // Each parenthesized group in the pattern represents one log field.
        String logLine =
                "2026-10-17 ERROR [Payment_Service] Card was declined";
        Matcher matcher = LOG_PATTERN.matcher(logLine);

        if (matcher.matches()) {
            System.out.println("Date: " + matcher.group(1));
            System.out.println("Level: " + matcher.group(2));
            System.out.println("Module: " + matcher.group(3));
            System.out.println("Message: " + matcher.group(4));
        } else {
            // Report malformed lines instead of reading nonexistent groups.
            System.out.println("Log line has an invalid format.");
        }
    }
}
