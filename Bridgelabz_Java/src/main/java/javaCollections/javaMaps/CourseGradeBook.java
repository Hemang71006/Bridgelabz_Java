package javaCollections.javaMaps;

import java.util.HashMap;
import java.util.Map;

/**
 * Problem 8 (Maps - Course Grade Book)
 * Store and retrieve a student's score for each course.
 *
 * Author : Hemang
 * Date   : 13-10-2026
 */
public class CourseGradeBook {

    public static void main(String[] args) {
        // The outer map selects a student; the inner map stores course scores.
        Map<String, Map<String, Integer>> gradesByStudent = new HashMap<>();
        addGrade(gradesByStudent, "Asha", "Java", 91);
        addGrade(gradesByStudent, "Asha", "Collections", 88);
        addGrade(gradesByStudent, "Dev", "Java", 84);

        // Read a nested value after checking that the student is present.
        Map<String, Integer> ashaGrades = gradesByStudent.get("Asha");
        System.out.println("Asha's course grades: " + ashaGrades);
        System.out.println("Dev's Java score: "
                + gradesByStudent.get("Dev").get("Java"));
    }

    private static void addGrade(
            Map<String, Map<String, Integer>> gradeBook,
            String student, String course, int score) {
        Map<String, Integer> courseGrades = gradeBook.computeIfAbsent(
                student, name -> new HashMap<>());
        courseGrades.put(course, score);
    }
}
