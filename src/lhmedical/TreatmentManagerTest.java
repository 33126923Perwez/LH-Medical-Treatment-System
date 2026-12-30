package lhmedical;

import java.time.LocalDate;

/**
 * Simple test runner. Run this file separately from Main.
 */
public class TreatmentManagerTest {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        runTest("Valid patient registration", TreatmentManagerTest::validPatient);
        runTest("Reject negative patient age", TreatmentManagerTest::negativeAge);
        runTest("Reject duplicate patient ID", TreatmentManagerTest::duplicatePatient);
        runTest("Create treatment with valid records", TreatmentManagerTest::createTreatment);
        runTest("Reject negative treatment cost", TreatmentManagerTest::negativeCost);
        runTest("Complete an active treatment", TreatmentManagerTest::completeTreatment);
        runTest("Reject completion date before start", TreatmentManagerTest::invalidCompletionDate);

        System.out.println("----------------------------------------");
        System.out.println("Tests passed: " + passed);
        System.out.println("Tests failed: " + failed);
    }

    private static void runTest(String name, Runnable test) {
        try {
            test.run();
            passed++;
            System.out.println("PASS: " + name);
        } catch (Throwable ex) {
            failed++;
            System.out.println("FAIL: " + name + " - " + ex.getMessage());
        }
    }

    private static void validPatient() {
        TreatmentManager manager = new TreatmentManager();
        manager.registerPatient(new Patient(1, "Aisha Khan", 29, "No known allergies"));
        if (manager.findPatient(1) == null) {
            throw new AssertionError("Patient was not saved.");
        }
    }

    private static void negativeAge() {
        try {
            new Patient(2, "Test Patient", -1, "None");
            throw new AssertionError("Negative age was accepted.");
        } catch (IllegalArgumentException expected) {
            // Expected result.
        }
    }

    private static void duplicatePatient() {
        TreatmentManager manager = new TreatmentManager();
        manager.registerPatient(new Patient(3, "First Patient", 30, "None"));
        try {
            manager.registerPatient(new Patient(3, "Second Patient", 31, "None"));
            throw new AssertionError("Duplicate patient ID was accepted.");
        } catch (IllegalArgumentException expected) {
            // Expected result.
        }
    }

    private static void createTreatment() {
        TreatmentManager manager = new TreatmentManager();
        manager.registerPatient(new Patient(4, "John Smith", 35, "None"));
        manager.addPractitioner(new Practitioner(5, "Dr Brown", "General Medicine"));
        Treatment treatment = manager.createTreatment(
                6, 4, 5, 500.00, LocalDate.of(2026, 12, 22));
        if (treatment.getStatus() != Treatment.Status.ACTIVE) {
            throw new AssertionError("New treatment should be active.");
        }
    }

    private static void negativeCost() {
        Patient patient = new Patient(7, "Test Patient", 40, "None");
        Practitioner doctor = new Practitioner(8, "Dr Lee", "Surgery");
        try {
            new Treatment(9, patient, doctor, -50.00, LocalDate.of(2026, 12, 22));
            throw new AssertionError("Negative cost was accepted.");
        } catch (IllegalArgumentException expected) {
            // Expected result.
        }
    }

    private static void completeTreatment() {
        Patient patient = new Patient(10, "Test Patient", 40, "None");
        Practitioner doctor = new Practitioner(11, "Dr Lee", "Surgery");
        Treatment treatment = new Treatment(
                12, patient, doctor, 100.00, LocalDate.of(2026, 12, 1));
        treatment.complete(LocalDate.of(2026, 12, 5));
        if (treatment.getStatus() != Treatment.Status.COMPLETED) {
            throw new AssertionError("Treatment status did not change.");
        }
    }

    private static void invalidCompletionDate() {
        Patient patient = new Patient(13, "Test Patient", 40, "None");
        Practitioner doctor = new Practitioner(14, "Dr Lee", "Surgery");
        Treatment treatment = new Treatment(
                15, patient, doctor, 100.00, LocalDate.of(2026, 12, 10));
        try {
            treatment.complete(LocalDate.of(2026, 12, 9));
            throw new AssertionError("Invalid completion date was accepted.");
        } catch (IllegalArgumentException expected) {
            // Expected result.
        }
    }
}
