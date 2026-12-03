package javaLambda;

/**
 * Problem (User Registration - UC8)
 * Require eight characters, an uppercase letter, a digit,
 * and exactly one special character.
 *
 * Author : Hemang
 * Date   : 14-10-2026
 */
public class UC8PasswordRule4 {

    // Apply all four password rules from the user-registration exercise.
    public static boolean validatePassword(String password) {
        if (password == null || password.length() < 8) {
            return false;
        }

        boolean hasUppercase = false;
        boolean hasDigit = false;
        int specialCharacterCount = 0;

        // Inspect every character and count non-alphanumeric symbols.
        for (int index = 0; index < password.length(); index++) {
            char character = password.charAt(index);

            if (Character.isUpperCase(character)) {
                hasUppercase = true;
            } else if (Character.isDigit(character)) {
                hasDigit = true;
            } else if (!Character.isLetterOrDigit(character)) {
                specialCharacterCount++;
            }
        }

        // The final rule requires exactly one special character.
        return hasUppercase && hasDigit && specialCharacterCount == 1;
    }

    public static void main(String[] args) {
        // Compare passwords with one and multiple special characters.
        System.out.println("Abcd123! valid: "
                + validatePassword("Abcd123!"));
        System.out.println("Abcd12!! valid: "
                + validatePassword("Abcd12!!"));
    }
}
