package javaClassandObject.level2;

import java.util.ArrayList;

/**
 * Problem 6 (GCR — Java Class and Object Level 2 Assignment)
 * Model a course that enrolls learner objects up to a seat limit.
 *
 * Author : Hemang
 * Date : 28-09-2026
 */

public class CourseEnrollment {

    static class Learner {
        private final int learnerId;
        private final String name;

        Learner(int learnerId, String name) {
            this.learnerId = learnerId;
            this.name = name;
        }

        public int getLearnerId() {
            return learnerId;
        }

        public String getName() {
            return name;
        }
    }

    static class Course {
        private final String courseName;
        private final int seatLimit;
        private final ArrayList<Learner> enrolledLearners =
                new ArrayList<>();

        Course(String courseName, int seatLimit) {
            this.courseName = courseName;
            this.seatLimit = seatLimit;
        }

        public boolean enroll(Learner learner) {
            // Avoid enrolling the same learner more than once.
            for (Learner enrolled : enrolledLearners) {
                if (enrolled.getLearnerId() == learner.getLearnerId()) {
                    System.out.println(learner.getName()
                            + " is already enrolled.");
                    return false;
                }
            }

            // Do not accept another learner after all seats are filled.
            if (enrolledLearners.size() == seatLimit) {
                System.out.println("No seats available for "
                        + learner.getName() + ".");
                return false;
            }

            enrolledLearners.add(learner);
            System.out.println(learner.getName()
                    + " enrolled in " + courseName + ".");
            return true;
        }

        public void displayRoster() {
            System.out.println("Learners in " + courseName + ":");
            for (Learner learner : enrolledLearners) {
                System.out.println(learner.getLearnerId()
                        + " - " + learner.getName());
            }
        }
    }

    public static void main(String[] args) {
        // The course stores learner objects and enforces its seat limit.
        Course course = new Course("Java Basics", 2);
        Learner firstLearner = new Learner(101, "Maya");
        Learner secondLearner = new Learner(102, "Arun");
        Learner thirdLearner = new Learner(103, "Leena");

        course.enroll(firstLearner);
        course.enroll(secondLearner);
        course.enroll(thirdLearner);
        course.displayRoster();
    }
}
