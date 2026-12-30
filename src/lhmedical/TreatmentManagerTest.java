package lhmedical;

import java.time.LocalDate;

/** Simple repeatable test runner for the treatment-course business rules. */
public class TreatmentManagerTest {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        runTest("Register a valid patient", TreatmentManagerTest::validPatient);
        runTest("Reject negative patient age", TreatmentManagerTest::negativeAge);
        runTest("Reject duplicate patient ID", TreatmentManagerTest::duplicatePatient);
        runTest("Start a course after identity check and cost agreement", TreatmentManagerTest::startCourse);
        runTest("Reject an unverified patient", TreatmentManagerTest::unverifiedPatient);
        runTest("Reject a patient who has not accepted the estimate", TreatmentManagerTest::notAccepted);
        runTest("Reject negative estimated cost", TreatmentManagerTest::negativeCost);
        runTest("Reject zero treatment duration", TreatmentManagerTest::zeroDuration);
        runTest("Reject unavailable contact practitioner", TreatmentManagerTest::unavailablePractitioner);
        runTest("Record final cost and complete an active course", TreatmentManagerTest::completeCourse);
        runTest("Reject completion date before start date", TreatmentManagerTest::invalidCompletionDate);
        runTest("Reject cancellation after completion", TreatmentManagerTest::cancelCompleted);
        runTest("Release practitioner when course is completed", TreatmentManagerTest::releasePractitionerOnCompletion);
        runTest("Release practitioner when active course is cancelled", TreatmentManagerTest::releasePractitionerOnCancellation);
        System.out.println("----------------------------------------");
        System.out.println("Tests passed: " + passed);
        System.out.println("Tests failed: " + failed);
    }

    private static void runTest(String name, Runnable test) {
        try { test.run(); passed++; System.out.println("PASS: " + name); }
        catch (Throwable ex) { failed++; System.out.println("FAIL: " + name + " - " + ex.getMessage()); }
    }

    private static TreatmentManager managerWithRecords() {
        TreatmentManager m = new TreatmentManager();
        m.registerPatient(new Patient(1, "Aisha Khan", 29, "Fictional history: no known allergies"));
        m.addPractitioner(new Practitioner(2, "Dr Lee", "General Medicine"));
        return m;
    }

    private static void validPatient() {
        TreatmentManager m = new TreatmentManager();
        m.registerPatient(new Patient(1, "Aisha Khan", 29, "None"));
        if (m.findPatient(1) == null) throw new AssertionError("Patient was not stored.");
    }

    private static void negativeAge() {
        try { new Patient(1, "Test Patient", -1, "None"); throw new AssertionError("Negative age accepted."); }
        catch (IllegalArgumentException expected) { }
    }

    private static void duplicatePatient() {
        TreatmentManager m = managerWithRecords();
        try { m.registerPatient(new Patient(1, "Second Patient", 30, "None")); throw new AssertionError("Duplicate accepted."); }
        catch (IllegalArgumentException expected) { }
    }

    private static void startCourse() {
        Treatment t = managerWithRecords().startTreatmentCourse(3, 1, 2, 650.00, 14,
                LocalDate.of(2026, 12, 22), true, true);
        if (t.getStatus() != Treatment.Status.ACTIVE || t.getDurationDays() != 14
                || t.getContactPractitioner().getPractitionerId() != 2) {
            throw new AssertionError("Course details were not recorded correctly.");
        }
    }

    private static void unverifiedPatient() {
        try { managerWithRecords().startTreatmentCourse(3, 1, 2, 100, 5,
                LocalDate.now(), false, true); throw new AssertionError("Unverified identity accepted."); }
        catch (IllegalArgumentException expected) { }
    }

    private static void notAccepted() {
        try { managerWithRecords().startTreatmentCourse(3, 1, 2, 100, 5,
                LocalDate.now(), true, false); throw new AssertionError("Unaccepted estimate accepted."); }
        catch (IllegalArgumentException expected) { }
    }

    private static void negativeCost() {
        try { managerWithRecords().startTreatmentCourse(3, 1, 2, -1, 5,
                LocalDate.now(), true, true); throw new AssertionError("Negative cost accepted."); }
        catch (IllegalArgumentException expected) { }
    }

    private static void zeroDuration() {
        try { managerWithRecords().startTreatmentCourse(3, 1, 2, 100, 0,
                LocalDate.now(), true, true); throw new AssertionError("Zero duration accepted."); }
        catch (IllegalArgumentException expected) { }
    }

    private static void unavailablePractitioner() {
        TreatmentManager m = managerWithRecords();
        m.findPractitioner(2).setAvailable(false);
        try { m.startTreatmentCourse(3, 1, 2, 100, 5,
                LocalDate.now(), true, true); throw new AssertionError("Unavailable practitioner allocated."); }
        catch (IllegalArgumentException expected) { }
    }

    private static void completeCourse() {
        Treatment t = managerWithRecords().startTreatmentCourse(3, 1, 2, 100, 5,
                LocalDate.of(2026, 12, 1), true, true);
        t.complete(120.00, LocalDate.of(2026, 12, 5));
        if (t.getStatus() != Treatment.Status.COMPLETED || t.getFinalCost() != 120.00) {
            throw new AssertionError("Final details were not recorded.");
        }
    }

    private static void invalidCompletionDate() {
        Treatment t = managerWithRecords().startTreatmentCourse(3, 1, 2, 100, 5,
                LocalDate.of(2026, 12, 10), true, true);
        try { t.complete(100, LocalDate.of(2026, 12, 9)); throw new AssertionError("Invalid date accepted."); }
        catch (IllegalArgumentException expected) { }
    }

    private static void cancelCompleted() {
        Treatment t = managerWithRecords().startTreatmentCourse(3, 1, 2, 100, 5,
                LocalDate.of(2026, 12, 1), true, true);
        t.complete(100, LocalDate.of(2026, 12, 5));
        try { t.cancel(); throw new AssertionError("Completed course was cancelled."); }
        catch (IllegalStateException expected) { }
    }

    private static void releasePractitionerOnCompletion() {
        TreatmentManager m = managerWithRecords();
        Treatment t = m.startTreatmentCourse(3, 1, 2, 100, 5,
                LocalDate.of(2026, 12, 1), true, true);
        if (m.findPractitioner(2).isAvailable()) throw new AssertionError("Practitioner should be allocated.");
        t.complete(100, LocalDate.of(2026, 12, 5));
        if (!m.findPractitioner(2).isAvailable()) throw new AssertionError("Practitioner was not released.");
    }

    private static void releasePractitionerOnCancellation() {
        TreatmentManager m = managerWithRecords();
        Treatment t = m.startTreatmentCourse(3, 1, 2, 100, 5,
                LocalDate.of(2026, 12, 1), true, true);
        t.cancel();
        if (!m.findPractitioner(2).isAvailable()) throw new AssertionError("Practitioner was not released.");
    }
}
