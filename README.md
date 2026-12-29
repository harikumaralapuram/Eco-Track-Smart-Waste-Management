# Eco-Track: Smart Waste Management Monitoring System (Java)

A menu-driven Java console application for recording and monitoring waste collection information.

## Features
- Add waste records with an ID, location, type, and quantity
- View all recorded waste entries
- Search records by waste type
- Update collection status (Pending or Collected)
- Delete a waste record
- View a summary of total waste quantity and collection status
- Store records locally in a text file

## Technologies
- Java (JDK 17 or later recommended)
- Object-oriented programming
- ArrayList and Java file handling (`java.nio.file`)

## Project structure
```text
Eco-Track-Smart-Waste-Management/
├── src/
│   ├── Main.java
│   ├── WasteRecord.java
│   └── WasteManagementService.java
├── data/
│   └── waste-records.txt
├── docs/
│   └── sample-output.txt
├── README.md
└── .gitignore
```

## How to run

Open a terminal in the project folder.

Windows:
```powershell
javac -d out src\*.java
java -cp out Main
```

macOS/Linux:
```bash
javac -d out src/*.java
java -cp out Main
```

Check Java installation with `java -version` and `javac -version`.

## Demonstration
Run the application and try adding a waste record, viewing records, searching by type, updating a collection status, and viewing the monitoring summary. Capture screenshots of the actual terminal output and upload them in a `screenshots/` folder.

The text in `docs/sample-output.txt` is illustrative; capture real screenshots from a program run for assessment.

## Scope and limitations
This is an academic console prototype. It uses sample/local records and does not connect to physical smart bins, IoT sensors, GPS services, municipal databases, or real-time monitoring devices.
