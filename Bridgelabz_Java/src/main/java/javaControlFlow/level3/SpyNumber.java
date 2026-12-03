package javaControlFlow.level3;

import java.util.Scanner;

/**
 * Problem 8 (GCR — Control Flow Level 3 Assignment)
 * Check whether a number is a Spy number.
 * A spy number is a number whose sum of digits is equal to its
 * product of digits, for example 1124 because 1 + 1 + 2 + 4 = 8
 * and 1 * 1 * 2 * 4 = 8.
 *
 * Author : Hemang
 * Date : 21-09-2026
 */
public class SpyNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take the number as input
        System.out.print("Enter number: ");
        int number = input.nextInt();

        // Store the original number
        int originalNumber = number;

        // Initialize sum and product of digits
        int sum = 0;
        int product = 1;

        // Handle zero as a single digit number
        // The sum and product of digit 0 are both zero
        if (originalNumber == 0) {
            product = 0;
        }

        // Find the sum and product of all digits
        while (number != 0) {

            // Find the last digit
            int digit = number % 10;

            // Add digit to sum
            sum = sum + digit;

            // Multiply digit into product
            product = product * digit;

            // Remove the last digit
            number = number / 10;
        }

        // Check whether sum of digits is equal to product of digits
        if (sum == product) {
            System.out.println(originalNumber + " is a Spy Number");
        } else {
            System.out.println(originalNumber + " is not a Spy Number");
        }

        input.close();
    }
}
