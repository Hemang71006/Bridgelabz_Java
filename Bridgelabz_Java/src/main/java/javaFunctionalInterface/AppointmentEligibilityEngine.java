package javaFunctionalInterface;

import java.util.Arrays;
import java.util.List;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * Problem 2: Hospital Appointment Eligibility Engine
 * Apply appointment eligibility and consultation affordability as separate decisions.
 * Critical cases bypass insurance checks; other priorities follow insurance, age, and budget rules.
 *
 * Author : Hemang
 */
public class AppointmentEligibilityEngine {

    enum Priority {
        CRITICAL, HIGH, NORMAL
    }

    @FunctionalInterface
    interface EligibilityChecker {
        boolean isEligible(Patient patient);
    }

    static class Patient {
        private final String id;
        private final String name;
        private final int age;
        private final Priority priority;
        private final boolean insured;
        private final double consultationFee;
        private final double medicalBudget;

        Patient(String id, String name, int age, Priority priority, boolean insured,
                double consultationFee, double medicalBudget) {
            if (age < 0 || consultationFee <= 0 || medicalBudget < 0
                    || !Double.isFinite(consultationFee) || !Double.isFinite(medicalBudget)) {
                throw new IllegalArgumentException("Patient age, fee, or budget is invalid.");
            }
            this.id = id;
            this.name = name;
            this.age = age;
            this.priority = priority;
            this.insured = insured;
            this.consultationFee = consultationFee;
            this.medicalBudget = medicalBudget;
        }

        boolean hasValidInsurance() {
            return insured;
        }
    }

    public static void main(String[] args) {
        // Sample records include each priority and insurance/budget outcome.
        List<Patient> patients = Arrays.asList(
                new Patient("P101", "Arjun", 42, Priority.CRITICAL, false, 1000, 900),
                new Patient("P102", "Riya", 35, Priority.HIGH, false, 800, 2000),
                new Patient("P103", "Kabir", 17, Priority.NORMAL, true, 500, 1000),
                new Patient("P104", "Sneha", 29, Priority.HIGH, true, 2000, 1500),
                new Patient("P105", "Kiran", 53, Priority.CRITICAL, true, 2000, 1000),
                new Patient("P106", "Tara", 21, Priority.NORMAL, true, 1500, 1200)
        );

        // A method reference provides the insurance check independently of the policy.
        Predicate<Patient> validInsurance = Patient::hasValidInsurance;
        // The custom policy preserves the critical-priority exception explicitly.
        EligibilityChecker eligibilityChecker = patient ->
                patient.priority == Priority.CRITICAL
                        || (patient.priority == Priority.HIGH && validInsurance.test(patient))
                        || (patient.priority == Priority.NORMAL && patient.age > 18
                        && validInsurance.test(patient));

        // Insured patients pay 60 percent of the fee; others pay the full fee.
        Function<Patient, Double> payableAmount = patient ->
                patient.consultationFee * (validInsurance.test(patient) ? 0.60 : 1.0);
        // Affordability remains a separate policy so the hospital can replace it.
        BiPredicate<Patient, Double> canAfford = (patient, amount) ->
                patient.medicalBudget >= amount;

        // Report eligibility failures separately from patients who cannot afford care.
        System.out.println("========== APPOINTMENT ELIGIBILITY ==========");
        patients.forEach(patient -> {
            if (!eligibilityChecker.isEligible(patient)) {
                System.out.println(patient.id + " - " + patient.name
                        + " - REJECTED - Reason: Eligibility rules not met");
                return;
            }

            double payable = payableAmount.apply(patient);
            if (!canAfford.test(patient, payable)) {
                System.out.println(patient.id + " - " + patient.name
                        + " - REJECTED - Reason: Insufficient Budget");
                return;
            }
            System.out.println(patient.id + " - " + patient.name
                    + " - ELIGIBLE - Payable: " + payable);
        });
    }
}
