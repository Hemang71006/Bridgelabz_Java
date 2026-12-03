package javaFunctionalInterface;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Problem 8: Dynamic Network Traffic Policy Engine
 * Compose subscription limits, congestion rules, and a shared-capacity priority queue.
 * Enterprise subscribers receive priority during severe congestion while allocations remain capped.
 *
 * Author : Hemang
 */
public class BandwidthPolicyEngine {

    enum Plan {
        BASIC, PREMIUM, ENTERPRISE
    }

    enum Priority {
        STANDARD, HIGH
    }

    @FunctionalInterface
    interface BandwidthPolicy {
        double allocate(Subscriber subscriber);
    }

    static class Subscriber {
        private final String id;
        private final Plan plan;
        private final double requestedMbps;
        private final double currentUsageMbps;
        private final double congestionPercentage;
        private final Priority priority;

        Subscriber(String id, Plan plan, double requestedMbps, double currentUsageMbps,
                   double congestionPercentage, Priority priority) {
            if (!Double.isFinite(requestedMbps) || !Double.isFinite(currentUsageMbps)
                    || !Double.isFinite(congestionPercentage) || requestedMbps <= 0
                    || currentUsageMbps < 0 || congestionPercentage < 0
                    || congestionPercentage > 100) {
                throw new IllegalArgumentException("Subscriber bandwidth values are invalid.");
            }
            this.id = id;
            this.plan = plan;
            this.requestedMbps = requestedMbps;
            this.currentUsageMbps = currentUsageMbps;
            this.congestionPercentage = congestionPercentage;
            this.priority = priority;
        }
    }

    static class Allocation {
        private final Subscriber subscriber;
        private final double allocatedMbps;

        Allocation(Subscriber subscriber, double allocatedMbps) {
            this.subscriber = subscriber;
            this.allocatedMbps = allocatedMbps;
        }
    }

    public static void main(String[] args) {
        List<Subscriber> subscribers = Arrays.asList(
                new Subscriber("S101", Plan.PREMIUM, 80, 50, 40, Priority.HIGH),
                new Subscriber("S102", Plan.BASIC, 18, 10, 20, Priority.STANDARD),
                new Subscriber("S103", Plan.ENTERPRISE, 240, 110, 75, Priority.HIGH),
                new Subscriber("S104", Plan.PREMIUM, 60, 55, 75, Priority.STANDARD),
                new Subscriber("S105", Plan.BASIC, 25, 18, 40, Priority.STANDARD),
                new Subscriber("S106", Plan.ENTERPRISE, 150, 100, 75, Priority.STANDARD)
        );

        // Plan maximums cap requests before network congestion is applied.
        // The plan ceiling is applied before congestion reduces available bandwidth.
        java.util.function.Function<Subscriber, Double> planLimit = subscriber -> {
            switch (subscriber.plan) {
                case BASIC:
                    return 20.0;
                case PREMIUM:
                    return 100.0;
                default:
                    return 500.0;
            }
        };
        BiFunction<Double, Double, Double> availableAfterCongestion = (requested, congestion) -> {
            double reduction = congestion < 30 ? 0.0 : congestion <= 60 ? 0.20 : 0.50;
            return requested * (1.0 - reduction);
        };
        // Congestion bands are applied consistently for every subscription type.
        // BinaryOperator lets the allocation pipeline consistently choose its tightest limit.
        BinaryOperator<Double> minimumLimit = Math::min;

        // A finite 330 Mbps pool gives enterprise priority practical effect during peak congestion.
        List<Subscriber> processingOrder = new ArrayList<>(subscribers);
        processingOrder.sort(Comparator
                .comparing((Subscriber subscriber) ->
                        subscriber.congestionPercentage > 60 && subscriber.plan == Plan.ENTERPRISE)
                .reversed()
                .thenComparing((Subscriber subscriber) -> subscriber.priority, Comparator.reverseOrder())
                .thenComparing(subscriber -> subscriber.id));
        final double[] remainingSharedCapacity = {330.0};
        BandwidthPolicy allocationPolicy = subscriber -> {
            double planCappedRequest = minimumLimit.apply(
                    subscriber.requestedMbps, planLimit.apply(subscriber));
            double congestionCap = availableAfterCongestion.apply(
                    planCappedRequest, subscriber.congestionPercentage);
            double allocated = minimumLimit.apply(congestionCap, remainingSharedCapacity[0]);
            remainingSharedCapacity[0] -= allocated;
            return Math.max(0, allocated);
        };

        List<Allocation> allocations = processingOrder.stream()
                .map(subscriber -> new Allocation(subscriber, allocationPolicy.allocate(subscriber)))
                .collect(Collectors.toList());
        // Current use is compared to the new allocation without mutating subscribers.
        Predicate<Allocation> exceedsAllocation =
                allocation -> allocation.subscriber.currentUsageMbps > allocation.allocatedMbps;

        System.out.println("========== BANDWIDTH ALLOCATION ==========");
        allocations.forEach(allocation -> {
            Subscriber subscriber = allocation.subscriber;
            System.out.println("Subscriber: " + subscriber.id);
            System.out.println("Plan: " + subscriber.plan);
            System.out.println("Requested: " + subscriber.requestedMbps + " Mbps");
            System.out.println("Allocated: " + allocation.allocatedMbps + " Mbps");
            System.out.println("Status: " + (exceedsAllocation.test(allocation)
                    ? "EXCEEDS LIMIT" : "WITHIN LIMIT"));
        });
        System.out.println("Remaining Shared Capacity: " + remainingSharedCapacity[0] + " Mbps");
    }
}
