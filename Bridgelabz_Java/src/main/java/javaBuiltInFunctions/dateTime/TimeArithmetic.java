package javaBuiltInFunctions.dateTime;

import java.time.Duration;
import java.time.LocalTime;
import java.util.Scanner;

/**
 * Problem 7: Time Arithmetic
 * Perform time arithmetic and find the duration between two times.
 *
 * Author : Hemang
 * Date : 28-09-2026
 */

public class TimeArithmetic {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Take two times as input
        System.out.print("Enter first time (HH:mm:ss): ");
        LocalTime firstTime = LocalTime.parse(scanner.nextLine());

        System.out.print("Enter second time (HH:mm:ss): ");
        LocalTime secondTime = LocalTime.parse(scanner.nextLine());

        // Perform time arithmetic on the first time
        LocalTime after1Hour = firstTime.plusHours(1);
        LocalTime before30Minutes = firstTime.minusMinutes(30);

        // Find the duration between the two times
        Duration duration = Duration.between(firstTime, secondTime).abs();

        // Display results
        System.out.println("First time after 1 hour: " + after1Hour);
        System.out.println("First time before 30 minutes: " + before30Minutes);
        System.out.println("Duration between times: " + duration.toHours()
                + " hours and " + duration.toMinutes() % 60 + " minutes");

        scanner.close();
    }
}
