package javaRegex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Problem: Extract every hashtag from a short social-media post.
 *
 * Author : Hemang
 * Date   : 17-10-2026
 */
public class HashtagExtractor {

    // A hashtag starts with #, then a letter, and may contain digits or _.
    private static final Pattern HASHTAG_PATTERN =
            Pattern.compile("#[A-Za-z][A-Za-z0-9_]*");

    public static void main(String[] args) {
        // Search within a full sentence instead of matching the whole input.
        String post = "Enjoying the #Java course with #Regex101 today!";
        Matcher matcher = HASHTAG_PATTERN.matcher(post);

        // find() locates each matching hashtag one at a time.
        while (matcher.find()) {
            System.out.println("Found hashtag: " + matcher.group());
        }
    }
}
