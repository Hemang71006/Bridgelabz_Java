package javaOptionalInterface;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Problem 2: Patient Medical Record Retrieval
 * Problem Statement: Find patient records while distinguishing absent patients, records, and diagnoses.
 * Scenario: A hospital may have a patient profile before a diagnosis has been recorded.
 * Author: Hemang
 */
public class PatientMedicalRecordRetrieval {

    static class MedicalRecord {
        private final String latestDiagnosis;

        MedicalRecord(String latestDiagnosis) {
            this.latestDiagnosis = latestDiagnosis;
        }

        Optional<String> latestDiagnosis() {
            return Optional.ofNullable(latestDiagnosis);
        }
    }

    static class Patient {
        private final String id;
        private final String name;
        private final int age;
        private final MedicalRecord medicalRecord;

        Patient(String id, String name, int age, MedicalRecord medicalRecord) {
            if (id == null || id.trim().isEmpty() || age < 0) {
                throw new IllegalArgumentException("Patient ID and age are invalid.");
            }
            this.id = id;
            this.name = name;
            this.age = age;
            this.medicalRecord = medicalRecord;
        }

        Optional<MedicalRecord> medicalRecord() {
            // A patient profile remains valid even when no medical record is attached.
            return Optional.ofNullable(medicalRecord);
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

        Optional<Patient> findByPatientId(String patientId) {
            // ofNullable returns an empty Optional instead of leaking a null repository result.
            return Optional.ofNullable(patients.get(patientId));
        }

        Patient requirePatient(String patientId) {
            return findByPatientId(patientId)
                    .orElseThrow(() -> new PatientNotFoundException(patientId));
        }
    }

    public static void main(String[] args) {
        PatientRepository repository = new PatientRepository();
        repository.add(new Patient("P101", "Rahul", 25, new MedicalRecord("Diabetes")));
        repository.add(new Patient("P102", "Sneha", 16, new MedicalRecord("Fever")));
        repository.add(new Patient("P103", "Arjun", 45, null));
        repository.add(new Patient("P104", "Kiran", 32, new MedicalRecord("Hypertension")));

        for (String patientId : new String[]{"P101", "P102", "P103", "P105"}) {
            System.out.println("\nPatient ID: " + patientId);
            try {
                // orElseThrow distinguishes an absent patient from absent clinical data.
                Patient patient = repository.requirePatient(patientId);
                System.out.println("Name: " + patient.name);

                // filter keeps adult patients in the diagnosis retrieval flow.
                Optional<Patient> adult = Optional.of(patient).filter(p -> p.age > 18);
                if (!adult.isPresent()) {
                    System.out.println("Status: FILTERED");
                    System.out.println("Reason: Patient is below 18 years.");
                    continue;
                }

                // map reads the record, then flatMap unwraps its optional diagnosis.
                String diagnosis = adult.map(Patient::medicalRecord)
                        .orElse(Optional.empty())
                        .flatMap(MedicalRecord::latestDiagnosis)
                        .orElse("Diagnosis not available");
                // A missing diagnosis is a normal absent value, not a missing patient.
                System.out.println("Diagnosis: " + diagnosis);
                // The displayed status reflects whether clinical data was actually found.
                System.out.println("Status: " + (diagnosis.equals("Diagnosis not available")
                        ? "PATIENT FOUND" : "RECORD FOUND"));
            } catch (PatientNotFoundException exception) {
                System.out.println("Status: ERROR");
                System.out.println("Reason: " + exception.getMessage());
            }
        }
    }
}
