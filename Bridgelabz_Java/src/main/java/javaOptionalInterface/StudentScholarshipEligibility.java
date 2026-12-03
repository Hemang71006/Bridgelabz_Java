package javaOptionalInterface;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;

/**
 * Problem 4: Student Scholarship Eligibility
 * Problem Statement: Evaluate scholarship rules while distinguishing incomplete student data from ineligibility.
 * Scenario: A university receives academic records with some optional performance or income values missing.
 * Author: Hemang
 */
public class StudentScholarshipEligibility {

    static class Student {
        private final String id;
        private final String name;
        private final int semester;
        private final OptionalDouble cgpa;
        private final OptionalDouble attendance;
        private final OptionalDouble familyIncome;

        Student(String id, String name, int semester, Double cgpa,
                Double attendance, Double familyIncome) {
            this.id = id;
            this.name = name;
            this.semester = semester;
            this.cgpa = validRange(cgpa, 0, 10, "CGPA");
            this.attendance = validRange(attendance, 0, 100, "Attendance");
            this.familyIncome = validRange(familyIncome, 0, Double.MAX_VALUE, "Family income");
        }

        private OptionalDouble validRange(Double value, double minimum,
                                          double maximum, String field) {
            // Empty primitive optionals represent missing measurements without sentinel values.
            if (value == null) {
                return OptionalDouble.empty();
            }
            // Reject invalid recorded values instead of treating them as missing data.
            if (value < minimum || value > maximum) {
                throw new IllegalArgumentException(field + " is outside its valid range.");
            }
            return OptionalDouble.of(value);
        }

        boolean hasCompleteRecord() {
            // Missing any required metric means eligibility cannot yet be decided.
            return cgpa.isPresent() && attendance.isPresent() && familyIncome.isPresent();
        }
    }

    static class StudentRepository {
        private final Map<String, Student> students = new LinkedHashMap<>();

        void add(Student student) {
            if (students.putIfAbsent(student.id, student) != null) {
                throw new IllegalArgumentException("Duplicate student ID: " + student.id);
            }
        }

        Optional<Student> findById(String id) {
            return Optional.ofNullable(students.get(id));
        }
    }

    public static void main(String[] args) {
        StudentRepository repository = new StudentRepository();
        repository.add(new Student("S101", "Rahul", 6, 9.2, 92.0, 300000.0));
        repository.add(new Student("S102", "Priya", 6, 8.1, 95.0, 250000.0));
        repository.add(new Student("S103", "Arjun", 6, 9.0, null, 200000.0));
        repository.add(new Student("S104", "Sneha", 6, 8.9, 90.0, 600000.0));
        repository.add(new Student("S105", "Kiran", 6, null, 90.0, 300000.0));

        System.out.println("========== SCHOLARSHIP EVALUATION ==========");
        for (String id : new String[]{"S101", "S102", "S103", "S104", "S105"}) {
            Optional<Student> record = repository.findById(id);
            if (!record.isPresent()) {
                continue;
            }
            // The repository lookup remains separate from the student's missing metrics.
            Student student = record.get();
            System.out.println("\nStudent: " + student.name);

            // Missing primitive values are identified before eligibility is evaluated.
            if (!student.hasCompleteRecord()) {
                String reason = !student.cgpa.isPresent() ? "CGPA unavailable"
                        : !student.attendance.isPresent() ? "Attendance information unavailable"
                        : "Family income information unavailable";
                System.out.println("Result: RECORD INCOMPLETE");
                System.out.println("Reason: " + reason);
                continue;
            }

            // orElse supplies safe values only after completeness has been established.
            // filter applies all scholarship rules to a complete student record.
            Optional<Student> eligible = record.filter(s ->
                    s.cgpa.orElse(0) >= 8.5
                            && s.attendance.orElse(0) >= 85
                            && s.familyIncome.orElse(Double.MAX_VALUE) < 500000);
            if (eligible.isPresent()) {
                System.out.println("CGPA: " + student.cgpa.orElse(0));
                System.out.println("Attendance: " + student.attendance.orElse(0) + "%");
                System.out.println("Annual Income: " + student.familyIncome.orElse(0));
                System.out.println("Result: SCHOLARSHIP ELIGIBLE");
            } else {
                System.out.println("Result: NOT ELIGIBLE");
                String reason = student.cgpa.orElse(0) < 8.5 ? "CGPA below 8.5"
                        : student.attendance.orElse(0) < 85 ? "Attendance below 85%"
                        : "Family income exceeds eligibility limit";
                System.out.println("Reason: " + reason);
            }
        }
    }
}
