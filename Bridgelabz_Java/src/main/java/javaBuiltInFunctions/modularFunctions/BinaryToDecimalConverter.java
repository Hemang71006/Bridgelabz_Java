package javaBuiltInFunctions.modularFunctions;

import java.util.Scanner;

/**
 * Problem 10: Binary to Decimal Converter
 * Convert a binary number to its decimal equivalent using a function.
 *
 * Author : Hemang
 * Date : 28-09-2026
 */

public class BinaryToDecimalConverter {

    // Convert binary number to decimal
    public static int convertToDecimal(int binary) {

        int decimal = 0;
        int place = 1;

        while (binary != 0) {

            // Find the last digit
            int digit = binary % 10;

            // Reject digits other than 0 and 1
            if (digit != 0 && digit != 1) {
                System.out.println("Binary number must contain only digits 0 and 1.");
                return -1;
            }

            // Add the digit multiplied by its place value
            decimal = decimal + digit * place;

            // Move to the next place value
            place = place * 2;

            // Remove the last digit
            binary = binary / 10;
        }

        return decimal;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Take binary number as input
        System.out.print("Enter a binary number: ");
        int binary = scanner.nextInt();

        // Convert binary number to decimal
        int decimal = convertToDecimal(binary);

        // Display result for a valid binary number
        if (decimal != -1) {
            System.out.println("Decimal value: " + decimal);
        }

        scanner.close();
    }
}
