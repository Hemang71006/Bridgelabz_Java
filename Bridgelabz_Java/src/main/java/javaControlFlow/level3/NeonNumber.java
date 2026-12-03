package javaControlFlow.level3;

import java.util.Scanner;

/**
 * Problem 7 (GCR — Control Flow Level 3 Assignment)
 * Check whether a number is a Neon number.
 * A neon number is a number whose sum of the digits of its square
 * is equal to the number itself, for example 9 because 9 * 9 = 81
 * and 8 + 1 = 9.
 *
 * Author : Hemang
 * Date : 21-09-2026
 */
public class NeonNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take the number as input
        System.out.print("Enter number: ");
        int number = input.nextInt();

        // Store the original number
        int originalNumber = number;

        // Find the square of the number
        int square = number * number;

        // Initialize sum of digits
        int sum = 0;

        // Find the sum of all digits of the square
        while (square != 0) {

            // Find the last digit
            int digit = square % 10;

            // Add digit to sum
            sum = sum + digit;

            // Remove the last digit
            square = square / 10;
        }

        // Check whether sum of digits of square is equal to number
        if (sum == originalNumber) {
            System.out.println(originalNumber + " is a Neon Number");
        } else {
            System.out.println(originalNumber + " is not a Neon Number");
        }

        input.close();
    }
}
