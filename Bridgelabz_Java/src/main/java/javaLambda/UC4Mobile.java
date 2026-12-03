package javaLambda;

/**
 * Problem (User Registration - UC4)
 * Validate a mobile number with a country code and ten-digit number.
 *
 * Author : Hemang
 * Date   : 14-10-2026
 */
public class UC4Mobile {

    // Accept one space between a 1-3 digit country code and ten digits.
    public static boolean validateMobile(String mobile) {
        if (mobile == null) {
            return false;
        }

        int spaceIndex = mobile.indexOf(' ');

        // Require one separator and exactly ten digits after it.
        if (spaceIndex < 1 || spaceIndex != mobile.lastIndexOf(' ')
                || mobile.length() - spaceIndex - 1 != 10
                || spaceIndex > 3) {
            return false;
        }

        // Ensure every country-code and subscriber-number character is a digit.
        for (int index = 0; index < spaceIndex; index++) {
            if (!Character.isDigit(mobile.charAt(index))) {
                return false;
            }
        }

        for (int index = spaceIndex + 1; index < mobile.length(); index++) {
            if (!Character.isDigit(mobile.charAt(index))) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        // Demonstrate a valid mobile number and a malformed one.
        System.out.println("91 9919819801 valid: "
                + validateMobile("91 9919819801"));
        System.out.println("91-9919819801 valid: "
                + validateMobile("91-9919819801"));
    }
}
