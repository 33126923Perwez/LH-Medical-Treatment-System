LH MEDICAL - START TREATMENT COURSE

This Java console application implements the core Start Treatment Course use case selected in Assignment 1.

Features
- Register patients and store their medical history.
- Display patient details and medical history before starting a course.
- Register contact practitioners and track their availability.
- Require identity verification before the course is started.
- Record the estimated treatment cost and expected duration.
- Require the patient's acceptance of the estimate.
- Start a treatment course with the patient, contact practitioner, agreed cost, duration and start date.
- Record final cost and completion date, or cancel an uncompleted course.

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

The program includes fictional sample data. Records are stored in memory and are cleared when the program closes. Insurance checks, notifications, repeat prescriptions and referrals are optional extensions and are not connected to external services. This is an educational prototype and must not be used with real patient data.
