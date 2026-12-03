package javaBuiltInFunctions.dateTime;

import java.time.LocalDate;
import java.util.Scanner;

/**
 * Problem 8: Month Details
 * Find the month name and the quarter of a given date.
 *
 * Author : Hemang
 * Date : 28-09-2026
 */

public class MonthDetails {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Take the date as input
        System.out.print("Enter date (yyyy-MM-dd): ");
        LocalDate date = LocalDate.parse(scanner.nextLine());

        // Find the month name and month number
        String monthName = date.getMonth().name();
        int monthNumber = date.getMonthValue();

        // Calculate the quarter from the month number
        int quarter = (monthNumber - 1) / 3 + 1;

        // Display results
        System.out.println("Month: " + monthName);
        System.out.println("Month Number: " + monthNumber);
        System.out.println("Quarter: Q" + quarter);

        scanner.close();
    }
}
