package dateTimeApi;

/*
Problem 3: Customer Age & Eligibility Verification System
Difficulty: Easy | Concepts: LocalDate, Period, ChronoUnit
Scenario: A bank verifies customer age eligibility (18+) for adult accounts.
Author: Hemang
*/

import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.time.Year;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class CustomerAgeVerification {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter DISPLAY_DATE_FORMATTER = DateTimeFormatter.ofPattern("dd MMMM yyyy");

    private static final int MINIMUM_AGE = 18;
    private static final int MAXIMUM_AGE = 120;

    // Keep age and eligibility results consistent by using a fixed reference date.
    private static final LocalDate REFERENCE_DATE = LocalDate.of(2026, 12, 2);

    private String customerName;
    private LocalDate dateOfBirth;
    private LocalDate referenceDate;

    public CustomerAgeVerification(String customerName, LocalDate dateOfBirth, LocalDate referenceDate) {
        this.customerName = customerName;
        this.dateOfBirth = dateOfBirth;
        this.referenceDate = referenceDate;
    }

    public String getCustomerName() { return customerName; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public LocalDate getReferenceDate() { return referenceDate; }

    public boolean isValid() {
        if (customerName == null || customerName.trim().isEmpty()) {
            System.out.println("Error: Customer name cannot be empty.");
            return false;
        }
        if (dateOfBirth == null) {
            System.out.println("Error: Date of birth is invalid.");
            return false;
        }
        // A birth date after the reference date is not valid for age calculation.
        if (!dateOfBirth.isBefore(referenceDate) && !dateOfBirth.equals(referenceDate)) {
            System.out.println("Error: Invalid future DOB. Date of birth cannot be in the future.");
            return false;
        }
        Period age = Period.between(dateOfBirth, referenceDate);
        if (age.getYears() > MAXIMUM_AGE) {
            System.out.println("Error: Maximum accepted age is 120 years.");
            return false;
        }
        return true;
    }

    public Period calculateAge() {
        return Period.between(dateOfBirth, referenceDate);
    }

    public boolean isEligible() {
        return calculateAge().getYears() >= MINIMUM_AGE;
    }

    public LocalDate calculateNextBirthday() {
        LocalDate nextBirthday = dateOfBirth.withYear(referenceDate.getYear());

        // Use February 28 when a leap-day birthday falls in a non-leap year.
        if (dateOfBirth.getMonth() == java.time.Month.FEBRUARY && dateOfBirth.getDayOfMonth() == 29
            && !Year.isLeap(referenceDate.getYear())) {
            nextBirthday = LocalDate.of(referenceDate.getYear(), java.time.Month.FEBRUARY, 28);
        }

        // Move to next year if this year's birthday has already passed.
        if (!nextBirthday.isAfter(referenceDate) && !nextBirthday.equals(referenceDate)) {
            nextBirthday = nextBirthday.plusYears(1);
            if (dateOfBirth.getMonth() == java.time.Month.FEBRUARY && dateOfBirth.getDayOfMonth() == 29
                && !Year.isLeap(nextBirthday.getYear())) {
                nextBirthday = LocalDate.of(nextBirthday.getYear(), java.time.Month.FEBRUARY, 28);
            }
        }
        return nextBirthday;
    }

    public long daysUntilNextBirthday() {
        return ChronoUnit.DAYS.between(referenceDate, calculateNextBirthday());
    }

    public boolean isBirthYearLeapYear() {
        return Year.isLeap(dateOfBirth.getYear());
    }

    public void displayReport() {
        System.out.println("========== CUSTOMER REPORT ==========");
        System.out.println();
        System.out.println("Customer Name: " + customerName);
        System.out.println("Date of Birth: " + dateOfBirth.format(DISPLAY_DATE_FORMATTER));

        Period age = calculateAge();
        System.out.println("Current Age: " + age.getYears() + " Years, " + age.getMonths() + " Months, " + age.getDays() + " Days");

        System.out.println("Account Eligibility: " + (isEligible() ? "ELIGIBLE" : "NOT ELIGIBLE"));

        LocalDate nextBirthday = calculateNextBirthday();
        System.out.println("Next Birthday: " + nextBirthday.format(DISPLAY_DATE_FORMATTER));
        System.out.println("Days Remaining: " + daysUntilNextBirthday() + " Days");
        System.out.println("Birth Year Leap Year: " + (isBirthYearLeapYear() ? "YES" : "NO"));

        System.out.println();
        System.out.println("=====================================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Customer Name: ");
        String customerName = scanner.nextLine().trim();

        LocalDate dateOfBirth = null;
        // Continue asking until the entered birth date matches the expected format.
        while (dateOfBirth == null) {
            System.out.print("Date of Birth (yyyy-MM-dd): ");
            String dateInput = scanner.nextLine().trim();
            try {
                dateOfBirth = LocalDate.parse(dateInput, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please use yyyy-MM-dd.");
            }
        }

        scanner.close();

        CustomerAgeVerification customer = new CustomerAgeVerification(customerName, dateOfBirth, REFERENCE_DATE);

        // Calculate and report eligibility only after validating the customer data.
        if (customer.isValid()) {
            customer.displayReport();
        }
    }
}
