package lhmedical;

/**
 * Stores the details of a practitioner working at the hospital.
 */
public class Practitioner {
    private final int practitionerId;
    private final String name;
    private final String speciality;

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
    }

    public int getPractitionerId() {
        return practitionerId;
    }

    public String getName() {
        return name;
    }

    public String getSpeciality() {
        return speciality;
    }

    @Override
    public String toString() {
        return "Practitioner ID: " + practitionerId
                + "\nName: " + name
                + "\nSpeciality: " + speciality;
    }
}
