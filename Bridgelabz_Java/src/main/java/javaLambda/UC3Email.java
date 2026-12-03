package javaLambda;

/**
 * Problem (User Registration - UC3)
 * Validate an email address using character checks rather than regex.
 *
 * Author : Hemang
 * Date   : 14-10-2026
 */
public class UC3Email {

    // Check the basic local-part, domain, and extension requirements.
    public static boolean validateEmail(String email) {
        if (email == null) {
            return false;
        }

        int atIndex = email.indexOf('@');

        // Require one @ symbol and non-empty text on both sides.
        if (atIndex <= 0 || atIndex != email.lastIndexOf('@')
                || atIndex == email.length() - 1) {
            return false;
        }

        String username = email.substring(0, atIndex);
        String domain = email.substring(atIndex + 1);

        // Reject a dot at either end of the username or domain.
        if (username.startsWith(".") || username.endsWith(".")
                || domain.startsWith(".") || domain.endsWith(".")) {
            return false;
        }

        int dotIndex = domain.lastIndexOf('.');

        // Require a domain name and a non-empty extension.
        if (dotIndex <= 0 || dotIndex == domain.length() - 1) {
            return false;
        }

        String extension = domain.substring(dotIndex + 1);
        if (extension.length() < 2) {
            return false;
        }

        // The extension must contain letters and the address no whitespace.
        for (int index = 0; index < extension.length(); index++) {
            if (!Character.isLetter(extension.charAt(index))) {
                return false;
            }
        }

        for (int index = 0; index < email.length(); index++) {
            if (Character.isWhitespace(email.charAt(index))) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        // Try one accepted email and one malformed address.
        System.out.println("abc.xyz@bl.co.in valid: "
                + validateEmail("abc.xyz@bl.co.in"));
        System.out.println("plainaddress valid: "
                + validateEmail("plainaddress"));
    }
}
