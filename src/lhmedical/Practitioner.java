package lhmedical;

/** Represents a contact practitioner who can be allocated to a treatment course. */
public class Practitioner {
    private final int practitionerId;
    private final String name;
    private final String speciality;
    private boolean available;

    public Practitioner(int practitionerId, String name, String speciality) {
        if (practitionerId <= 0) {
            throw new IllegalArgumentException("Practitioner ID must be greater than zero.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Practitioner name is required.");
        }
        if (speciality == null || speciality.trim().isEmpty()) {
            throw new IllegalArgumentException("Practitioner speciality is required.");
        }
        this.practitionerId = practitionerId;
        this.name = name.trim();
        this.speciality = speciality.trim();
        this.available = true;
    }

    public int getPractitionerId() { return practitionerId; }
    public String getName() { return name; }
    public String getSpeciality() { return speciality; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return "Practitioner ID: " + practitionerId + "\nName: " + name
                + "\nSpeciality: " + speciality
                + "\nAvailable: " + (available ? "Yes" : "No");
    }
}
