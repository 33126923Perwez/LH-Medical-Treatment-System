package lhmedical;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Handles registration, searching and treatment records.
 */
public class TreatmentManager {
    private final List<Patient> patients = new ArrayList<Patient>();
    private final List<Practitioner> practitioners = new ArrayList<Practitioner>();
    private final List<Treatment> treatments = new ArrayList<Treatment>();

    public void registerPatient(Patient patient) {
        if (patient == null) {
            throw new IllegalArgumentException("Patient cannot be empty.");
        }
        if (findPatient(patient.getPatientId()) != null) {
            throw new IllegalArgumentException("That patient ID is already registered.");
        }
        patients.add(patient);
    }

    public void addPractitioner(Practitioner practitioner) {
        if (practitioner == null) {
            throw new IllegalArgumentException("Practitioner cannot be empty.");
        }
        if (findPractitioner(practitioner.getPractitionerId()) != null) {
            throw new IllegalArgumentException("That practitioner ID is already registered.");
        }
        practitioners.add(practitioner);
    }

    public Treatment createTreatment(int treatmentId, int patientId,
                                     int practitionerId, double cost,
                                     LocalDate startDate) {
        if (findTreatment(treatmentId) != null) {
            throw new IllegalArgumentException("That treatment ID is already in use.");
        }

        Patient patient = findPatient(patientId);
        Practitioner practitioner = findPractitioner(practitionerId);

        if (patient == null) {
            throw new IllegalArgumentException("Patient ID was not found.");
        }
        if (practitioner == null) {
            throw new IllegalArgumentException("Practitioner ID was not found.");
        }

        Treatment treatment = new Treatment(
                treatmentId, patient, practitioner, cost, startDate);
        treatments.add(treatment);
        return treatment;
    }

    public Patient findPatient(int id) {
        for (Patient patient : patients) {
            if (patient.getPatientId() == id) {
                return patient;
            }
        }
        return null;
    }

    public Practitioner findPractitioner(int id) {
        for (Practitioner practitioner : practitioners) {
            if (practitioner.getPractitionerId() == id) {
                return practitioner;
            }
        }
        return null;
    }

    public Treatment findTreatment(int id) {
        for (Treatment treatment : treatments) {
            if (treatment.getTreatmentId() == id) {
                return treatment;
            }
        }
        return null;
    }

    public List<Patient> getPatients() {
        return Collections.unmodifiableList(patients);
    }

    public List<Practitioner> getPractitioners() {
        return Collections.unmodifiableList(practitioners);
    }

    public List<Treatment> getTreatments() {
        return Collections.unmodifiableList(treatments);
    }
}
