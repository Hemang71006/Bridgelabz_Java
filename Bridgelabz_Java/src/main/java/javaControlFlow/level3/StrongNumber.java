package javaControlFlow.level3;

import java.util.Scanner;

/**
 * Problem 10 (GCR — Control Flow Level 3 Assignment)
 * Check whether a number is a Strong number.
 * A strong number is a number whose sum of the factorials of its
 * digits is equal to the number itself, for example 145 because
 * 1! + 4! + 5! = 1 + 24 + 120 = 145.
 *
 * Author : Hemang
 * Date : 21-09-2026
 */
public class StrongNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take the number as input
        System.out.print("Enter number: ");
        int number = input.nextInt();

        // Store the original number
        int originalNumber = number;

        // Initialize sum of factorials
        int sum = 0;

        // Handle zero as a single digit number
        if (originalNumber == 0) {

            // Factorial of digit 0 is 1
            sum = 1;
        } else {

            // Process each digit of the number
            while (number != 0) {

                // Find the last digit
                int digit = number % 10;

                // Find the factorial of the digit
                int factorial = 1;
                for (int i = 1; i <= digit; i++) {
                    factorial = factorial * i;
                }

                // Add the factorial to sum
                sum = sum + factorial;

                // Remove the last digit
                number = number / 10;
            }
        }

        // Check whether sum of factorials is equal to original number
        if (sum == originalNumber) {
            System.out.println(originalNumber + " is a Strong Number");
        } else {
            System.out.println(originalNumber + " is not a Strong Number");
        }

        input.close();
    }
}
