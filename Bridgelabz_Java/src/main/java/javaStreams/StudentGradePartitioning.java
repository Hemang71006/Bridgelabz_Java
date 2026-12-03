package javaStreams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Problem: Partition students into passing and not-yet-passing groups.
 *
 * Author : Hemang
 * Date   : 15-10-2026
 */
public class StudentGradePartitioning {

    static class Student {
        private final String name;
        private final int score;

        Student(String name, int score) {
            this.name = name;
            this.score = score;
        }

        boolean hasPassed() {
            return score >= 50;
        }
    }

    public static void main(String[] args) {
        // Store student scores before applying the pass rule.
        List<Student> students = Arrays.asList(
                new Student("Asha", 82),
                new Student("Kiran", 46),
                new Student("Mira", 67),
                new Student("Dev", 39)
        );

        // partitioningBy always creates groups for true and false results.
        Map<Boolean, List<Student>> groups = students.stream()
                .collect(Collectors.partitioningBy(Student::hasPassed));

        // Print both groups using the predicate result as the map key.
        System.out.println("Passed students:");
        groups.get(true).forEach(student -> System.out.println("- " + student.name));
        System.out.println("Students needing support:");
        groups.get(false).forEach(student -> System.out.println("- " + student.name));
    }
}
