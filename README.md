# LH Medical Patient Treatment Management System

A beginner-friendly Java console application for managing patients, practitioners, and treatments.

## Requirements
- Java Development Kit (JDK) 21 or newer (JDK 23 is suitable)
- Apache NetBeans

## Open in NetBeans
1. Download or clone this repository.
2. In NetBeans, choose **File > Open Project**.
3. Select the project folder.
4. Run `lhmedical.Main`.

## Features
- Register and view patients
- Register practitioners
- Create, view, complete, and cancel treatments
- Validate IDs, ages, costs, and treatment dates

## Run tests
Run the `lhmedical.TreatmentManagerTest` class. It is a simple Java test runner and does not require an external testing library.

## Project structure
- `src/lhmedical/Patient.java`
- `src/lhmedical/Practitioner.java`
- `src/lhmedical/Treatment.java`
- `src/lhmedical/TreatmentManager.java`
- `src/lhmedical/Main.java`
- `src/lhmedical/TreatmentManagerTest.java`

The program stores data in memory for demonstration; data is reset when the application closes.