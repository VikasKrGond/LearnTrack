package com.airtribe.learntrack;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    private static final StudentService studentService = new StudentService(new StudentRepository());
    private static final CourseService courseService = new CourseService(new CourseRepository());
    private static final EnrollmentService enrollmentService =
            new EnrollmentService(new EnrollmentRepository(), studentService, courseService);

    public static void main(String[] args) {
        System.out.println("====================================================");
        System.out.println("  " + AppConstants.APP_NAME + " (v" + AppConstants.APP_VERSION + ")");
        System.out.println("====================================================");

        boolean running = true;
        while (running) {
            printMainMenu();
            try {
                int choice = readInt("Enter your choice: ");
                switch (choice) {
                    case MenuOptions.STUDENT_MANAGEMENT:
                        handleStudentMenu();
                        break;
                    case MenuOptions.COURSE_MANAGEMENT:
                        handleCourseMenu();
                        break;
                    case MenuOptions.ENROLLMENT_MANAGEMENT:
                        handleEnrollmentMenu();
                        break;
                    case MenuOptions.EXIT:
                        running = false;
                        System.out.println("Exiting LearnTrack. Goodbye!");
                        break;
                    default:
                        System.out.println("[!] Invalid option. Please choose a valid menu number.");
                }
            } catch (NumberFormatException e) {
                System.out.println("[!] Invalid input: Please enter a numeric value.");
            } catch (EntityNotFoundException | InvalidInputException e) {
                System.out.println("[!] Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("[!] Unexpected error: " + e.getMessage());
            }
        }
        scanner.close();
    }

    private static void printMainMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("0. Exit");
    }

    // --- STUDENT SUB-MENU ---
    private static void handleStudentMenu() {
        System.out.println("\n--- STUDENT MANAGEMENT ---");
        System.out.println("1. Add New Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Update Student");
        System.out.println("5. Deactivate Student");
        System.out.println("0. Back to Main Menu");

        int choice = readInt("Select option: ");
        switch (choice) {
            case MenuOptions.ADD_STUDENT:
                String firstName = readString("First Name: ");
                String lastName = readString("Last Name: ");
                String email = readString("Email (leave blank to skip): ");
                String batch = readString("Batch (e.g., Java-2026-A): ");

                Student created = email.isEmpty()
                        ? studentService.addStudent(firstName, lastName, batch)
                        : studentService.addStudent(firstName, lastName, email, batch);
                System.out.println("[+] Student added: " + created);
                break;

            case MenuOptions.VIEW_ALL_STUDENTS:
                List<Student> students = studentService.listStudents();
                if (students.isEmpty()) {
                    System.out.println("No students registered yet.");
                } else {
                    students.forEach(System.out::println);
                }
                break;

            case MenuOptions.SEARCH_STUDENT_BY_ID:
                int searchId = readInt("Enter Student ID: ");
                System.out.println(studentService.findStudentById(searchId));
                break;

            case MenuOptions.UPDATE_STUDENT:
                int updateId = readInt("Enter Student ID to update: ");
                String newEmail = readString("New Email (press Enter to keep current): ");
                String newBatch = readString("New Batch (press Enter to keep current): ");
                Student updated = studentService.updateStudent(updateId, newEmail, newBatch);
                System.out.println("[+] Updated: " + updated);
                break;

            case MenuOptions.DEACTIVATE_STUDENT:
                int deactivateId = readInt("Enter Student ID to deactivate: ");
                studentService.deactivateStudent(deactivateId);
                System.out.println("[+] Student ID " + deactivateId + " marked as INACTIVE.");
                break;

            case MenuOptions.BACK:
                break;

            default:
                System.out.println("[!] Invalid Student Management option.");
        }
    }

    // --- COURSE SUB-MENU ---
    private static void handleCourseMenu() {
        System.out.println("\n--- COURSE MANAGEMENT ---");
        System.out.println("1. Add New Course");
        System.out.println("2. View All Courses");
        System.out.println("3. Activate / Deactivate Course");
        System.out.println("0. Back to Main Menu");

        int choice = readInt("Select option: ");
        switch (choice) {
            case MenuOptions.ADD_COURSE:
                String name = readString("Course Name: ");
                String desc = readString("Description: ");
                int weeks = readInt("Duration (in weeks): ");
                Course course = courseService.addCourse(name, desc, weeks);
                System.out.println("[+] Course added: " + course);
                break;

            case MenuOptions.VIEW_ALL_COURSES:
                List<Course> courses = courseService.listCourses();
                if (courses.isEmpty()) {
                    System.out.println("No courses available yet.");
                } else {
                    courses.forEach(System.out::println);
                }
                break;

            case MenuOptions.TOGGLE_COURSE_STATUS:
                int courseId = readInt("Enter Course ID: ");
                int state = readInt("Enter 1 to ACTIVATE or 2 to DEACTIVATE: ");
                if (state != 1 && state != 2) {
                    throw new InvalidInputException("Choose 1 for Active or 2 for Inactive.");
                }
                Course updatedCourse = courseService.setCourseActiveStatus(courseId, state == 1);
                System.out.println("[+] Updated Course: " + updatedCourse);
                break;

            case MenuOptions.BACK:
                break;

            default:
                System.out.println("[!] Invalid Course Management option.");
        }
    }

    // --- ENROLLMENT SUB-MENU ---
    private static void handleEnrollmentMenu() {
        System.out.println("\n--- ENROLLMENT MANAGEMENT ---");
        System.out.println("1. Enroll Student in a Course");
        System.out.println("2. View Enrollments for a Student");
        System.out.println("3. Mark Enrollment as Completed / Cancelled");
        System.out.println("0. Back to Main Menu");

        int choice = readInt("Select option: ");
        switch (choice) {
            case MenuOptions.ENROLL_STUDENT:
                int studentId = readInt("Enter Student ID: ");
                int courseId = readInt("Enter Course ID: ");
                Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId);
                System.out.println("[+] Enrollment successful: " + enrollment);
                break;

            case MenuOptions.VIEW_STUDENT_ENROLLMENTS:
                int targetStudentId = readInt("Enter Student ID: ");
                List<Enrollment> list = enrollmentService.getEnrollmentsForStudent(targetStudentId);
                if (list.isEmpty()) {
                    System.out.println("No enrollments found for Student ID: " + targetStudentId);
                } else {
                    list.forEach(System.out::println);
                }
                break;

            case MenuOptions.UPDATE_ENROLLMENT_STATUS:
                int enrollmentId = readInt("Enter Enrollment ID: ");
                int statusChoice = readInt("Enter 1 for COMPLETED or 2 for CANCELLED: ");
                EnrollmentStatus newStatus;
                if (statusChoice == 1) {
                    newStatus = EnrollmentStatus.COMPLETED;
                } else if (statusChoice == 2) {
                    newStatus = EnrollmentStatus.CANCELLED;
                } else {
                    throw new InvalidInputException("Choose 1 for COMPLETED or 2 for CANCELLED.");
                }
                Enrollment updated = enrollmentService.updateEnrollmentStatus(enrollmentId, newStatus);
                System.out.println("[+] Enrollment updated: " + updated);
                break;

            case MenuOptions.BACK:
                break;

            default:
                System.out.println("[!] Invalid Enrollment Management option.");
        }
    }

    // --- INPUT HELPERS ---
    private static int readInt(String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(scanner.nextLine().trim());
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}