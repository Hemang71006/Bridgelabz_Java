package javaLambda;

/**
 * Problem (User Registration - UC7)
 * Require eight characters, an uppercase letter, and a digit.
 *
 * Author : Hemang
 * Date   : 14-10-2026
 */
public class UC7PasswordRule3 {

    // Track both required character types during a single pass.
    public static boolean validatePassword(String password) {
        if (password == null || password.length() < 8) {
            return false;
        }

        boolean hasUppercase = false;
        boolean hasDigit = false;

        for (int index = 0; index < password.length(); index++) {
            char character = password.charAt(index);
            hasUppercase |= Character.isUpperCase(character);
            hasDigit |= Character.isDigit(character);
        }

        // Both flags must be true for the password to pass this rule.
        return hasUppercase && hasDigit;
    }

    public static void main(String[] args) {
        // Show one password with a digit and one without.
        System.out.println("Abcdefg1 valid: "
                + validatePassword("Abcdefg1"));
        System.out.println("Abcdefgh valid: "
                + validatePassword("Abcdefgh"));
    }
}
