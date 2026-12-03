package javaLambda;

/**
 * Problem (User Registration - UC6)
 * Require eight characters and at least one uppercase letter.
 *
 * Author : Hemang
 * Date   : 14-10-2026
 */
public class UC6PasswordRule2 {

    // Check the length and scan until an uppercase letter is found.
    public static boolean validatePassword(String password) {
        if (password == null || password.length() < 8) {
            return false;
        }

        for (int index = 0; index < password.length(); index++) {
            if (Character.isUpperCase(password.charAt(index))) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        // Demonstrate the uppercase rule with two sample passwords.
        System.out.println("Abcdefgh valid: "
                + validatePassword("Abcdefgh"));
        System.out.println("abcdefgh valid: "
                + validatePassword("abcdefgh"));
    }
}
