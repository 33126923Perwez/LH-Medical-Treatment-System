package lhmedical;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Coordinates patient registration, practitioner allocation and treatment-course records. */
public class TreatmentManager {
    private final List<Patient> patients = new ArrayList<Patient>();
    private final List<Practitioner> practitioners = new ArrayList<Practitioner>();
    private final List<Treatment> treatments = new ArrayList<Treatment>();

    public void registerPatient(Patient patient) {
        if (patient == null) throw new IllegalArgumentException("Patient cannot be empty.");
        if (findPatient(patient.getPatientId()) != null) {
            throw new IllegalArgumentException("That patient ID is already registered.");
        }
        patients.add(patient);
    }

    public void addPractitioner(Practitioner practitioner) {
        if (practitioner == null) throw new IllegalArgumentException("Practitioner cannot be empty.");
        if (findPractitioner(practitioner.getPractitionerId()) != null) {
            throw new IllegalArgumentException("That practitioner ID is already registered.");
        }
        practitioners.add(practitioner);
    }

    public Treatment startTreatmentCourse(int treatmentId, int patientId, int practitionerId,
                                           double estimatedCost, int durationDays,
                                           LocalDate startDate, boolean identityVerified,
                                           boolean patientAcceptedEstimate) {
        if (treatmentId <= 0) throw new IllegalArgumentException("Treatment ID must be greater than zero.");
        if (findTreatment(treatmentId) != null) {
            throw new IllegalArgumentException("That treatment ID is already in use.");
        }
        if (!identityVerified) {
            throw new IllegalArgumentException("Patient identity must be verified before starting treatment.");
        }
        if (!patientAcceptedEstimate) {
            throw new IllegalArgumentException("The patient must agree to the estimated cost before treatment starts.");
        }
        Patient patient = findPatient(patientId);
        Practitioner practitioner = findPractitioner(practitionerId);
        if (patient == null) throw new IllegalArgumentException("Patient ID was not found.");
        if (practitioner == null) throw new IllegalArgumentException("Practitioner ID was not found.");
        if (!practitioner.isAvailable()) throw new IllegalArgumentException("The selected practitioner is not available.");

        Treatment treatment = new Treatment(treatmentId, patient, practitioner,
                estimatedCost, durationDays, startDate);
        treatments.add(treatment);
        practitioner.setAvailable(false);
        return treatment;
    }

    public Patient findPatient(int id) {
        for (Patient p : patients) if (p.getPatientId() == id) return p;
        return null;
    }

    public Practitioner findPractitioner(int id) {
        for (Practitioner p : practitioners) if (p.getPractitionerId() == id) return p;
        return null;
    }

    public Treatment findTreatment(int id) {
        for (Treatment t : treatments) if (t.getTreatmentId() == id) return t;
        return null;
    }

    public List<Patient> getPatients() { return Collections.unmodifiableList(patients); }
    public List<Practitioner> getPractitioners() { return Collections.unmodifiableList(practitioners); }
    public List<Treatment> getTreatments() { return Collections.unmodifiableList(treatments); }
}
