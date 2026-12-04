# LearnTrack — Student & Course Management System

## Project Description
**LearnTrack** is a console-based Student, Course, and Enrollment Management System built using Core Java. Designed around a clean layered architecture, it enables administrators to register learners, manage curriculum offerings, and track course enrollments directly from the terminal without external frameworks or database dependencies.

### Core Capabilities
- **Student Management:** Register new students (with or without an email address), view all registered learners, search by student ID, update student details, and soft-deactivate accounts while preserving historical records.
- **Course Management:** Create new courses with duration tracking, list available courses, and toggle course status between `ACTIVE` and `INACTIVE`.
- **Enrollment Management:** Enroll active students into active courses, prevent duplicate active enrollments, inspect all enrollments for a specific student, and mark enrollments as `COMPLETED` or `CANCELLED`.

### Directory Structure
```text
LearnTrack/
├── README.md
├── docs/
│   ├── Setup_Instructions.md
│   ├── JVM_Basics.md
│   └── Design_Notes.md
└── src/
    └── com/
        └── airtribe/
            └── learntrack/
                ├── Main.java                  # Interactive console UI & menu loop
                ├── constants/                 # Application & menu option constants
                ├── entity/                    # Domain models (Person, Student, Trainer, Course, Enrollment)
                ├── enums/                     # Type-safe status definitions (CourseStatus, EnrollmentStatus)
                ├── exception/                 # Custom domain exceptions
                ├── repository/                # In-memory ArrayList data stores
                ├── service/                   # Business rules & input validation
                └── util/                      # Static ID generator & input validation helpers
```

---

## Prerequisites
- **Java Development Kit (JDK):** Version 17 or higher installed and configured on your system `PATH`.
- Verify your installation before compiling:
  ```bash
  java -version
  javac -version
  ```

---

## How to Compile and Run

Open a terminal in the **`LearnTrack/`** project root directory and follow the instructions for your operating system.

### macOS / Linux / Git Bash
1. **Compile** all `.java` source files into an `out/` directory:
   ```bash
   mkdir -p out
   javac -d out $(find src -name "*.java")
   ```
2. **Run** the application:
   ```bash
   java -cp out com.airtribe.learntrack.Main
   ```

### Windows (PowerShell)
1. **Compile** all `.java` source files into an `out\` directory:
   ```powershell
   New-Item -ItemType Directory -Force -Path out | Out-Null
   javac -d out (Get-ChildItem -Path src -Recurse -Filter *.java).FullName
   ```
2. **Run** the application:
   ```powershell
   java -cp out com.airtribe.learntrack.Main
   ```

### Windows (Command Prompt / CMD)
1. **Generate a source file list and compile:**
   ```cmd
   if not exist out mkdir out
   dir /s /B src\*.java > sources.txt
   javac -d out @sources.txt
   del sources.txt
   ```
2. **Run** the application:
   ```cmd
   java -cp out com.airtribe.learntrack.Main
   ```

---

## Clean Code Standards Followed
- **Separation of Concerns:** Console input/output (`Main.java`), business validation (`service/`), and collection storage (`repository/`) are strictly isolated into separate packages.
- **Small, Single-Purpose Methods:** Menu handlers (`handleStudentMenu`, `handleCourseMenu`, `handleEnrollmentMenu`) and input helpers (`readInt`, `readString`) remain concise and easy to read.
- **Descriptive Naming:** Classes, variables, and methods use clear domain terminology (`addStudent`, `findCourseById`, `deactivateStudent`, `enrollStudent`) rather than generic abbreviations.
