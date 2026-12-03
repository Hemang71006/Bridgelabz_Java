package javaBuiltInFunctions.dateTime;

import java.time.LocalDate;
import java.util.Scanner;

/**
 * Problem 9: First and Last Day of Month
 * Find the first and last day of the month for a given date.
 *
 * Author : Hemang
 * Date : 28-09-2026
 */

public class FirstAndLastDayOfMonth {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Take the date as input
        System.out.print("Enter date (yyyy-MM-dd): ");
        LocalDate date = LocalDate.parse(scanner.nextLine());

        // Find the first and last day of the month
        LocalDate firstDay = date.withDayOfMonth(1);
        LocalDate lastDay = date.withDayOfMonth(date.lengthOfMonth());

        // Display results
        System.out.println("First day of month: " + firstDay);
        System.out.println("Last day of month: " + lastDay);

        scanner.close();
    }
}
