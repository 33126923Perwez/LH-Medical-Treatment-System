package lhmedical;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/** Console application for the LHM Start Treatment Course use case. */
public class Main {
    private static final TreatmentManager manager = new TreatmentManager();

    public static void main(String[] args) {
        loadSampleData();
        Scanner input = new Scanner(System.in);
        boolean running = true;
        System.out.println("Welcome to LH Medical - Start Treatment Course");
        while (running) {
            showMenu();
            System.out.print("Enter your choice: ");
            String choice = input.nextLine().trim();
            try {
                switch (choice) {
                    case "1": registerPatient(input); break;
                    case "2": viewPatients(); break;
                    case "3": registerPractitioner(input); break;
                    case "4": startTreatmentCourse(input); break;
                    case "5": viewTreatmentCourses(); break;
                    case "6": completeTreatmentCourse(input); break;
                    case "7": cancelTreatmentCourse(input); break;
                    case "0": running = false; System.out.println("Thank you for using LH Medical."); break;
                    default: System.out.println("Please enter a menu number from 0 to 7.");
                }
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid number.");
            } catch (DateTimeParseException ex) {
                System.out.println("Please enter the date in YYYY-MM-DD format.");
            } catch (IllegalArgumentException | IllegalStateException ex) {
                System.out.println("The request could not be completed: " + ex.getMessage());
            }
            System.out.println();
        }
        input.close();
    }

    private static void showMenu() {
        System.out.println("============================================");
        System.out.println("       LH MEDICAL - TREATMENT COURSES");
        System.out.println("============================================");
        System.out.println("1. Register patient");
        System.out.println("2. View patients and medical history");
        System.out.println("3. Register contact practitioner");
        System.out.println("4. Start treatment course");
        System.out.println("5. View treatment courses");
        System.out.println("6. Complete treatment course");
        System.out.println("7. Cancel treatment course");
        System.out.println("0. Exit");
        System.out.println("============================================");
    }

    private static void registerPatient(Scanner input) {
        System.out.print("Patient ID: "); int id = Integer.parseInt(input.nextLine());
        System.out.print("Patient name: "); String name = input.nextLine();
        System.out.print("Age: "); int age = Integer.parseInt(input.nextLine());
        System.out.print("Medical history and allergies: "); String history = input.nextLine();
        manager.registerPatient(new Patient(id, name, age, history));
        System.out.println("Patient registered successfully.");
    }

    private static void viewPatients() {
        System.out.println("--- PATIENT RECORDS ---");
        if (manager.getPatients().isEmpty()) { System.out.println("No patient records."); return; }
        for (Patient p : manager.getPatients()) { System.out.println(p); System.out.println("------------------------"); }
    }

    private static void registerPractitioner(Scanner input) {
        System.out.print("Practitioner ID: "); int id = Integer.parseInt(input.nextLine());
        System.out.print("Practitioner name: "); String name = input.nextLine();
        System.out.print("Speciality: "); String speciality = input.nextLine();
        manager.addPractitioner(new Practitioner(id, name, speciality));
        System.out.println("Contact practitioner registered and marked available.");
    }

    private static void startTreatmentCourse(Scanner input) {
        System.out.print("New treatment course ID: "); int treatmentId = Integer.parseInt(input.nextLine());
        System.out.print("Patient ID: "); int patientId = Integer.parseInt(input.nextLine());
        Patient patient = manager.findPatient(patientId);
        if (patient == null) { System.out.println("Patient ID was not found."); return; }
        System.out.println("Patient identity and details for checking:");
        System.out.println(patient);
        System.out.print("Has the patient's identity been verified? (yes/no): ");
        boolean verified = input.nextLine().trim().equalsIgnoreCase("yes");
        if (!verified) { System.out.println("Course not started because identity was not verified."); return; }
        System.out.print("Contact practitioner ID: "); int practitionerId = Integer.parseInt(input.nextLine());
        Practitioner practitioner = manager.findPractitioner(practitionerId);
        if (practitioner == null) { System.out.println("Practitioner ID was not found."); return; }
        System.out.println("Allocated practitioner: " + practitioner.getName() + " (" + practitioner.getSpeciality() + ")");
        System.out.print("Estimated treatment cost: "); double cost = Double.parseDouble(input.nextLine());
        System.out.print("Agreed treatment duration in days: "); int duration = Integer.parseInt(input.nextLine());
        System.out.println("Estimated cost: " + String.format("%.2f", cost));
        System.out.print("Has the patient agreed to this estimate? (yes/no): ");
        boolean accepted = input.nextLine().trim().equalsIgnoreCase("yes");
        if (!accepted) { System.out.println("Course not started because the estimate was not accepted."); return; }
        System.out.print("Treatment start date (YYYY-MM-DD): "); LocalDate date = LocalDate.parse(input.nextLine());
        Treatment t = manager.startTreatmentCourse(treatmentId, patientId, practitionerId,
                cost, duration, date, verified, accepted);
        System.out.println("Treatment course started successfully.");
        System.out.println(t);
    }

    private static void viewTreatmentCourses() {
        System.out.println("--- TREATMENT COURSES ---");
        if (manager.getTreatments().isEmpty()) { System.out.println("No treatment courses."); return; }
        for (Treatment t : manager.getTreatments()) { System.out.println(t); System.out.println("------------------------"); }
    }

    private static void completeTreatmentCourse(Scanner input) {
        System.out.print("Treatment course ID: "); int id = Integer.parseInt(input.nextLine());
        Treatment t = manager.findTreatment(id);
        if (t == null) { System.out.println("Treatment course was not found."); return; }
        System.out.print("Final treatment cost: "); double finalCost = Double.parseDouble(input.nextLine());
        System.out.print("Completion date (YYYY-MM-DD): "); LocalDate date = LocalDate.parse(input.nextLine());
        t.complete(finalCost, date);
        System.out.println("Treatment course completed and final cost recorded.");
    }

    private static void cancelTreatmentCourse(Scanner input) {
        System.out.print("Treatment course ID: "); int id = Integer.parseInt(input.nextLine());
        Treatment t = manager.findTreatment(id);
        if (t == null) { System.out.println("Treatment course was not found."); return; }
        t.cancel();
        System.out.println("Treatment course cancelled.");
    }

    private static void loadSampleData() {
        manager.registerPatient(new Patient(1001, "John Smith", 35, "Fictional sample history: no known allergies"));
        manager.addPractitioner(new Practitioner(2001, "Dr David Brown", "General Medicine"));
        manager.startTreatmentCourse(3001, 1001, 2001, 500.00, 14,
                LocalDate.of(2026, 12, 22), true, true);
    }
}
