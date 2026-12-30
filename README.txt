LH MEDICAL - START TREATMENT COURSE

This Java console application implements the core Start Treatment Course use case selected in Assignment 1.

Features
- Register patients and store their medical history.
- Display patient details and medical history for staff review before starting a course.
- Register contact practitioners and track their availability.
- Ask a staff member to confirm that patient identity has been checked.
- Record the estimated treatment cost and expected duration.
- Require the patient's acceptance of the estimate before a course is created.
- Start a treatment course with the patient, allocated contact practitioner, agreed cost, duration and start date.
- Record final cost and completion date, or cancel an uncompleted course.
- Release the practitioner when the course is completed or cancelled.

The identity prompt is a manual demonstration step. It does not authenticate identity documents or connect to an external identity service.

Open in NetBeans
1. Extract this project folder.
2. Open NetBeans and choose File > Open Project.
3. Select the extracted LHMedicalSystem_Submission folder.
4. Use JDK 21 or a compatible newer JDK (JDK 23 is suitable).
5. Run lhmedical.Main.
6. To run the tests, right-click lhmedical.TreatmentManagerTest and choose Run File.

Run from a terminal
javac -d out src/lhmedical/Patient.java src/lhmedical/Practitioner.java src/lhmedical/Treatment.java src/lhmedical/TreatmentManager.java src/lhmedical/Main.java src/lhmedical/TreatmentManagerTest.java
java -cp out lhmedical.Main
java -cp out lhmedical.TreatmentManagerTest

The test runner contains 14 checks. The program includes fictional sample data. Records are stored in memory and are cleared when the program closes. Insurance checks, notifications, repeat prescriptions and referrals are optional extensions and are not connected to external services. This is an educational prototype and must not be used with real patient data.
