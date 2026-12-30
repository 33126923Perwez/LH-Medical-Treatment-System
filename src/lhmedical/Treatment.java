package lhmedical;

import java.time.LocalDate;

/** Represents a treatment course started for a patient by a contact practitioner. */
public class Treatment {
    public enum Status { ACTIVE, COMPLETED, CANCELLED }

    private final int treatmentId;
    private final Patient patient;
    private final Practitioner contactPractitioner;
    private final double agreedEstimatedCost;
    private final int durationDays;
    private final LocalDate startDate;
    private Status status;
    private Double finalCost;
    private LocalDate completionDate;

    public Treatment(int treatmentId, Patient patient, Practitioner contactPractitioner,
                     double agreedEstimatedCost, int durationDays, LocalDate startDate) {
        if (treatmentId <= 0) {
            throw new IllegalArgumentException("Treatment ID must be greater than zero.");
        }
        if (patient == null || contactPractitioner == null) {
            throw new IllegalArgumentException("A patient and contact practitioner are required.");
        }
        if (!contactPractitioner.isAvailable()) {
            throw new IllegalArgumentException("The selected practitioner is not available.");
        }
        if (Double.isNaN(agreedEstimatedCost) || Double.isInfinite(agreedEstimatedCost)
                || agreedEstimatedCost < 0) {
            throw new IllegalArgumentException("Estimated cost cannot be negative.");
        }
        if (durationDays <= 0) {
            throw new IllegalArgumentException("Treatment duration must be greater than zero days.");
        }
        if (startDate == null) {
            throw new IllegalArgumentException("A treatment start date is required.");
        }
        this.treatmentId = treatmentId;
        this.patient = patient;
        this.contactPractitioner = contactPractitioner;
        this.agreedEstimatedCost = agreedEstimatedCost;
        this.durationDays = durationDays;
        this.startDate = startDate;
        this.status = Status.ACTIVE;
    }

    public int getTreatmentId() { return treatmentId; }
    public Patient getPatient() { return patient; }
    public Practitioner getContactPractitioner() { return contactPractitioner; }
    public double getAgreedEstimatedCost() { return agreedEstimatedCost; }
    public int getDurationDays() { return durationDays; }
    public LocalDate getStartDate() { return startDate; }
    public Status getStatus() { return status; }
    public Double getFinalCost() { return finalCost; }
    public LocalDate getCompletionDate() { return completionDate; }

    public void complete(double finalCost, LocalDate date) {
        if (status != Status.ACTIVE) {
            throw new IllegalStateException("Only an active treatment course can be completed.");
        }
        if (Double.isNaN(finalCost) || Double.isInfinite(finalCost) || finalCost < 0) {
            throw new IllegalArgumentException("Final cost cannot be negative.");
        }
        if (date == null || date.isBefore(startDate)) {
            throw new IllegalArgumentException("Completion date must be on or after the start date.");
        }
        this.finalCost = finalCost;
        this.completionDate = date;
        this.status = Status.COMPLETED;
        contactPractitioner.setAvailable(true);
    }

    public void cancel() {
        if (status != Status.ACTIVE) {
            throw new IllegalStateException("Only an active treatment course can be cancelled.");
        }
        status = Status.CANCELLED;
        contactPractitioner.setAvailable(true);
    }

    @Override
    public String toString() {
        return "Treatment course ID: " + treatmentId
                + "\nPatient: " + patient.getName()
                + "\nContact practitioner: " + contactPractitioner.getName()
                + "\nAgreed estimated cost: " + String.format("%.2f", agreedEstimatedCost)
                + "\nAgreed duration: " + durationDays + " days"
                + "\nStart date: " + startDate
                + "\nStatus: " + status
                + "\nFinal cost: " + (finalCost == null ? "Not recorded" : String.format("%.2f", finalCost))
                + "\nCompletion date: " + (completionDate == null ? "Not completed" : completionDate);
    }
}
