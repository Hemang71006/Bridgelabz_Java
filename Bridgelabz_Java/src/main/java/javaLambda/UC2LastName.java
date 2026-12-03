package javaLambda;

/**
 * Problem (User Registration - UC2)
 * Validate a last name that starts with an uppercase letter
 * and contains at least three letters.
 *
 * Author : Hemang
 * Date   : 14-10-2026
 */
public class UC2LastName {

    // Apply the same name rules to a user's last name.
    public static boolean validateLastName(String lastName) {
        if (lastName == null || lastName.length() < 3
                || !Character.isUpperCase(lastName.charAt(0))) {
            return false;
        }

        // Reject spaces, digits, and punctuation in this name format.
        for (int index = 0; index < lastName.length(); index++) {
            if (!Character.isLetter(lastName.charAt(index))) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        // Test a valid and invalid last name.
        System.out.println("Jeswani valid: " + validateLastName("Jeswani"));
        System.out.println("Li valid: " + validateLastName("Li"));
    }
}
