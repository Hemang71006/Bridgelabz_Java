package javaOptionalInterface;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Problem 10: Distributed Patient Referral and Specialist Discovery System
 * Problem Statement: Resolve patient needs, prioritize the preferred branch, and find a suitable specialist.
 * Scenario: A hospital network searches nearby branches when its preferred location cannot provide an appointment.
 * Author: Hemang
 */
public class DistributedPatientReferralAndSpecialistDiscoverySystem {

    static class Patient {
        private final String id;
        private final String name;
        private final String specialization;
        private final String preferredBranchId;
        private final int maximumDistance;
        private final String insurance;
        private final String medicalHistorySpecialization;

        Patient(String id, String name, String specialization, String preferredBranchId,
                int maximumDistance, String insurance, String medicalHistorySpecialization) {
            this.id = id;
            this.name = name;
            this.specialization = specialization;
            this.preferredBranchId = preferredBranchId;
            this.maximumDistance = maximumDistance;
            this.insurance = insurance;
            this.medicalHistorySpecialization = medicalHistorySpecialization;
        }

        Optional<String> previousMedicalHistory() {
            // A patient can have no historical record while still stating a specialization.
            return Optional.ofNullable(medicalHistorySpecialization);
        }

        String requiredSpecialization() {
            // Missing history leaves the patient's stated specialization as the fallback.
            return previousMedicalHistory().orElse(specialization);
        }
    }

    static class Specialist {
        private final String id;
        private final String name;
        private final String specialization;
        private final int experience;
        private final BigDecimal fee;
        private final boolean available;
        private final Set<String> insurers;
        private final OptionalInt appointmentSlot;

        Specialist(String id, String name, String specialization, int experience,
                   String fee, boolean available, Set<String> insurers, Integer slot) {
            this.id = id;
            this.name = name;
            this.specialization = specialization;
            this.experience = experience;
            this.fee = new BigDecimal(fee);
            this.available = available;
            this.insurers = insurers;
            // OptionalInt represents an unavailable appointment slot without a sentinel ID.
            this.appointmentSlot = slot == null ? OptionalInt.empty() : OptionalInt.of(slot);
        }
    }

    static class HospitalBranch {
        private final String id;
        private final String name;
        private final int distance;
        private final List<Specialist> specialists;

        HospitalBranch(String id, String name, int distance, List<Specialist> specialists) {
            this.id = id;
            this.name = name;
            this.distance = distance;
            this.specialists = specialists;
        }
    }

    static class PatientNotFoundException extends RuntimeException {
        PatientNotFoundException(String patientId) {
            super("Patient not found: " + patientId);
        }
    }

    static class PatientRepository {
        private final Map<String, Patient> patients = new LinkedHashMap<>();

        void add(Patient patient) {
            if (patients.putIfAbsent(patient.id, patient) != null) {
                throw new IllegalArgumentException("Duplicate patient ID: " + patient.id);
            }
        }

        Optional<Patient> findById(String id) {
            // Missing patient records are represented as Optional.empty().
            return Optional.ofNullable(patients.get(id));
        }

        Patient requirePatient(String id) {
            // Missing patients are exceptional; missing medical history is not.
            return findById(id).orElseThrow(() -> new PatientNotFoundException(id));
        }
    }

    static class SpecialistResolver {
        private final Map<String, HospitalBranch> branches;

        SpecialistResolver(List<HospitalBranch> branchList) {
            // Index branches once so preferred-branch lookups are direct.
            this.branches = branchList.stream()
                    .collect(Collectors.toMap(branch -> branch.id, branch -> branch));
        }

        Optional<Specialist> resolve(Patient patient) {
            Optional<HospitalBranch> preferredBranch =
                    Optional.ofNullable(branches.get(patient.preferredBranchId));
            Optional<Specialist> preferred = preferredBranch
                    .flatMap(branch -> findBestInBranch(branch, patient));

            // Search nearby branches only when the preferred branch has no valid appointment.
            return preferred.map(Optional::of)
                    .orElseGet(() -> branches.values().stream()
                            .filter(branch -> !branch.id.equals(patient.preferredBranchId))
                            .filter(branch -> branch.distance <= patient.maximumDistance)
                            .flatMap(branch -> findBestInBranch(branch, patient)
                                    .map(specialist -> Collections.singletonList(
                                            new ReferralCandidate(branch, specialist)))
                                    .orElseGet(Collections::emptyList).stream())
                            .sorted(Comparator
                                    .comparingInt((ReferralCandidate candidate) -> candidate.branch.distance)
                                    .thenComparing((ReferralCandidate candidate) ->
                                            candidate.specialist.experience, Comparator.reverseOrder())
                                    .thenComparing(candidate -> candidate.specialist.fee))
                            .map(candidate -> candidate.specialist)
                            .findFirst());
        }

        Optional<Specialist> findBestInBranch(HospitalBranch branch, Patient patient) {
            // Reject unavailable, uninsured, or unscheduled specialists before ranking.
            return branch.specialists.stream()
                    .filter(specialist -> specialist.specialization
                            .equalsIgnoreCase(patient.requiredSpecialization()))
                    .filter(specialist -> specialist.available)
                    .filter(specialist -> specialist.insurers.contains(patient.insurance))
                    .filter(specialist -> specialist.appointmentSlot.isPresent())
                    .sorted(Comparator
                            .comparingInt((Specialist specialist) -> specialist.experience).reversed()
                            .thenComparing(specialist -> specialist.fee))
                    .findFirst();
        }

    }

    static class ReferralCandidate {
        private final HospitalBranch branch;
        private final Specialist specialist;

        ReferralCandidate(HospitalBranch branch, Specialist specialist) {
            this.branch = branch;
            this.specialist = specialist;
        }
    }

    static class Referral {
        private final Patient patient;
        private final String status;
        private final Optional<HospitalBranch> branch;
        private final Optional<Specialist> specialist;

        Referral(Patient patient, String status, Optional<HospitalBranch> branch,
                 Optional<Specialist> specialist) {
            this.patient = patient;
            this.status = status;
            this.branch = branch;
            this.specialist = specialist;
        }
    }

    public static void main(String[] args) {
        Set<String> healthPlus = new HashSet<>(Collections.singletonList("HealthPlus"));
        Set<String> careSecure = new HashSet<>(Collections.singletonList("CareSecure"));
        List<HospitalBranch> branches = Arrays.asList(
                new HospitalBranch("B101", "Chennai Central", 5, Arrays.asList(
                        new Specialist("SP101", "Dr. Kumar", "CARDIOLOGY", 15,
                                "1000", true, healthPlus, 101))),
                new HospitalBranch("B102", "Chennai North", 8, Arrays.asList(
                        new Specialist("SP102", "Dr. Meera", "NEUROLOGY", 12,
                                "1500", false, careSecure, null))),
                new HospitalBranch("B103", "Chennai South", 10, Collections.emptyList()),
                new HospitalBranch("B104", "Chennai West", 25, Arrays.asList(
                        new Specialist("SP103", "Dr. Arun", "NEUROLOGY", 18,
                                "1200", true, careSecure, 201),
                        new Specialist("SP104", "Dr. Ravi", "ORTHOPEDICS", 10,
                                "800", true, healthPlus, 301))));

        PatientRepository patients = new PatientRepository();
        patients.add(new Patient("P101", "Rahul", "CARDIOLOGY", "B101", 30,
                "HealthPlus", "CARDIOLOGY"));
        patients.add(new Patient("P102", "Priya", "NEUROLOGY", "B102", 50,
                "CareSecure", null));
        patients.add(new Patient("P103", "Arjun", "ORTHOPEDICS", "B103", 20,
                "HealthPlus", "ORTHOPEDICS"));

        SpecialistResolver resolver = new SpecialistResolver(branches);
        List<Referral> referrals = new ArrayList<>();
        for (String id : Arrays.asList("P101", "P102", "P103")) {
            // One resolver call produces at most one referral for each patient.
            Patient patient = patients.requirePatient(id);
            Optional<Specialist> specialist = resolver.resolve(patient);
            Optional<HospitalBranch> selectedBranch = specialist.flatMap(found ->
                    branches.stream().filter(branch -> branch.specialists.contains(found)).findFirst());
            // Derive referral status from the selected branch instead of issuing multiple referrals.
            String status = specialist.map(found -> selectedBranch
                    .map(branch -> branch.id.equals(patient.preferredBranchId)
                            ? "PREFERRED BRANCH SUCCESS" : "ALTERNATIVE BRANCH SUCCESS")
                    .orElse("MANUAL REVIEW REQUIRED"))
                    .orElse("MANUAL REVIEW REQUIRED");
            referrals.add(new Referral(patient, status, selectedBranch, specialist));

            System.out.println("\nPatient: " + patient.name);
            System.out.println("Required Specialization: " + patient.requiredSpecialization());
            if (specialist.isPresent()) {
                Specialist found = specialist.get();
                System.out.println("Selected Branch: " + selectedBranch.map(branch -> branch.name)
                        .orElse("Not Available"));
                System.out.println("Selected Specialist: " + found.name);
                System.out.println("Experience: " + found.experience + " Years");
                System.out.println("Consultation Fee: " + found.fee.toPlainString());
                System.out.println("Appointment Slot: " + found.appointmentSlot.orElse(-1));
            } else {
                System.out.println("Reason: No suitable specialist found within travel limit.");
            }
            System.out.println("Referral Status: " + status);
        }

        // Collect referral counts and costs from the one-result-per-patient list.
        long preferredCount = referrals.stream()
                .filter(referral -> referral.status.equals("PREFERRED BRANCH SUCCESS")).count();
        long alternativeCount = referrals.stream()
                .filter(referral -> referral.status.equals("ALTERNATIVE BRANCH SUCCESS")).count();
        long manualCount = referrals.stream()
                .filter(referral -> referral.status.equals("MANUAL REVIEW REQUIRED")).count();
        // Java 8 uses list conversion here because Optional.stream() was added later.
        double averageExperience = referrals.stream()
                .flatMap(referral -> referral.specialist.map(Collections::singletonList)
                        .orElseGet(Collections::emptyList).stream())
                .mapToInt(specialist -> specialist.experience).average().orElse(0);
        BigDecimal totalFees = referrals.stream()
                .flatMap(referral -> referral.specialist.map(Collections::singletonList)
                        .orElseGet(Collections::emptyList).stream())
                .map(specialist -> specialist.fee)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        Map<String, Long> branchAllocations = referrals.stream()
                .flatMap(referral -> referral.branch.map(branch -> branch.name)
                        .map(Collections::singletonList).orElseGet(Collections::emptyList).stream())
                .collect(Collectors.groupingBy(name -> name, Collectors.counting()));

        System.out.println("\n========== REFERRAL ANALYTICS ==========");
        System.out.println("Total Patients: " + referrals.size());
        System.out.println("Preferred Branch Referrals: " + preferredCount);
        System.out.println("Alternative Branch Referrals: " + alternativeCount);
        System.out.println("Manual Referrals: " + manualCount);
        System.out.println("Branch-wise Allocation: " + branchAllocations);
        System.out.println("Average Specialist Experience: " + averageExperience + " Years");
        System.out.println("Total Consultation Fees: " + totalFees.toPlainString());
    }
}
