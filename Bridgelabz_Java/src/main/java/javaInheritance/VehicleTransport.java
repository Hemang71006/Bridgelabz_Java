package javaInheritance;

/**
 * Problem 3: Vehicle and Transport System
 * Demonstrates inheritance and polymorphism using a Vehicle array.
 *
 * Author : Hemang
 * Date : 02-10-2026
 */

class TransportVehicle {

    int maxSpeed;
    String fuelType;

    // Constructor to initialize vehicle details
    TransportVehicle(int maxSpeed, String fuelType) {
        this.maxSpeed = maxSpeed;
        this.fuelType = fuelType;
    }

    // Display common vehicle information
    void displayInfo() {
        System.out.println("Max Speed: " + maxSpeed + " km/h");
        System.out.println("Fuel Type: " + fuelType);
    }
}

class Car extends TransportVehicle {

    int seatCapacity;

    Car(int maxSpeed, String fuelType, int seatCapacity) {
        super(maxSpeed, fuelType);
        this.seatCapacity = seatCapacity;
    }

    // Override displayInfo for Car
    @Override
    void displayInfo() {
        System.out.println("Car");
        super.displayInfo();
        System.out.println("Seat Capacity: " + seatCapacity);
    }
}

class Truck extends TransportVehicle {

    double loadCapacity;

    Truck(int maxSpeed, String fuelType, double loadCapacity) {
        super(maxSpeed, fuelType);
        this.loadCapacity = loadCapacity;
    }

    // Override displayInfo for Truck
    @Override
    void displayInfo() {
        System.out.println("Truck");
        super.displayInfo();
        System.out.println("Load Capacity: " + loadCapacity + " tons");
    }
}

class Motorcycle extends TransportVehicle {

    boolean hasGear;

    Motorcycle(int maxSpeed, String fuelType, boolean hasGear) {
        super(maxSpeed, fuelType);
        this.hasGear = hasGear;
    }

    // Override displayInfo for Motorcycle
    @Override
    void displayInfo() {
        System.out.println("Motorcycle");
        super.displayInfo();
        System.out.println("Has Gear: " + hasGear);
    }
}

public class VehicleTransport {

    public static void main(String[] args) {

        // Store different subclass objects in a TransportVehicle array
        TransportVehicle[] vehicles = {
                new Car(180, "Petrol", 5),
                new Truck(120, "Diesel", 10),
                new Motorcycle(150, "Petrol", true)
        };

        // Call overridden methods using polymorphism
        for (TransportVehicle vehicle : vehicles) {
            vehicle.displayInfo();
            System.out.println();
        }
    }
}
