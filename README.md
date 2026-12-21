Student Course Registration System

System Overview

The Student Course Registration System is a lightweight, console-based Java application designed to manage core student records, course catalogs, and student course registrations. Built on a clean 4-file architecture, the system translates the functional requirements and business rules into a modular design that separates data entities, business logic, and the console interface.

Architecture & Project Structure

src/
 ├── Student.java         # Domain entity representing a student (ID, name, email)
 ├── Course.java          # Domain entity representing a course (code, name, credits, availability)
 ├── CourseManager.java   # Service layer managing in-memory storage, validation, and registrations
 └── Main.java            # Console UI layer handling role-based menus and user input/output


Technical Design Highlights

In-Memory Data Modeling: Uses HashMap for $O(1)$ lookups and duplicate prevention of students (studentId) and courses (courseCode), and HashMap<String, Set<String>> to map each student to a unique set of registered course codes.

Key Normalization: Identifiers are trimmed and lowercased internally to prevent mismatches caused by casing or extra whitespace.

Validation & Error Handling: Entity constructors enforce data integrity (non-blank fields, basic email validation, positive credit hours), while CourseManager enforces cross-entity business rules and returns clear status messages.

Roles & Access

Administrator: Responsible for creating student records and adding courses to the catalog (Administrator Menu).

Student: Can browse available courses, register in courses, and view their registered courses (Student Menu).

Functional Requirements Summary

ID

Feature

Role

Description

FR-01

Add a Student

Administrator

Registers a new student with a unique ID, full name, and valid email.

FR-02

Add a Course

Administrator

Adds a new course with a unique code, name, positive credit hours, and availability status.

FR-03

Display Available Courses

Student

Lists all courses currently marked as available for registration.

FR-04

Register in a Course

Student

Enrolls an existing student in an existing, available course without duplicates.

FR-05

View Registered Courses

Student

Displays the details of all courses registered by a specific student ID.

Core Business Rules

Every student must have a unique, non-empty studentId.

Every course must have a unique, non-empty courseCode.

creditHours must be a positive integer ($> 0$).

Only courses marked as available can be registered for.

A student cannot register in the same course more than once.

Every registration must reference an existing student and an existing course.

Scope & Limitations (v1.0)

Temporary Storage: Data is stored in memory during runtime and resets when the application exits (persistent database/file storage is planned for future iterations).

Logical Role Separation: Roles are separated via console menus without authentication.

Out of Scope: Grading, attendance, online payments, course prerequisites, timetables, and seat capacity limits.

How to Run

Prerequisites

Java Development Kit (JDK 8 or higher)

Compile and Execute

From inside the src/ directory:

javac *.java
java Main
