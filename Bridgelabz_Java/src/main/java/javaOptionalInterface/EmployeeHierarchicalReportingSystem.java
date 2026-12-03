package javaOptionalInterface;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * Problem 5: Employee Hierarchical Reporting System
 * Problem Statement: Resolve direct and higher-level managers through optional reporting relationships.
 * Scenario: A company needs to report hierarchy details even when an employee has no manager.
 * Author: Hemang
 */
public class EmployeeHierarchicalReportingSystem {

    static class Employee {
        private final String id;
        private final String name;
        private final String department;
        private final double salary;
        private final String managerId;

        Employee(String id, String name, String department, double salary, String managerId) {
            if (id == null || id.trim().isEmpty() || salary < 0 || id.equals(managerId)) {
                throw new IllegalArgumentException("Invalid employee details or self-reporting relationship.");
            }
            this.id = id;
            this.name = name;
            this.department = department;
            this.salary = salary;
            this.managerId = managerId;
        }

        Optional<String> managerId() {
            return Optional.ofNullable(managerId);
        }
    }

    static class EmployeeNotFoundException extends RuntimeException {
        EmployeeNotFoundException(String employeeId) {
            super("Employee not found: " + employeeId);
        }
    }

    static class EmployeeRepository {
        private final Map<String, Employee> employees = new HashMap<>();

        void add(Employee employee) {
            // putIfAbsent prevents an employee ID from being silently overwritten.
            if (employees.putIfAbsent(employee.id, employee) != null) {
                throw new IllegalArgumentException("Duplicate employee ID: " + employee.id);
            }
        }

        Optional<Employee> findById(String id) {
            return Optional.ofNullable(employees.get(id));
        }

        Employee requireEmployee(String id) {
            // Convert an absent repository result into a domain-specific exception.
            return findById(id).orElseThrow(() -> new EmployeeNotFoundException(id));
        }

        void validateNoCircularReporting() {
            for (Employee employee : employees.values()) {
                Set<String> visitedIds = new HashSet<>();
                Optional<Employee> current = Optional.of(employee);
                // Follow manager links and reject any ID encountered twice.
                while (current.isPresent()) {
                    Employee person = current.get();
                    // Repeated IDs indicate that the reporting chain loops back on itself.
                    if (!visitedIds.add(person.id)) {
                        throw new IllegalStateException("Circular reporting at employee: " + person.id);
                    }
                    current = person.managerId().flatMap(this::findById);
                }
            }
        }
    }

    public static void main(String[] args) {
        EmployeeRepository repository = new EmployeeRepository();
        repository.add(new Employee("E101", "Raj", "IT", 150000, "E102"));
        repository.add(new Employee("E102", "Priya", "IT", 180000, "E103"));
        repository.add(new Employee("E103", "Arjun", "IT", 220000, null));
        repository.add(new Employee("E104", "Sneha", "HR", 90000, "E105"));
        repository.add(new Employee("E105", "Kiran", "HR", 120000, null));
        repository.validateNoCircularReporting();

        for (String id : new String[]{"E101", "E104", "E103", "E110"}) {
            try {
                // orElseThrow reports a missing employee separately from a missing manager.
                Employee employee = repository.requireEmployee(id);
                Optional<Employee> manager = employee.managerId().flatMap(repository::findById);
                Optional<Employee> seniorManager = manager
                        .flatMap(Employee::managerId)
                        .flatMap(repository::findById);
                // Each flatMap follows one optional manager link without nested Optionals.
                System.out.println("\nEmployee: " + employee.name);

                // filter identifies managers that meet the salary threshold.
                String managerName = manager
                        .filter(person -> person.salary > 100000)
                        .map(person -> person.name)
                        .orElse("Not Available");
                // Missing higher-level managers do not invalidate the employee record.
                System.out.println("Direct Manager: " + managerName);
                System.out.println("Manager's Manager: "
                        + seniorManager.map(person -> person.name).orElse("Not Available"));
                // A manager-less employee is the top of the reporting chain.
                System.out.println("Hierarchy Status: " + (manager.isPresent()
                        ? seniorManager.isPresent() ? "COMPLETE" : "PARTIAL"
                        : "TOP LEVEL EMPLOYEE"));
            } catch (EmployeeNotFoundException exception) {
                System.out.println("\nERROR: " + exception.getMessage());
            }
        }
    }
}
