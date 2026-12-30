package lhmedical;

/**
 * Stores the basic details of one hospital patient.
 */
public class Patient {
    private final int patientId;
    private final String name;
    private final int age;
    private final String medicalHistory;

    public Patient(int patientId, String name, int age, String medicalHistory) {
        if (patientId <= 0) {
            throw new IllegalArgumentException("Patient ID must be greater than zero.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Patient name is required.");
        }
        if (age < 0 || age > 130) {
            throw new IllegalArgumentException("Age must be between 0 and 130.");
        }
        if (medicalHistory == null) {
            throw new IllegalArgumentException("Medical history cannot be null.");
        }

        this.patientId = patientId;
        this.name = name.trim();
        this.age = age;
        this.medicalHistory = medicalHistory.trim();
    }

    public int getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getMedicalHistory() {
        return medicalHistory;
    }

    @Override
    public String toString() {
        return "Patient ID: " + patientId
                + "\nName: " + name
                + "\nAge: " + age
                + "\nMedical history: " + medicalHistory;
    }
}
