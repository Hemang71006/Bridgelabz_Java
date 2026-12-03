package javaCollections.javaSets;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Problem 10 (Sets - Find Missing Course Prerequisites)
 * Find which required courses a student has not completed.
 *
 * Author : Hemang
 * Date   : 13-10-2026
 */
public class MissingCoursePrerequisites {

    public static void main(String[] args) {
        Set<String> requiredCourses = new HashSet<>(
                Arrays.asList("Programming", "Data Structures", "Algorithms"));
        Set<String> completedCourses = new HashSet<>(
                Arrays.asList("Programming", "Data Structures"));

        // Copy required courses so the original requirement set remains intact.
        Set<String> missingCourses = new HashSet<>(requiredCourses);
        missingCourses.removeAll(completedCourses);

        if (missingCourses.isEmpty()) {
            System.out.println("All prerequisites are complete.");
        } else {
            System.out.println("Courses to complete: " + missingCourses);
        }
    }
}
