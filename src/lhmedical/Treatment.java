package lhmedical;

import java.time.LocalDate;

/**
 * Represents one course of treatment for a patient.
 */
public class Treatment {
    public enum Status {
        ACTIVE, COMPLETED, CANCELLED
    }

    private final int treatmentId;
    private final Patient patient;
    private final Practitioner practitioner;
    private final double estimatedCost;
    private final LocalDate startDate;
    private Status status;
    private LocalDate completionDate;

    public Treatment(int treatmentId, Patient patient,
                     Practitioner practitioner, double estimatedCost,
                     LocalDate startDate) {
        if (treatmentId <= 0) {
            throw new IllegalArgumentException("Treatment ID must be greater than zero.");
        }
        if (patient == null || practitioner == null) {
            throw new IllegalArgumentException("A patient and practitioner are required.");
        }
        if (Double.isNaN(estimatedCost) || Double.isInfinite(estimatedCost)
                || estimatedCost < 0) {
            throw new IllegalArgumentException("Treatment cost cannot be negative.");
        }
        if (startDate == null) {
            throw new IllegalArgumentException("A treatment start date is required.");
        }

        this.treatmentId = treatmentId;
        this.patient = patient;
        this.practitioner = practitioner;
        this.estimatedCost = estimatedCost;
        this.startDate = startDate;
        this.status = Status.ACTIVE;
        this.completionDate = null;
    }

    public int getTreatmentId() {
        return treatmentId;
    }

    public Patient getPatient() {
        return patient;
    }

    public Practitioner getPractitioner() {
        return practitioner;
    }

    public double getEstimatedCost() {
        return estimatedCost;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public Status getStatus() {
        return status;
    }

    public LocalDate getCompletionDate() {
        return completionDate;
    }

    public void complete(LocalDate date) {
        if (status != Status.ACTIVE) {
            throw new IllegalStateException("Only an active treatment can be completed.");
        }
        if (date == null || date.isBefore(startDate)) {
            throw new IllegalArgumentException(
                    "Completion date must be on or after the start date.");
        }

        status = Status.COMPLETED;
        completionDate = date;
    }

    public void cancel() {
        if (status == Status.COMPLETED) {
            throw new IllegalStateException("A completed treatment cannot be cancelled.");
        }
        status = Status.CANCELLED;
    }

    @Override
    public String toString() {
        String completed = (completionDate == null)
                ? "Not completed" : completionDate.toString();

        return "Treatment ID: " + treatmentId
                + "\nPatient: " + patient.getName()
                + "\nPractitioner: " + practitioner.getName()
                + "\nEstimated cost: " + String.format("%.2f", estimatedCost)
                + "\nStart date: " + startDate
                + "\nStatus: " + status
                + "\nCompletion date: " + completed;
    }
}
