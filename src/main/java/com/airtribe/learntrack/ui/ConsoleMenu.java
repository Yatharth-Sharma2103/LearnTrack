package com.airtribe.learntrack.ui;

import java.util.List;
import java.util.Scanner;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.InputValidator;

public class ConsoleMenu {

    private final StudentService studentService;
    private final CourseService courseService;
    private final EnrollmentService enrollmentService;
    private final Scanner scanner;

    public ConsoleMenu(StudentService studentService, CourseService courseService,
                       EnrollmentService enrollmentService) {
        this.studentService = studentService;
        this.courseService = courseService;
        this.enrollmentService = enrollmentService;
        this.scanner = new Scanner(System.in);
    }

    public void run() {
        System.out.println(AppConstants.SEPARATOR);
        System.out.println(AppConstants.APP_NAME);
        System.out.println(AppConstants.SEPARATOR);

        while (true) {
            printMainMenu();
            try {
                int choice = InputValidator.parseIntOrThrow(scanner.nextLine(), "Menu choice");
                switch (choice) {
                    case MenuOptions.MANAGE_STUDENTS:
                        handleStudentMenu();
                        break;
                    case MenuOptions.MANAGE_COURSES:
                        handleCourseMenu();
                        break;
                    case MenuOptions.MANAGE_ENROLLMENTS:
                        handleEnrollmentMenu();
                        break;
                    case MenuOptions.EXIT:
                        System.out.println(AppConstants.EXIT_MESSAGE);
                        scanner.close();
                        return;
                    default:
                        System.out.println(AppConstants.INVALID_OPTION);
                }
            } catch (InvalidInputException | EntityNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void printMainMenu() {
        System.out.println(AppConstants.MENU_SEPARATOR);
        System.out.println("MAIN MENU");
        System.out.println(AppConstants.MENU_SEPARATOR);
        System.out.println("Total Students: " + studentService.getTotalCount()
                + " | Total Courses: " + courseService.getTotalCount());
        System.out.println(AppConstants.MENU_SEPARATOR);
        System.out.println("1. Manage Students");
        System.out.println("2. Manage Courses");
        System.out.println("3. Manage Enrollments");
        System.out.println("0. Exit");
        System.out.print(AppConstants.PROMPT);
    }

    // ======================== STUDENT MENU ========================

    private void handleStudentMenu() {
        while (true) {
            printStudentMenu();
            try {
                int choice = InputValidator.parseIntOrThrow(scanner.nextLine(), "Menu choice");
                switch (choice) {
                    case MenuOptions.ADD_STUDENT:
                        addStudent();
                        break;
                    case MenuOptions.VIEW_ALL_STUDENTS:
                        viewAllStudents();
                        break;
                    case MenuOptions.SEARCH_STUDENT:
                        searchStudent();
                        break;
                    case MenuOptions.DEACTIVATE_STUDENT:
                        deactivateStudent();
                        break;
                    case MenuOptions.BACK:
                        return;
                    default:
                        System.out.println(AppConstants.INVALID_OPTION);
                }
            } catch (InvalidInputException | EntityNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void printStudentMenu() {
        System.out.println(AppConstants.MENU_SEPARATOR);
        System.out.println("STUDENT MANAGEMENT");
        System.out.println(AppConstants.MENU_SEPARATOR);
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Deactivate Student");
        System.out.println("0. Back to Main Menu");
        System.out.print(AppConstants.PROMPT);
    }

    private void addStudent() {
        System.out.print("Enter first name: ");
        String firstName = InputValidator.requireNonEmpty(scanner.nextLine(), "First name");

        System.out.print("Enter last name: ");
        String lastName = InputValidator.requireNonEmpty(scanner.nextLine(), "Last name");

        System.out.print("Enter email (press Enter to skip): ");
        String email = scanner.nextLine().trim();

        System.out.print("Enter batch: ");
        int batch = InputValidator.parseIntOrThrow(scanner.nextLine(), "Batch");

        Student student;
        if (email.isEmpty()) {
            student = studentService.addStudent(firstName, lastName, batch);
        } else {
            InputValidator.validateEmail(email);
            student = studentService.addStudent(firstName, lastName, email, batch);
        }
        System.out.println(AppConstants.STUDENT_ADDED);
        System.out.println(student);
    }

    private void viewAllStudents() {
        List<Student> students = studentService.findAll();
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println(AppConstants.MENU_SEPARATOR);
        for (Student s : students) {
            System.out.println(s);
        }
    }

    private void searchStudent() {
        System.out.print("Enter student ID: ");
        String id = InputValidator.requireNonEmpty(scanner.nextLine(), "Student ID");
        Student student = studentService.findById(id);
        System.out.println(student);
    }

    private void deactivateStudent() {
        System.out.print("Enter student ID to deactivate: ");
        String id = InputValidator.requireNonEmpty(scanner.nextLine(), "Student ID");
        studentService.deactivateStudent(id);
        System.out.println(AppConstants.STUDENT_DEACTIVATED);
    }

    // ======================== COURSE MENU ========================

    private void handleCourseMenu() {
        while (true) {
            printCourseMenu();
            try {
                int choice = InputValidator.parseIntOrThrow(scanner.nextLine(), "Menu choice");
                switch (choice) {
                    case MenuOptions.ADD_COURSE:
                        addCourse();
                        break;
                    case MenuOptions.VIEW_ALL_COURSES:
                        viewAllCourses();
                        break;
                    case MenuOptions.ACTIVATE_COURSE:
                        activateCourse();
                        break;
                    case MenuOptions.DEACTIVATE_COURSE:
                        deactivateCourse();
                        break;
                    case MenuOptions.BACK:
                        return;
                    default:
                        System.out.println(AppConstants.INVALID_OPTION);
                }
            } catch (InvalidInputException | EntityNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void printCourseMenu() {
        System.out.println(AppConstants.MENU_SEPARATOR);
        System.out.println("COURSE MANAGEMENT");
        System.out.println(AppConstants.MENU_SEPARATOR);
        System.out.println("1. Add Course");
        System.out.println("2. View All Courses");
        System.out.println("3. Activate Course");
        System.out.println("4. Deactivate Course");
        System.out.println("0. Back to Main Menu");
        System.out.print(AppConstants.PROMPT);
    }

    private void addCourse() {
        System.out.print("Enter course name: ");
        String name = InputValidator.requireNonEmpty(scanner.nextLine(), "Course name");

        System.out.print("Enter description: ");
        String description = InputValidator.requireNonEmpty(scanner.nextLine(), "Description");

        System.out.print("Enter duration in weeks: ");
        String duration = InputValidator.requireNonEmpty(scanner.nextLine(), "Duration");

        Course course = courseService.addCourse(name, description, duration);
        System.out.println(AppConstants.COURSE_ADDED);
        System.out.println(course);
    }

    private void viewAllCourses() {
        List<Course> courses = courseService.listAll();
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }
        System.out.println(AppConstants.MENU_SEPARATOR);
        for (Course c : courses) {
            System.out.println(c);
        }
    }

    private void activateCourse() {
        System.out.print("Enter course ID to activate: ");
        String id = InputValidator.requireNonEmpty(scanner.nextLine(), "Course ID");
        courseService.activateCourse(id);
        System.out.println(AppConstants.COURSE_ACTIVATED);
    }

    private void deactivateCourse() {
        System.out.print("Enter course ID to deactivate: ");
        String id = InputValidator.requireNonEmpty(scanner.nextLine(), "Course ID");
        courseService.deactivateCourse(id);
        System.out.println(AppConstants.COURSE_DEACTIVATED);
    }

    // ======================== ENROLLMENT MENU ========================

    private void handleEnrollmentMenu() {
        while (true) {
            printEnrollmentMenu();
            try {
                int choice = InputValidator.parseIntOrThrow(scanner.nextLine(), "Menu choice");
                switch (choice) {
                    case MenuOptions.ENROLL_STUDENT:
                        enrollStudent();
                        break;
                    case MenuOptions.VIEW_ENROLLMENTS_BY_STUDENT:
                        viewEnrollmentsByStudent();
                        break;
                    case MenuOptions.MARK_COMPLETED:
                        markCompleted();
                        break;
                    case MenuOptions.MARK_CANCELLED:
                        markCancelled();
                        break;
                    case MenuOptions.BACK:
                        return;
                    default:
                        System.out.println(AppConstants.INVALID_OPTION);
                }
            } catch (InvalidInputException | EntityNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void printEnrollmentMenu() {
        System.out.println(AppConstants.MENU_SEPARATOR);
        System.out.println("ENROLLMENT MANAGEMENT");
        System.out.println(AppConstants.MENU_SEPARATOR);
        System.out.println("1. Enroll Student in Course");
        System.out.println("2. View Enrollments by Student");
        System.out.println("3. Mark Enrollment as Completed");
        System.out.println("4. Mark Enrollment as Cancelled");
        System.out.println("0. Back to Main Menu");
        System.out.print(AppConstants.PROMPT);
    }

    private void enrollStudent() {
        System.out.print("Enter student ID: ");
        String studentId = InputValidator.requireNonEmpty(scanner.nextLine(), "Student ID");

        System.out.print("Enter course ID: ");
        String courseId = InputValidator.requireNonEmpty(scanner.nextLine(), "Course ID");

        Enrollment enrollment = enrollmentService.enroll(courseId, studentId);
        System.out.println(AppConstants.ENROLLMENT_ADDED);
        System.out.println(enrollment);
    }

    private void viewEnrollmentsByStudent() {
        System.out.print("Enter student ID: ");
        String studentId = InputValidator.requireNonEmpty(scanner.nextLine(), "Student ID");

        List<Enrollment> enrollments = enrollmentService.listByStudent(studentId);
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found for student: " + studentId);
            return;
        }
        System.out.println(AppConstants.MENU_SEPARATOR);
        for (Enrollment e : enrollments) {
            System.out.println(e);
        }
    }

    private void markCompleted() {
        System.out.print("Enter enrollment ID: ");
        String enrollmentId = InputValidator.requireNonEmpty(scanner.nextLine(), "Enrollment ID");
        enrollmentService.markCompleted(enrollmentId);
        System.out.println(AppConstants.ENROLLMENT_COMPLETED);
    }

    private void markCancelled() {
        System.out.print("Enter enrollment ID: ");
        String enrollmentId = InputValidator.requireNonEmpty(scanner.nextLine(), "Enrollment ID");
        enrollmentService.markCancelled(enrollmentId);
        System.out.println(AppConstants.ENROLLMENT_CANCELLED);
    }
}
