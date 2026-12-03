package javaClassandObject.level2;

/**
 * Problem 9 (GCR — Java Class and Object Level 2 Assignment)
 * Record a person's daily steps and check progress toward a goal.
 *
 * Author : Hemang
 * Date : 28-09-2026
 */

public class FitnessTracker {

    private final String ownerName;
    private final int dailyStepGoal;
    private int stepsToday;

    // Each tracker keeps its own goal and daily step count.
    public FitnessTracker(String ownerName, int dailyStepGoal) {
        this.ownerName = ownerName;
        this.dailyStepGoal = dailyStepGoal;
        this.stepsToday = 0;
    }

    public void recordSteps(int steps) {
        if (steps < 0) {
            throw new IllegalArgumentException("Steps cannot be negative.");
        }

        // Add new activity to the existing daily total.
        stepsToday += steps;
    }

    public int getRemainingSteps() {
        return Math.max(0, dailyStepGoal - stepsToday);
    }

    public boolean hasReachedGoal() {
        return stepsToday >= dailyStepGoal;
    }

    public void displayProgress() {
        System.out.println("Tracker Owner: " + ownerName);
        System.out.println("Steps Today: " + stepsToday);
        System.out.println("Steps Remaining: " + getRemainingSteps());
        System.out.println("Goal Reached: " + hasReachedGoal());
    }

    public static void main(String[] args) {
        // Record two walks on the same person's tracker.
        FitnessTracker tracker = new FitnessTracker("Maya", 8000);
        tracker.recordSteps(3200);
        tracker.recordSteps(5100);
        tracker.displayProgress();
    }
}
