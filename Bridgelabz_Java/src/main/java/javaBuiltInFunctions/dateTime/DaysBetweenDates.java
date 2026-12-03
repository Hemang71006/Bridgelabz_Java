package javaBuiltInFunctions.dateTime;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

/**
 * Problem 6: Days Between Dates
 * Find the number of days between two dates using ChronoUnit.
 *
 * Author : Hemang
 * Date : 28-09-2026
 */

public class DaysBetweenDates {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Take two dates as input
        System.out.print("Enter first date (yyyy-MM-dd): ");
        LocalDate firstDate = LocalDate.parse(scanner.nextLine());

        System.out.print("Enter second date (yyyy-MM-dd): ");
        LocalDate secondDate = LocalDate.parse(scanner.nextLine());

        // Count the days between the two dates
        long days = Math.abs(ChronoUnit.DAYS.between(firstDate, secondDate));

        // Display the result
        System.out.println("Days between the dates: " + days);

        scanner.close();
    }
}
