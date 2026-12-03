package dateTimeApi;

/*
Problem 1: Employee Attendance & Working Hours Management
Difficulty: Easy | Concepts: LocalDate, LocalTime, Duration, DateTimeFormatter
Scenario: A software company wants to automate employee attendance tracking.
Author: Hemang
*/

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Duration;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class EmployeeAttendance {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");
    private static final DateTimeFormatter DISPLAY_DATE_FORMATTER = DateTimeFormatter.ofPattern("dd MMMM yyyy");
    private static final DateTimeFormatter DISPLAY_TIME_FORMATTER = DateTimeFormatter.ofPattern("hh:mm a");

    private static final LocalTime OFFICE_START_TIME = LocalTime.of(9, 0);

    private static final int REQUIRED_WORKING_HOURS = 8;
    private static final int MAX_WORKING_HOURS = 16;

    private String employeeId;
    private String employeeName;
    private LocalDate attendanceDate;
    private LocalTime checkInTime;
    private LocalTime checkOutTime;

    public EmployeeAttendance(String employeeId, String employeeName,
                              LocalDate attendanceDate, LocalTime checkInTime, LocalTime checkOutTime) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.attendanceDate = attendanceDate;
        this.checkInTime = checkInTime;
        this.checkOutTime = checkOutTime;
    }

    public String getEmployeeId() { return employeeId; }
    public String getEmployeeName() { return employeeName; }
    public LocalDate getAttendanceDate() { return attendanceDate; }
    public LocalTime getCheckInTime() { return checkInTime; }
    public LocalTime getCheckOutTime() { return checkOutTime; }

    public boolean isValid() {
        if (employeeId == null || employeeId.trim().isEmpty()) {
            System.out.println("Error: Employee ID cannot be empty.");
            return false;
        }
        if (employeeName == null || employeeName.trim().length() < 3) {
            System.out.println("Error: Employee name must contain at least 3 characters.");
            return false;
        }
        if (attendanceDate == null) {
            System.out.println("Error: Attendance date is invalid.");
            return false;
        }
        if (checkInTime == null || checkOutTime == null) {
            System.out.println("Error: Check-in and check-out times are invalid.");
            return false;
        }
        if (!checkOutTime.isAfter(checkInTime)) {
            System.out.println("Error: Invalid check-out time. Check-out must be after check-in.");
            return false;
        }
        // Check the elapsed shift length against the configured maximum.
        Duration duration = Duration.between(checkInTime, checkOutTime);
        long hours = duration.toHours();
        if (hours > MAX_WORKING_HOURS) {
            System.out.println("Error: Working duration cannot exceed 16 hours.");
            return false;
        }
        return true;
    }

    public String getArrivalStatus() {
        return (checkInTime.isBefore(OFFICE_START_TIME) || checkInTime.equals(OFFICE_START_TIME)) ? "ON TIME" : "LATE";
    }

    public Duration getWorkingDuration() {
        return Duration.between(checkInTime, checkOutTime);
    }

    public boolean isWorkingHoursCompleted() {
        return getWorkingDuration().toHours() >= REQUIRED_WORKING_HOURS;
    }

    public Duration getRemainingDuration() {
        if (isWorkingHoursCompleted()) {
            return Duration.ZERO;
        }
        return Duration.ofHours(REQUIRED_WORKING_HOURS).minus(getWorkingDuration());
    }

    public void displayReport() {
        System.out.println("========== ATTENDANCE REPORT ==========");
        System.out.println();
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Attendance Date: " + attendanceDate.format(DISPLAY_DATE_FORMATTER));
        System.out.println("Day: " + attendanceDate.getDayOfWeek());
        System.out.println("Check-in Time: " + checkInTime.format(DISPLAY_TIME_FORMATTER));
        System.out.println("Check-out Time: " + checkOutTime.format(DISPLAY_TIME_FORMATTER));
        System.out.println("Arrival Status: " + getArrivalStatus());

        Duration workingDuration = getWorkingDuration();
        long workingHours = workingDuration.toHours();
        long workingMinutes = workingDuration.toMinutesPart();
        System.out.println("Total Working Hours: " + workingHours + " Hours " + workingMinutes + " Minutes");
        System.out.println("Required Working Hours: " + REQUIRED_WORKING_HOURS + " Hours");

        if (isWorkingHoursCompleted()) {
            System.out.println("Working Hours Status: COMPLETED");
        } else {
            Duration remaining = getRemainingDuration();
            System.out.println("Working Hours Status: INSUFFICIENT");
            System.out.println("Remaining Duration: " + remaining.toHours() + " Hours " + remaining.toMinutesPart() + " Minutes");
        }

        System.out.println();
        System.out.println("=======================================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Employee ID: ");
        String employeeId = scanner.nextLine().trim();

        System.out.print("Employee Name: ");
        String employeeName = scanner.nextLine().trim();

        LocalDate attendanceDate = null;
        // Keep prompting until the date matches the required input format.
        while (attendanceDate == null) {
            System.out.print("Attendance Date (yyyy-MM-dd): ");
            String dateInput = scanner.nextLine().trim();
            try {
                attendanceDate = LocalDate.parse(dateInput, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please use yyyy-MM-dd.");
            }
        }

        LocalTime checkInTime = null;
        while (checkInTime == null) {
            System.out.print("Check-in Time (HH:mm): ");
            String timeInput = scanner.nextLine().trim();
            try {
                checkInTime = LocalTime.parse(timeInput, TIME_FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid time format. Please use HH:mm.");
            }
        }

        LocalTime checkOutTime = null;
        while (checkOutTime == null) {
            System.out.print("Check-out Time (HH:mm): ");
            String timeInput = scanner.nextLine().trim();
            try {
                checkOutTime = LocalTime.parse(timeInput, TIME_FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid time format. Please use HH:mm.");
            }
        }

        scanner.close();

        EmployeeAttendance attendance = new EmployeeAttendance(employeeId, employeeName, attendanceDate, checkInTime, checkOutTime);

        // Display a report only after all attendance values pass validation.
        if (attendance.isValid()) {
            attendance.displayReport();
        }
    }
}
