package javaConstructors.level1;

/**
 * Problem 8 (GCR — Java Constructors Level 1 Assignment)
 * Initialize a water tank with a capacity and starting volume,
 * then fill or use water.
 *
 * Author : Hemang
 * Date : 29-09-2026
 */

public class WaterTank {

    private final double capacityLiters;
    private double currentLiters;

    // Use constructor chaining to start an empty tank of the given capacity.
    public WaterTank(double capacityLiters) {
        this(capacityLiters, 0);
    }

    // Validate the initial volume before storing the tank state.
    public WaterTank(double capacityLiters, double startingLiters) {
        if (capacityLiters <= 0 || startingLiters < 0
                || startingLiters > capacityLiters) {
            throw new IllegalArgumentException("Invalid tank measurements.");
        }

        this.capacityLiters = capacityLiters;
        this.currentLiters = startingLiters;
    }

    public void fill(double liters) {
        if (liters <= 0) {
            System.out.println("Fill amount must be positive.");
            return;
        }

        // Clamp the water level so it cannot exceed the tank capacity.
        currentLiters = Math.min(capacityLiters, currentLiters + liters);
    }

    public void useWater(double liters) {
        if (liters <= 0 || liters > currentLiters) {
            System.out.println("Requested water amount is unavailable.");
            return;
        }

        currentLiters -= liters;
    }

    public void displayLevel() {
        System.out.println("Water: " + currentLiters
                + " / " + capacityLiters + " liters");
    }

    public static void main(String[] args) {
        // Start partly full, then demonstrate object state changes.
        WaterTank tank = new WaterTank(200, 80);
        tank.fill(50);
        tank.useWater(30);
        tank.displayLevel();
    }
}
