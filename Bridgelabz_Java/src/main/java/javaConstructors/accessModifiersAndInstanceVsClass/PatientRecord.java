package javaConstructors.accessModifiersAndInstanceVsClass;

/**
 * Problem 5 (Access Modifiers)
 * Protect patient information while allowing a subclass
 * to display inherited public and protected details.
 *
 * Author : Hemang
 * Date : 29-09-2026
 */
public class PatientRecord {

    public int recordNumber;
    protected String patientName;
    private String diagnosis;

    PatientRecord(int recordNumber, String patientName, String diagnosis) {
        this.recordNumber = recordNumber;
        this.patientName = patientName;
        this.diagnosis = diagnosis;
    }

    // Keep private medical information accessible through public methods.
    public String getDiagnosis() {
        return diagnosis;
    }

    public void updateDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public static void main(String[] args) {
        // A subclass can use public and protected members from its parent.
        InpatientRecord record =
                new InpatientRecord(301, "Maya", "Seasonal allergy");
        record.displayPatientDetails();

        // Update the private field through its public method.
        record.updateDiagnosis("Recovering from seasonal allergy");
        System.out.println("Updated diagnosis: " + record.getDiagnosis());
    }
}

class InpatientRecord extends PatientRecord {

    InpatientRecord(int recordNumber, String patientName, String diagnosis) {
        super(recordNumber, patientName, diagnosis);
    }

    void displayPatientDetails() {
        System.out.println("Record Number: " + recordNumber);
        System.out.println("Patient Name: " + patientName);
        System.out.println("Diagnosis: " + getDiagnosis());
    }
}
