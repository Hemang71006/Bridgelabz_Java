package javaLambda;

/**
 * Problem (User Registration - UC5)
 * Check that a password contains at least eight characters.
 *
 * Author : Hemang
 * Date   : 14-10-2026
 */
public class UC5PasswordRule1 {

    // Reject null values before checking the required minimum length.
    public static boolean validatePassword(String password) {
        return password != null && password.length() >= 8;
    }

    public static void main(String[] args) {
        // Compare passwords that meet and miss the length requirement.
        System.out.println("Abcd123! valid: "
                + validatePassword("Abcd123!"));
        System.out.println("Ab12! valid: "
                + validatePassword("Ab12!"));
    }
}
