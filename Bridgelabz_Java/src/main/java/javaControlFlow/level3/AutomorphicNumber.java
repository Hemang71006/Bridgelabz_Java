package javaControlFlow.level3;

import java.util.Scanner;

/**
 * Problem 9 (GCR — Control Flow Level 3 Assignment)
 * Check whether a number is an Automorphic number.
 * An automorphic number is a number whose square ends with the
 * number itself, for example 25 because 25 * 25 = 625 and 625
 * ends with 25.
 *
 * Author : Hemang
 * Date : 21-09-2026
 */
public class AutomorphicNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take the number as input
        System.out.print("Enter number: ");
        int number = input.nextInt();

        // Store the original number
        int originalNumber = number;

        // Find the square of the number
        int square = number * number;

        // Find a divisor with as many digits as the number
        int divisor = 1;
        int temp = originalNumber;

        // Multiply divisor by 10 for each digit
        while (temp != 0) {
            divisor = divisor * 10;
            temp = temp / 10;
        }

        // Check whether square ends with the original number
        if (square % divisor == originalNumber) {
            System.out.println(originalNumber + " is an Automorphic Number");
        } else {
            System.out.println(originalNumber + " is not an Automorphic Number");
        }

        input.close();
    }
}
