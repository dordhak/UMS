# University Management System (UMS)

UMS is a Java Swing desktop application for managing university operations for multiple roles:
- Admin
- Student
- Lecturer
- Academic Leader

## Features

- Role-based login
- Student, teacher, and academic leader record management
- Module and class management
- Assessment creation and marks entry
- Leave application and leave status tracking
- Fee and profile-related management screens

## Tech Stack

- Java 17
- Java Swing (GUI)
- Apache Ant / NetBeans project structure
- Flat-file data storage (`*.txt` files in project root)

## Project Structure

- Source code: `/home/runner/work/UMS/UMS/src/university/management/system`
- Build file: `/home/runner/work/UMS/UMS/build.xml`
- Main class: `university.management.system.Splash`
- Data files: `/home/runner/work/UMS/UMS/*.txt`

## Prerequisites

- JDK 17+
- Apache Ant (if building from command line)
- NetBeans (optional, recommended for this project layout)

## Build and Run

### Using Ant

From `/home/runner/work/UMS/UMS`:

```bash
ant clean
ant run
```

### Using NetBeans

1. Open the project folder: `/home/runner/work/UMS/UMS`
2. Build and run the project.

## Default Login

The app ensures default login files exist at startup. A default admin credential is:

- Username: `admin`
- Password: `admin`
- Role: `Admin`

## Notes

- This project stores records in plain text files for simplicity.
- Some external library references may need to be updated in `nbproject/project.properties` to match your local environment.
