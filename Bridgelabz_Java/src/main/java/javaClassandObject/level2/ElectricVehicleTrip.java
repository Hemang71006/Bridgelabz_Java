package javaClassandObject.level2;

/**
 * Problem 8 (GCR — Java Class and Object Level 2 Assignment)
 * Track an electric vehicle's battery as it charges and travels.
 *
 * Author : Hemang
 * Date : 28-09-2026
 */

public class ElectricVehicleTrip {

    private final String model;
    private final double batteryCapacityKwh;
    private final double consumptionKwhPerKm;
    private double batteryLevelKwh;

    // Store the vehicle's specifications and initial battery charge.
    public ElectricVehicleTrip(String model, double batteryCapacityKwh,
                               double consumptionKwhPerKm) {
        this.model = model;
        this.batteryCapacityKwh = batteryCapacityKwh;
        this.consumptionKwhPerKm = consumptionKwhPerKm;
        this.batteryLevelKwh = 0;
    }

    public void charge(double energyKwh) {
        if (energyKwh <= 0) {
            System.out.println("Charging amount must be positive.");
            return;
        }

        // Stop charging at the battery's maximum capacity.
        batteryLevelKwh = Math.min(
                batteryCapacityKwh, batteryLevelKwh + energyKwh);
        System.out.println(model + " charged to "
                + batteryLevelKwh + " kWh.");
    }

    public boolean drive(double distanceKm) {
        if (distanceKm <= 0) {
            System.out.println("Trip distance must be positive.");
            return false;
        }

        double energyNeeded = distanceKm * consumptionKwhPerKm;
        if (energyNeeded > batteryLevelKwh) {
            System.out.println("Not enough charge for this trip.");
            return false;
        }

        // Subtract the energy used after confirming the trip is possible.
        batteryLevelKwh -= energyNeeded;
        System.out.println(model + " traveled " + distanceKm + " km.");
        return true;
    }

    public double getRemainingRangeKm() {
        return batteryLevelKwh / consumptionKwhPerKm;
    }

    public void displayBatteryStatus() {
        System.out.println("Battery remaining: " + batteryLevelKwh + " kWh");
        System.out.println("Estimated range: " + getRemainingRangeKm() + " km");
    }

    public static void main(String[] args) {
        // Charge the vehicle, take a trip, and inspect its remaining range.
        ElectricVehicleTrip vehicle =
                new ElectricVehicleTrip("City EV", 40, 0.16);
        vehicle.charge(30);
        vehicle.drive(50);
        vehicle.displayBatteryStatus();
    }
}
