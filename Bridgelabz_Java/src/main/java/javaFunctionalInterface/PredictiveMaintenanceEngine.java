package javaFunctionalInterface;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.function.IntPredicate;
import java.util.function.ToDoubleFunction;
import java.util.stream.Collectors;

/**
 * Problem 7: Industrial Equipment Predictive Maintenance
 * Convert sensor readings and operating history into a prioritized maintenance recommendation.
 * Rank machines by health score and identify those that require immediate maintenance.
 *
 * Author : Hemang
 */
public class PredictiveMaintenanceEngine {

    @FunctionalInterface
    interface MaintenanceStrategy {
        String recommend(Machine machine);
    }

    static class Machine {
        private final String id;
        private final double temperature;
        private final double vibration;
        private final int operatingHours;
        private final LocalDate lastMaintenanceDate;
        private final double loadPercentage;
        private final int failureCount;

        Machine(String id, double temperature, double vibration, int operatingHours,
                LocalDate lastMaintenanceDate, double loadPercentage, int failureCount) {
            // Reject invalid sensor readings before the score is computed.
            if (!Double.isFinite(temperature) || !Double.isFinite(vibration)
                    || !Double.isFinite(loadPercentage) || temperature < 0 || vibration < 0
                    || operatingHours < 0 || loadPercentage < 0 || failureCount < 0
                    || loadPercentage > 100 || lastMaintenanceDate.isAfter(LocalDate.now())) {
                throw new IllegalArgumentException("Machine sensor or maintenance data is invalid.");
            }
            this.id = id;
            this.temperature = temperature;
            this.vibration = vibration;
            this.operatingHours = operatingHours;
            this.lastMaintenanceDate = lastMaintenanceDate;
            this.loadPercentage = loadPercentage;
            this.failureCount = failureCount;
        }
    }

    public static void main(String[] args) {
        List<Machine> machines = Arrays.asList(
                new Machine("M101", 75, 5.2, 5200,
                        LocalDate.now().minusMonths(2), 75, 1),
                new Machine("M102", 70, 7.5, 4600,
                        LocalDate.now().minusMonths(5), 92, 1),
                new Machine("M103", 76, 7.5, 5200,
                        LocalDate.now().minusMonths(8), 80, 2),
                new Machine("M104", 90, 5.0, 6000,
                        LocalDate.now().minusMonths(1), 95, 3)
        );

        // Primitive-specialized scoring avoids boxing sensor scores during sorting.
        ToDoubleFunction<Machine> healthScore = machine -> Math.max(0,
                100 - (machine.temperature > 80 ? 20 : 0)
                        - (machine.vibration > 7.0 ? 25 : 0)
                        - (machine.operatingHours > 5000 ? 15 : 0)
                        - (machine.loadPercentage > 90 ? 20 : 0)
                        - (machine.failureCount > 2 ? 20 : 0));
        // Independent thresholds make the emergency rule easy to adjust.
        // Emergency is a primitive-int policy; the score is clamped before conversion.
        IntPredicate requiresEmergencyMaintenance = score -> score < 50;
        Function<Machine, String> classify = machine -> {
            int score = (int) healthScore.applyAsDouble(machine);
            if (requiresEmergencyMaintenance.test(score)) {
                return "IMMEDIATE MAINTENANCE";
            }
            return score > 75 ? "NORMAL" : "SCHEDULED MAINTENANCE";
        };
        // The strategy interface makes a recommendation policy injectable at call sites.
        MaintenanceStrategy strategy = classify::apply;

        // A sorted stream creates a priority view without changing machine records.
        List<Machine> priorityOrder = machines.stream()
                .sorted(Comparator.comparingDouble(healthScore::applyAsDouble))
                .collect(Collectors.toList());
        System.out.println("========== MAINTENANCE PRIORITY ==========");
        priorityOrder.forEach(machine -> {
            System.out.println("Machine: " + machine.id);
            System.out.println("Health Score: " + (int) healthScore.applyAsDouble(machine));
            System.out.println("Recommendation: " + strategy.recommend(machine));
            System.out.println("Last Maintenance: " + machine.lastMaintenanceDate);
            System.out.println();
        });
    }
}
