package dateTimeApi;

/*
Problem 2: Event Management & Countdown Calculator
Difficulty: Easy | Concepts: LocalDate, ChronoUnit, DayOfWeek
Scenario: An event management company calculates event dates from registration dates.
Author: Hemang
*/

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.time.Year;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class EventCountdown {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter DISPLAY_DATE_FORMATTER = DateTimeFormatter.ofPattern("dd MMMM yyyy");

    private String eventName;
    private LocalDate registrationDate;
    private LocalDate eventDate;
    private long daysUntilEvent;

    public EventCountdown(String eventName, LocalDate registrationDate, long daysUntilEvent) {
        this.eventName = eventName;
        this.registrationDate = registrationDate;
        this.daysUntilEvent = daysUntilEvent;
        // Calculate the event date by adding the requested number of calendar days.
        this.eventDate = registrationDate.plusDays(daysUntilEvent);
    }

    public String getEventName() { return eventName; }
    public LocalDate getRegistrationDate() { return registrationDate; }
    public LocalDate getEventDate() { return eventDate; }
    public long getDaysUntilEvent() { return daysUntilEvent; }

    public boolean isValid() {
        if (eventName == null || eventName.trim().isEmpty()) {
            System.out.println("Error: Event name cannot be empty.");
            return false;
        }
        if (registrationDate == null) {
            System.out.println("Error: Registration date is invalid.");
            return false;
        }
        // Limit the countdown to a positive interval within one year.
        if (daysUntilEvent < 1 || daysUntilEvent > 365) {
            System.out.println("Error: Days until event must be between 1 and 365 inclusive.");
            return false;
        }
        return true;
    }

    public boolean isLeapYear() {
        return Year.isLeap(eventDate.getYear());
    }

    public void displayDetails() {
        System.out.println("========== EVENT DETAILS ==========");
        System.out.println();
        System.out.println("Event Name: " + eventName);
        System.out.println("Registration Date: " + registrationDate.format(DISPLAY_DATE_FORMATTER));
        System.out.println("Event Date: " + eventDate.format(DISPLAY_DATE_FORMATTER));
        System.out.println("Event Day: " + eventDate.getDayOfWeek());
        System.out.println("Total Days Between Registration and Event: " + daysUntilEvent);
        System.out.println("Event Year: " + eventDate.getYear());
        System.out.println("Leap Year: " + (isLeapYear() ? "YES" : "NO"));
        System.out.println();
        System.out.println("===================================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Event Name: ");
        String eventName = scanner.nextLine().trim();

        LocalDate registrationDate = null;
        // Retry date parsing until the user enters a valid calendar date.
        while (registrationDate == null) {
            System.out.print("Registration Date (yyyy-MM-dd): ");
            String dateInput = scanner.nextLine().trim();
            try {
                registrationDate = LocalDate.parse(dateInput, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please use yyyy-MM-dd.");
            }
        }

        long daysUntilEvent = -1;
        while (daysUntilEvent < 0) {
            System.out.print("Days Until Event: ");
            try {
                daysUntilEvent = Long.parseLong(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                daysUntilEvent = -1;
            }
        }

        scanner.close();

        EventCountdown event = new EventCountdown(eventName, registrationDate, daysUntilEvent);

        // Show event details only when the name, date, and countdown are valid.
        if (event.isValid()) {
            event.displayDetails();
        }
    }
}
