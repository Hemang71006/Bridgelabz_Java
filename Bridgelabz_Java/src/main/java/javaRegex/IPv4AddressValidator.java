package javaRegex;

import java.util.regex.Pattern;

/**
 * Problem: Validate IPv4 addresses with four numeric octets from 0 to 255.
 *
 * Author : Hemang
 * Date   : 17-10-2026
 */
public class IPv4AddressValidator {

    // Limit each octet to 0-255 and require exactly four dot-separated parts.
    private static final String OCTET =
            "(?:25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)";
    private static final Pattern IPV4_PATTERN =
            Pattern.compile("^(?:" + OCTET + "\\.){3}" + OCTET + "$");

    public static boolean isValidAddress(String address) {
        return address != null && IPV4_PATTERN.matcher(address).matches();
    }

    public static void main(String[] args) {
        // Check a valid address and one containing an out-of-range octet.
        System.out.println("192.168.1.10 valid: "
                + isValidAddress("192.168.1.10"));
        System.out.println("192.168.1.300 valid: "
                + isValidAddress("192.168.1.300"));
    }
}
