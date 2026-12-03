package javaOptionalInterface;

import java.time.LocalDate;
import java.time.Period;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalLong;

/**
 * Problem 7: Vehicle Service History and Warranty Validation
 * Problem Statement: Validate warranty coverage by both elapsed time and current odometer reading.
 * Scenario: A manufacturer may have a vehicle record without warranty details or service history.
 * Author: Hemang
 */
public class VehicleServiceHistoryAndWarrantyValidation {

    static class Warranty {
        private final int durationYears;
        private final long maximumKilometres;
        private final String type;

        Warranty(int durationYears, long maximumKilometres, String type) {
            if (durationYears <= 0 || maximumKilometres < 0) {
                throw new IllegalArgumentException("Warranty limits are invalid.");
            }
            this.durationYears = durationYears;
            this.maximumKilometres = maximumKilometres;
            this.type = type;
        }
    }

    static class Vehicle {
        private final String id;
        private final String owner;
        private final LocalDate purchaseDate;
        private final Long odometer;
        private final Warranty warranty;
        private final String serviceHistory;

        Vehicle(String id, String owner, LocalDate purchaseDate, Long odometer,
                Warranty warranty, String serviceHistory) {
            if (odometer != null && odometer < 0) {
                throw new IllegalArgumentException("Odometer cannot be negative.");
            }
            this.id = id;
            this.owner = owner;
            this.purchaseDate = purchaseDate;
            this.odometer = odometer;
            this.warranty = warranty;
            this.serviceHistory = serviceHistory;
        }

        Optional<Warranty> warranty() {
            // Optional distinguishes missing warranty details from a missing vehicle.
            return Optional.ofNullable(warranty);
        }

        Optional<String> serviceHistory() {
            return Optional.ofNullable(serviceHistory);
        }

        OptionalLong odometer() {
            // OptionalLong represents an absent reading without using a magic number.
            return odometer == null ? OptionalLong.empty() : OptionalLong.of(odometer);
        }
    }

    static class VehicleRepository {
        private final Map<String, Vehicle> vehicles = new LinkedHashMap<>();

        void add(Vehicle vehicle) {
            vehicles.put(vehicle.id, vehicle);
        }

        Optional<Vehicle> findByVehicleId(String id) {
            return Optional.ofNullable(vehicles.get(id));
        }
    }

    public static void main(String[] args) {
        VehicleRepository repository = new VehicleRepository();
        repository.add(new Vehicle("V101", "Rahul", LocalDate.of(2024, 1, 10), 15000L,
                new Warranty(3, 50000, "STANDARD"), "Regular service"));
        repository.add(new Vehicle("V102", "Priya", LocalDate.of(2021, 5, 20), 70000L,
                new Warranty(3, 60000, "STANDARD"), null));
        repository.add(new Vehicle("V103", "Arjun", LocalDate.of(2025, 3, 15), 8000L,
                null, null));
        repository.add(new Vehicle("V104", "Sneha", LocalDate.of(2025, 6, 1), 20000L,
                new Warranty(2, 40000, "EXTENDED"), "Inspection complete"));

        LocalDate evaluationDate = LocalDate.of(2026, 12, 2);
        for (String id : Arrays.asList("V101", "V102", "V103", "V104", "V105")) {
            Optional<Vehicle> found = repository.findByVehicleId(id);
            System.out.println("\nVehicle: " + id);
            if (!found.isPresent()) {
                System.out.println("Status: VEHICLE NOT FOUND");
                continue;
            }

            Vehicle vehicle = found.get();
            // Reject invalid purchase dates before applying warranty rules.
            if (vehicle.purchaseDate.isAfter(evaluationDate)) {
                System.out.println("Status: INVALID PURCHASE DATE");
                continue;
            }
            // flatMap retrieves warranty only for a vehicle that was actually found.
            Optional<Warranty> warranty = found.flatMap(Vehicle::warranty);
            if (!warranty.isPresent()) {
                System.out.println("Warranty Status: DETAILS UNAVAILABLE");
                System.out.println("Reason: Warranty information not found.");
                continue;
            }

            // Keep the warranty object available for coverage details and validation.
            Warranty details = warranty.get();
            // filter checks date and odometer coverage before calculating remaining time.
            Optional<Warranty> active = warranty.filter(item ->
                    !evaluationDate.isAfter(vehicle.purchaseDate.plusYears(item.durationYears))
                            && vehicle.odometer().isPresent()
                            && vehicle.odometer().getAsLong() <= item.maximumKilometres);
            if (active.isPresent()) {
                // map computes remaining calendar time only for a warranty that passed both checks.
                Period remaining = active.map(item ->
                        Period.between(evaluationDate, vehicle.purchaseDate.plusYears(item.durationYears)))
                        .orElse(Period.ZERO);
                System.out.println("Warranty Status: ACTIVE");
                System.out.println("Remaining Time: " + remaining.getYears() + " Years, "
                        + remaining.getMonths() + " Months");
                System.out.println("Coverage: " + vehicle.odometer().orElse(0)
                        + " / " + details.maximumKilometres + " KM (" + details.type + ")");
                vehicle.serviceHistory().ifPresent(history ->
                        System.out.println("Service History: " + history));
            } else {
                // A present warranty can still be expired by time or mileage.
                System.out.println("Warranty Status: EXPIRED");
                System.out.println("Reason: Warranty duration or kilometre coverage exceeded.");
            }
        }
    }
}
