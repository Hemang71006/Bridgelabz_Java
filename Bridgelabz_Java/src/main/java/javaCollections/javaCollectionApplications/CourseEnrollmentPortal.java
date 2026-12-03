package javaCollections.javaCollectionApplications;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Problem 9 (Collections - Course Enrollment Portal)
 * Store a unique student roster for each course.
 *
 * Author : Hemang
 * Date   : 13-10-2026
 */
public class CourseEnrollmentPortal {

    public static void main(String[] args) {
        // Map each course to the set of students enrolled in it.
        Map<String, Set<String>> studentsByCourse = new HashMap<>();
        enroll(studentsByCourse, "Java", "Asha");
        enroll(studentsByCourse, "Java", "Dev");
        enroll(studentsByCourse, "Java", "Asha");
        enroll(studentsByCourse, "SQL", "Mira");

        // Sets prevent duplicate enrollment for the same course.
        studentsByCourse.forEach((course, students) ->
                System.out.println(course + ": " + students));
    }

    private static void enroll(Map<String, Set<String>> rosters,
                               String course, String student) {
        Set<String> students = rosters.computeIfAbsent(
                course, name -> new HashSet<>());

        if (students.add(student)) {
            System.out.println(student + " enrolled in " + course);
        } else {
            System.out.println(student + " is already enrolled in " + course);
        }
    }
}
