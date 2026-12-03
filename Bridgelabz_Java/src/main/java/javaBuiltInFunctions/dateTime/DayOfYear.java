package javaBuiltInFunctions.dateTime;

import java.time.LocalDate;
import java.util.Scanner;

/**
 * Problem 10: Day of Year
 * Find the day number of the year for a given date.
 *
 * Author : Hemang
 * Date : 28-09-2026
 */

public class DayOfYear {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Take the date as input
        System.out.print("Enter date (yyyy-MM-dd): ");
        LocalDate date = LocalDate.parse(scanner.nextLine());

        // Find the day of the year
        int day = date.getDayOfYear();

        // Display the result
        System.out.println("Day of year: " + day);

        scanner.close();
    }
}
