package javaBuiltInFunctions.dateTime;

import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

/**
 * Problem 5: Age Calculator
 * Calculate the age from a date of birth using Period.
 *
 * Author : Hemang
 * Date : 28-09-2026
 */

public class AgeCalculator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Take the date of birth as input
        System.out.print("Enter date of birth (yyyy-MM-dd): ");
        LocalDate birthDate = LocalDate.parse(scanner.nextLine());

        // Get the current date
        LocalDate today = LocalDate.now();

        // Calculate the period between the two dates
        Period age = Period.between(birthDate, today);

        // Display the age in years, months, and days
        System.out.println("Age: " + age.getYears() + " years, "
                + age.getMonths() + " months, " + age.getDays() + " days");

        scanner.close();
    }
}
