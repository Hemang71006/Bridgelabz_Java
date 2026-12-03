package javaFunctionalInterface;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * Problem 4: Delivery Assignment and Route Prioritization
 * Price deliveries and sort a copy so express routes receive priority.
 * Free-delivery eligibility overrides express pricing; distance prioritizes routes within each group.
 *
 * Author : Hemang
 */
public class DeliveryAssignmentEngine {

    enum Priority {
        EXPRESS, STANDARD
    }

    static class Delivery {
        private final String id;
        private final String destination;
        private final double distanceKm;
        private final double packageWeightKg;
        private final Priority priority;
        private final double baseCharge;

        Delivery(String id, String destination, double distanceKm, double packageWeightKg,
                 Priority priority, double baseCharge) {
            // Validate values at construction so later stream policies use trusted data.
            if (distanceKm <= 0 || packageWeightKg < 0 || baseCharge < 0
                    || !Double.isFinite(distanceKm) || !Double.isFinite(packageWeightKg)
                    || !Double.isFinite(baseCharge)) {
                throw new IllegalArgumentException("Delivery distance, weight, or charge is invalid.");
            }
            this.id = id;
            this.destination = destination;
            this.distanceKm = distanceKm;
            this.packageWeightKg = packageWeightKg;
            this.priority = priority;
            this.baseCharge = baseCharge;
        }
    }

    public static void main(String[] args) {
        List<Delivery> deliveries = new ArrayList<>(Arrays.asList(
                new Delivery("D101", "Lake Road", 20, 3.2, Priority.STANDARD, 120),
                new Delivery("D102", "Central Market", 12, 2.0, Priority.EXPRESS, 120),
                new Delivery("D103", "Hill Street", 8, 4.5, Priority.STANDARD, 80),
                new Delivery("D104", "Airport Road", 5, 1.5, Priority.EXPRESS, 100),
                new Delivery("D105", "River Avenue", 9, 6.0, Priority.EXPRESS, 90)
        ));

        // Predicates keep urgency and free-delivery eligibility independently reusable.
        Predicate<Delivery> isExpress = delivery -> delivery.priority == Priority.EXPRESS;
        Predicate<Delivery> qualifiesForFreeDelivery = delivery ->
                delivery.distanceKm < 10 && delivery.packageWeightKg < 5;
        // The function applies the express multiplier only after checking free-delivery rules.
        // Free delivery overrides the express multiplier when both policies match.
        Function<Delivery, Double> finalCharge = delivery -> {
            if (qualifiesForFreeDelivery.test(delivery)) {
                return 0.0;
            }
            return delivery.baseCharge * (isExpress.test(delivery) ? 1.5 : 1.0);
        };
        // A supplier generates a fresh dispatch reference rather than a fixed sample value.
        Supplier<String> dispatchReference =
                () -> "DSP-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        // Express priority is the primary sort key; distance breaks ties within each group.
        Comparator<Delivery> routeOrder = Comparator
                .comparing((Delivery delivery) -> isExpress.test(delivery)).reversed()
                .thenComparingDouble(delivery -> delivery.distanceKm);

        // Sorting a stream into a new list leaves the original requests untouched.
        List<Delivery> prioritizedDeliveries = deliveries.stream()
                .sorted(routeOrder)
                .collect(java.util.stream.Collectors.toList());

        System.out.println("========== DELIVERY DISPATCH ==========");
        prioritizedDeliveries.forEach(delivery -> {
            double charge = finalCharge.apply(delivery);
            System.out.println(delivery.id + " - " + delivery.destination + " - " + delivery.priority + " - "
                    + delivery.distanceKm + " KM - "
                    + (charge == 0.0 ? "FREE" : String.format(java.util.Locale.ROOT, "%.2f", charge)));
        });
        System.out.println("Dispatch Reference: " + dispatchReference.get());
    }
}
