package lhmedical;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * Console menu for the LH Medical Treatment Management System.
 */
public class Main {
    private static final TreatmentManager manager = new TreatmentManager();

    public static void main(String[] args) {
        loadSampleData();

        Scanner input = new Scanner(System.in);
        boolean running = true;

        System.out.println("Welcome to LH Medical.");

        while (running) {
            showMenu();
            System.out.print("Enter your choice: ");
            String choice = input.nextLine().trim();

            try {
                switch (choice) {
                    case "1":
                        registerPatient(input);
                        break;
                    case "2":
                        viewPatients();
                        break;
                    case "3":
                        registerPractitioner(input);
                        break;
                    case "4":
                        createTreatment(input);
                        break;
                    case "5":
                        viewTreatments();
                        break;
                    case "6":
                        completeTreatment(input);
                        break;
                    case "7":
                        cancelTreatment(input);
                        break;
                    case "0":
                        running = false;
                        System.out.println("Thank you for using LH Medical.");
                        break;
                    default:
                        System.out.println("Please enter a menu number from 0 to 7.");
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
        System.out.println("========================================");
        System.out.println("       LH MEDICAL MANAGEMENT");
        System.out.println("========================================");
        System.out.println("1. Register patient");
        System.out.println("2. View patients");
        System.out.println("3. Register practitioner");
        System.out.println("4. Create treatment");
        System.out.println("5. View treatments");
        System.out.println("6. Complete treatment");
        System.out.println("7. Cancel treatment");
        System.out.println("0. Exit");
        System.out.println("========================================");
    }

    private static void registerPatient(Scanner input) {
        System.out.print("Patient ID: ");
        int id = Integer.parseInt(input.nextLine());
        System.out.print("Patient name: ");
        String name = input.nextLine();
        System.out.print("Age: ");
        int age = Integer.parseInt(input.nextLine());
        System.out.print("Medical history: ");
        String history = input.nextLine();

        manager.registerPatient(new Patient(id, name, age, history));
        System.out.println("Patient registered successfully.");
    }

    private static void viewPatients() {
        System.out.println("--- PATIENT RECORDS ---");
        if (manager.getPatients().isEmpty()) {
            System.out.println("There are no patient records.");
            return;
        }
        for (Patient patient : manager.getPatients()) {
            System.out.println(patient);
            System.out.println("------------------------");
        }
    }

    private static void registerPractitioner(Scanner input) {
        System.out.print("Practitioner ID: ");
        int id = Integer.parseInt(input.nextLine());
        System.out.print("Practitioner name: ");
        String name = input.nextLine();
        System.out.print("Speciality: ");
        String speciality = input.nextLine();

        manager.addPractitioner(new Practitioner(id, name, speciality));
        System.out.println("Practitioner registered successfully.");
    }

    private static void createTreatment(Scanner input) {
        System.out.print("Treatment ID: ");
        int treatmentId = Integer.parseInt(input.nextLine());
        System.out.print("Patient ID: ");
        int patientId = Integer.parseInt(input.nextLine());
        System.out.print("Practitioner ID: ");
        int practitionerId = Integer.parseInt(input.nextLine());
        System.out.print("Estimated cost: ");
        double cost = Double.parseDouble(input.nextLine());
        System.out.print("Start date (YYYY-MM-DD): ");
        LocalDate startDate = LocalDate.parse(input.nextLine());

        Treatment treatment = manager.createTreatment(
                treatmentId, patientId, practitionerId, cost, startDate);
        System.out.println("Treatment created successfully.");
        System.out.println(treatment);
    }

    private static void viewTreatments() {
        System.out.println("--- TREATMENT RECORDS ---");
        if (manager.getTreatments().isEmpty()) {
            System.out.println("There are no treatment records.");
            return;
        }
        for (Treatment treatment : manager.getTreatments()) {
            System.out.println(treatment);
            System.out.println("------------------------");
        }
    }

    private static void completeTreatment(Scanner input) {
        System.out.print("Treatment ID: ");
        int id = Integer.parseInt(input.nextLine());
        Treatment treatment = manager.findTreatment(id);

        if (treatment == null) {
            System.out.println("Treatment ID was not found.");
            return;
        }

        System.out.print("Completion date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(input.nextLine());
        treatment.complete(date);
        System.out.println("Treatment completed successfully.");
    }

    private static void cancelTreatment(Scanner input) {
        System.out.print("Treatment ID: ");
        int id = Integer.parseInt(input.nextLine());
        Treatment treatment = manager.findTreatment(id);

        if (treatment == null) {
            System.out.println("Treatment ID was not found.");
            return;
        }

        treatment.cancel();
        System.out.println("Treatment cancelled successfully.");
    }

    private static void loadSampleData() {
        manager.registerPatient(
                new Patient(1001, "John Smith", 35, "No known allergies"));
        manager.addPractitioner(
                new Practitioner(2001, "Dr David Brown", "General Medicine"));
        manager.createTreatment(
                3001, 1001, 2001, 500.00, LocalDate.of(2026, 12, 22));
    }
}
