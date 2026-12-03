package dateTimeApi;

/*
Problem 6: Subscription Expiry, Renewal & Billing System
Difficulty: Medium | Concepts: LocalDate, Period, ChronoUnit
Scenario: A streaming platform calculates subscription expiry dates using calendar-based addition.
Author: Hemang
*/

import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class SubscriptionBilling {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter DISPLAY_DATE_FORMATTER = DateTimeFormatter.ofPattern("dd MMMM yyyy");

    private String customerId;
    private String customerName;
    private LocalDate startDate;
    private String plan;
    private LocalDate currentDate;
    private LocalDate expiryDate;

    public SubscriptionBilling(String customerId, String customerName, LocalDate startDate,
                               String plan, LocalDate currentDate) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.startDate = startDate;
        this.plan = plan;
        this.currentDate = currentDate;
    }

    public String getCustomerId() { return customerId; }
    public String getCustomerName() { return customerName; }
    public String getPlan() { return plan; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getCurrentDate() { return currentDate; }
    public LocalDate getExpiryDate() { return expiryDate; }

    public boolean isValid() {
        if (customerId == null || customerId.trim().isEmpty()) {
            System.out.println("Error: Customer ID cannot be empty.");
            return false;
        }
        if (customerName == null || customerName.trim().isEmpty()) {
            System.out.println("Error: Customer name cannot be empty.");
            return false;
        }
        if (startDate == null) {
            System.out.println("Error: Start date is invalid.");
            return false;
        }
        if (currentDate == null) {
            System.out.println("Error: Current date is invalid.");
            return false;
        }
        if (startDate.isAfter(currentDate)) {
            System.out.println("Error: Invalid start date. Start date cannot be after the current date.");
            return false;
        }
        if (!plan.equalsIgnoreCase("MONTHLY") && !plan.equalsIgnoreCase("QUARTERLY")
                && !plan.equalsIgnoreCase("YEARLY")) {
            System.out.println("Error: Only MONTHLY, QUARTERLY and YEARLY plans are accepted.");
            return false;
        }
        return true;
    }

    public void calculateExpiryDate() {
        int monthsToAdd;
        // Convert each supported plan into its calendar-month billing period.
        switch (plan.toUpperCase()) {
            case "MONTHLY": monthsToAdd = 1; break;
            case "QUARTERLY": monthsToAdd = 3; break;
            case "YEARLY": monthsToAdd = 12; break;
            default: monthsToAdd = 1;
        }
        expiryDate = startDate.plusMonths(monthsToAdd);
    }

    public long calculateRemainingDays() {
        // A negative result indicates the subscription has already expired.
        return ChronoUnit.DAYS.between(currentDate, expiryDate);
    }

    public String determineStatus() {
        long remainingDays = calculateRemainingDays();
        // Use the remaining calendar days to select the subscription status.
        if (remainingDays < 0) {
            return "EXPIRED";
        } else if (remainingDays <= 7) {
            return "EXPIRING SOON";
        } else {
            return "ACTIVE";
        }
    }

    public LocalDate calculateNextRenewalDate() {
        return expiryDate;
    }

    public Period calculateSubscriptionDuration() {
        return Period.between(startDate, expiryDate);
    }

    public void displayReport() {
        System.out.println("========== SUBSCRIPTION REPORT ==========");
        System.out.println();
        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Plan: " + plan);
        System.out.println("Start Date: " + startDate.format(DISPLAY_DATE_FORMATTER));
        System.out.println("Expiry Date: " + expiryDate.format(DISPLAY_DATE_FORMATTER));
        System.out.println("Current Date: " + currentDate.format(DISPLAY_DATE_FORMATTER));

        long remainingDays = calculateRemainingDays();
        System.out.println("Remaining Days: " + remainingDays);

        System.out.println("Subscription Status: " + determineStatus());
        System.out.println("Next Renewal Date: " + calculateNextRenewalDate().format(DISPLAY_DATE_FORMATTER));

        Period duration = calculateSubscriptionDuration();
        System.out.println("Subscription Duration: " + duration.getMonths() + " Months " + duration.getDays() + " Days");

        System.out.println();
        System.out.println("=========================================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Customer ID: ");
        String customerId = scanner.nextLine().trim();

        System.out.print("Customer Name: ");
        String customerName = scanner.nextLine().trim();

        LocalDate startDate = null;
        while (startDate == null) {
            System.out.print("Subscription Start Date (yyyy-MM-dd): ");
            String dateInput = scanner.nextLine().trim();
            try {
                startDate = LocalDate.parse(dateInput, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please use yyyy-MM-dd.");
            }
        }

        System.out.print("Plan (MONTHLY/QUARTERLY/YEARLY): ");
        String plan = scanner.nextLine().trim();

        LocalDate currentDate = null;
        while (currentDate == null) {
            System.out.print("Current Date (yyyy-MM-dd): ");
            String dateInput = scanner.nextLine().trim();
            try {
                currentDate = LocalDate.parse(dateInput, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please use yyyy-MM-dd.");
            }
        }

        scanner.close();

        SubscriptionBilling subscription = new SubscriptionBilling(customerId, customerName, startDate, plan, currentDate);

        if (subscription.isValid()) {
            // Calculate expiry before generating the report fields that depend on it.
            subscription.calculateExpiryDate();
            subscription.displayReport();
        }
    }
}
