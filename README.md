# PulseDesk

<img src="src/HospitalSystem/pulsedesk.png" alt="PulseDesk logo" width="100">

A Java Swing desktop application for managing a hospital patient register, developed as a university programming project at the University of Nicosia.

## Features

- Admit and dismiss patients.
- View and edit patient records.
- Search the register by patient ID, name, room or diagnosis.
- Store admission details, condition severity, allergies and additional notes.
- Save patient records locally and reload them when the application starts.

## Technologies and design

Java, Swing, AWT, ArrayList collections, enums, object-oriented class design and text-file persistence.

The source is organized into a patient data model, management classes and the graphical interface.

## Run the application

Install Java 25 or later. Download [PulseDesk.jar](dist/PulseDesk.jar) and launch it with:

```bash
java -jar PulseDesk.jar
```

The application creates a local `patients.txt` file to retain records between sessions.

## Build from source

Import the `src` directory into an Eclipse Java 25 project, preserving the `HospitalSystem` package and its image resource. Run `HospitalSystem.HospitalSystemGUI` as a Java application.

## Academic context

University of Nicosia · BSc Computer Science · Java programming project.

This is an educational prototype. Use fictional patient data only.

## Demo Screenshot:

<img src="Screenshot 2026-12-19 185232.png" alt="PulseDesk screenshot">
