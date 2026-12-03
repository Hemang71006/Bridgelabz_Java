package javaStacksQueuesHashMaps.hashMaps;

import java.util.HashMap;
import java.util.Map;

/**
 * Problem 14 (Employee Directory Lookup)
 * Store employee names by ID and retrieve an employee by ID.
 *
 * Author : Hemang
 * Date : 07-10-2026
 */

public class EmployeeDirectoryLookup {

    private final Map<Integer, String> employees = new HashMap<>();

    public void addEmployee(int employeeId, String name) {
        employees.put(employeeId, name);
    }

    public String findEmployee(int employeeId) {
        return employees.get(employeeId);
    }

    public static void main(String[] args) {
        EmployeeDirectoryLookup directory = new EmployeeDirectoryLookup();
        directory.addEmployee(101, "Hemang");
        directory.addEmployee(102, "Asha");

        System.out.println("Employee 101: "
                + directory.findEmployee(101));
        System.out.println("Employee 103: "
                + directory.findEmployee(103));
    }
}
