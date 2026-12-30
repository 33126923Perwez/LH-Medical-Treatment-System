# LH Medical – Start Treatment Course

A Java console application implementing the core **Start Treatment Course** use case selected in Assignment 1 for the LH Medical case study.

## Features
- Register patients and store their medical history.
- Display patient details and medical history before starting a course.
- Register contact practitioners and track availability.
- Require patient identity confirmation before starting a course.
- Record the estimated treatment cost and expected duration.
- Require the patient to accept the estimate.
- Create an active course with the patient, allocated practitioner, agreed estimated cost, duration and start date.
- Record final cost and completion date, or cancel an uncompleted course.

## Requirements
- JDK 21 or newer (JDK 23 is suitable)
- NetBeans or another Java IDE, or a terminal

## Open in NetBeans
1. Extract the project folder.
2. In NetBeans, choose **File > Open Project**.
3. Select `LHMedicalSystem_Submission`.
4. Run `lhmedical.Main`.
5. Run `lhmedical.TreatmentManagerTest` separately to execute the tests.

## Run from a terminal
From the project folder:

```bash
javac -d out src/lhmedical/Patient.java src/lhmedical/Practitioner.java src/lhmedical/Treatment.java src/lhmedical/TreatmentManager.java src/lhmedical/Main.java src/lhmedical/TreatmentManagerTest.java
java -cp out lhmedical.Main
java -cp out lhmedical.TreatmentManagerTest
```

## Project structure
- `src/lhmedical/Patient.java`
- `src/lhmedical/Practitioner.java`
- `src/lhmedical/Treatment.java`
- `src/lhmedical/TreatmentManager.java`
- `src/lhmedical/Main.java`
- `src/lhmedical/TreatmentManagerTest.java`

## Scope and limitations
The application demonstrates the main Start Treatment Course flow. Insurance checks, notification delivery, repeat prescriptions and referrals are shown as optional use-case extensions but are not connected to external services in this prototype. Data is stored in memory and is lost when the application closes. All sample data is fictional. Do not use this educational prototype with real patient information.
