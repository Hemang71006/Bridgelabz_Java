package javaStreams;

import java.util.Arrays;
import java.util.DoubleSummaryStatistics;
import java.util.List;

/**
 * Problem: Summarize employee salaries with a primitive stream.
 *
 * Author : Hemang
 * Date   : 15-10-2026
 */
public class EmployeeSalaryStatistics {

    static class Employee {
        private final String name;
        private final double salary;

        Employee(String name, double salary) {
            this.name = name;
            this.salary = salary;
        }

        double getSalary() {
            return salary;
        }

        String getName() {
            return name;
        }
    }

    public static void main(String[] args) {
        // Create a small salary list for the department report.
        List<Employee> employees = Arrays.asList(
                new Employee("Mira", 52000),
                new Employee("Dev", 46000),
                new Employee("Asha", 61000)
        );

        // Convert employee objects to salaries and collect common statistics.
        DoubleSummaryStatistics salaryStats = employees.stream()
                .mapToDouble(Employee::getSalary)
                .summaryStatistics();

        System.out.println("Employee count: " + salaryStats.getCount());
        System.out.println("Lowest salary: " + salaryStats.getMin());
        System.out.println("Highest salary: " + salaryStats.getMax());
        System.out.println("Average salary: " + salaryStats.getAverage());

        // Sort names separately to show a simple object-stream pipeline.
        employees.stream()
                .map(Employee::getName)
                .sorted()
                .forEach(System.out::println);
    }
}
