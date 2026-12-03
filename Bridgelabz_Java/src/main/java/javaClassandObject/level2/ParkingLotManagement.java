package javaClassandObject.level2;

import java.util.ArrayList;

/**
 * Problem 7 (GCR — Java Class and Object Level 2 Assignment)
 * Manage parking spots and the vehicles parked in them.
 *
 * Author : Hemang
 * Date : 28-09-2026
 */

public class ParkingLotManagement {

    static class Vehicle {
        private final String licensePlate;

        Vehicle(String licensePlate) {
            this.licensePlate = licensePlate;
        }

        public String getLicensePlate() {
            return licensePlate;
        }
    }

    static class ParkingSpot {
        private final int spotNumber;
        private Vehicle parkedVehicle;

        ParkingSpot(int spotNumber) {
            this.spotNumber = spotNumber;
        }

        public boolean park(Vehicle vehicle) {
            if (parkedVehicle != null) {
                return false;
            }

            parkedVehicle = vehicle;
            return true;
        }

        public boolean release(String licensePlate) {
            if (parkedVehicle == null
                    || !parkedVehicle.getLicensePlate().equals(licensePlate)) {
                return false;
            }

            parkedVehicle = null;
            return true;
        }

        public boolean isAvailable() {
            return parkedVehicle == null;
        }

        public int getSpotNumber() {
            return spotNumber;
        }
    }

    static class ParkingLot {
        private final ArrayList<ParkingSpot> spots = new ArrayList<>();

        ParkingLot(int capacity) {
            // Create a separate spot object for every parking space.
            for (int i = 1; i <= capacity; i++) {
                spots.add(new ParkingSpot(i));
            }
        }

        public boolean parkVehicle(Vehicle vehicle) {
            for (ParkingSpot spot : spots) {
                if (spot.isAvailable() && spot.park(vehicle)) {
                    System.out.println(vehicle.getLicensePlate()
                            + " parked in spot " + spot.getSpotNumber() + ".");
                    return true;
                }
            }

            System.out.println("No parking spot is available.");
            return false;
        }

        public boolean removeVehicle(String licensePlate) {
            for (ParkingSpot spot : spots) {
                if (spot.release(licensePlate)) {
                    System.out.println(licensePlate + " left spot "
                            + spot.getSpotNumber() + ".");
                    return true;
                }
            }

            System.out.println("Vehicle was not found.");
            return false;
        }

        public int countAvailableSpots() {
            int available = 0;
            for (ParkingSpot spot : spots) {
                if (spot.isAvailable()) {
                    available++;
                }
            }
            return available;
        }
    }

    public static void main(String[] args) {
        // Vehicles interact with a lot that assigns available spot objects.
        ParkingLot lot = new ParkingLot(2);
        Vehicle car = new Vehicle("ABC-123");
        Vehicle van = new Vehicle("XYZ-789");

        lot.parkVehicle(car);
        lot.parkVehicle(van);
        System.out.println("Available spots: " + lot.countAvailableSpots());
        lot.removeVehicle("ABC-123");
        System.out.println("Available spots: " + lot.countAvailableSpots());
    }
}
