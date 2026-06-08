# LearnTrack - Student & Course Management System

A console-based Student & Course Management System built using Core Java. LearnTrack allows admins to manage Students, Courses, and Enrollments through an interactive menu-driven interface.

## Features

- **Student Management** — Add, view, search, and deactivate students
- **Course Management** — Add, view, activate, and deactivate courses
- **Enrollment Management** — Enroll students in courses, view enrollments by student, mark as completed/cancelled

## Prerequisites

- Java Development Kit (JDK) 21 or higher
- Apache Maven 3.8+ (optional, for Maven-based compilation)

## Project Structure

```
src/main/java/com/airtribe/learntrack/
├── Main.java                   (application entry point)
├── ui/ConsoleMenu.java         (menu rendering & input handling)
├── entity/                     (data classes: Person, Student, Course, Enrollment)
├── repository/                 (in-memory data storage using ArrayList)
├── service/                    (business logic layer)
├── exception/                  (custom exceptions)
├── enums/                      (EnrollmentStatus, CourseStatus)
├── util/                       (IdGenerator, InputValidator)
└── constants/                  (AppConstants, MenuOptions)
```

## How to Compile and Run

### Option 1: Using Maven

```bash
mvn compile exec:java -Dexec.mainClass="com.airtribe.learntrack.Main"
```

Or compile and run separately:

```bash
mvn compile
java -cp target/classes com.airtribe.learntrack.Main
```

### Option 2: Using javac/java directly

From the project root:

```bash
javac -d out src/main/java/com/airtribe/learntrack/**/*.java src/main/java/com/airtribe/learntrack/Main.java
java -cp out com.airtribe.learntrack.Main
```

## Class Diagram

```mermaid
classDiagram
    Person <|-- Student
    ConsoleMenu --> StudentService
    ConsoleMenu --> CourseService
    ConsoleMenu --> EnrollmentService
    StudentService --> StudentRepository
    CourseService --> CourseRepository
    EnrollmentService --> EnrollmentRepository
    EnrollmentService --> StudentRepository
    EnrollmentService --> CourseRepository
    Course --> CourseStatus
    Enrollment --> EnrollmentStatus

    class Person {
        -String id
        -String firstName
        -String lastName
        -String email
        +getDisplayName() String
        +toString() String
    }

    class Student {
        -int batch
        -boolean active
        +Student(id, firstName, lastName, batch)
        +Student(id, firstName, lastName, email, batch)
        +isActive() boolean
        +getDisplayName() String
        +toString() String
    }

    class Course {
        -String id
        -String courseName
        -String description
        -String durationInWeeks
        -CourseStatus status
        +isActive() boolean
        +toString() String
    }

    class Enrollment {
        -String id
        -String studentId
        -String courseId
        -LocalDate enrollmentDate
        -EnrollmentStatus status
        +toString() String
    }

    class StudentRepository {
        -List~Student~ students
        +addStudent(Student) void
        +findById(String) Optional~Student~
        +findAllStudents() List~Student~
        +updateStudent(Student) boolean
        +getTotalCount() int
        +isEmpty() boolean
    }

    class CourseRepository {
        -List~Course~ courses
        +addCourse(Course) void
        +findById(String) Optional~Course~
        +findAllCourses() List~Course~
        +getTotalCount() int
        +isEmpty() boolean
    }

    class EnrollmentRepository {
        -List~Enrollment~ enrollments
        +addEnrollment(Enrollment) void
        +findById(String) Optional~Enrollment~
        +findByStudentId(String) List~Enrollment~
        +findAll() List~Enrollment~
        +getTotalCount() int
        +isEmpty() boolean
    }

    class StudentService {
        +addStudent(firstName, lastName, batch) Student
        +addStudent(firstName, lastName, email, batch) Student
        +findById(id) Student
        +findAll() List~Student~
        +deactivateStudent(id) void
        +getTotalCount() int
    }

    class CourseService {
        +addCourse(name, desc, duration) Course
        +findById(id) Course
        +listAll() List~Course~
        +activateCourse(id) void
        +deactivateCourse(id) void
        +getTotalCount() int
    }

    class EnrollmentService {
        +enroll(courseId, studentId) Enrollment
        +listByStudent(studentId) List~Enrollment~
        +markCompleted(enrollmentId) void
        +markCancelled(enrollmentId) void
    }

    class ConsoleMenu {
        +run() void
    }

    class CourseStatus {
        <<enumeration>>
        ACTIVE
        INACTIVE
    }

    class EnrollmentStatus {
        <<enumeration>>
        ACTIVE
        COMPLETED
        CANCELLED
    }
```

## Key Concepts Demonstrated

- **OOP**: Encapsulation (private fields + public getters/setters), Inheritance (Person -> Student), Polymorphism (getDisplayName override)
- **Constructor Overloading**: Student class has constructors with and without email
- **Static Members**: IdGenerator uses static fields and methods for ID generation
- **Collections**: ArrayList used for in-memory data storage
- **Exception Handling**: Custom exceptions (EntityNotFoundException, InvalidInputException) with try/catch in the menu loop
- **Enums**: EnrollmentStatus and CourseStatus for type-safe status values
- **Separation of Concerns**: Entity / Repository / Service / UI layers
