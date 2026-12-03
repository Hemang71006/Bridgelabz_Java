package javaLambda;

/**
 * Problem (User Registration - UC1)
 * Validate a first name that starts with an uppercase letter
 * and contains at least three letters.
 *
 * Author : Hemang
 * Date   : 14-10-2026
 */
public class UC1FirstName {

    // Check the minimum length and uppercase starting character first.
    public static boolean validateFirstName(String firstName) {
        if (firstName == null || firstName.length() < 3
                || !Character.isUpperCase(firstName.charAt(0))) {
            return false;
        }

        // Names in this example contain letters only.
        for (int index = 0; index < firstName.length(); index++) {
            if (!Character.isLetter(firstName.charAt(index))) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        // Test a valid and invalid first name.
        System.out.println("Hemang valid: " + validateFirstName("Hemang"));
        System.out.println("he valid: " + validateFirstName("he"));
    }
}
