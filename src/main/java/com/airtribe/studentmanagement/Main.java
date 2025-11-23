package com.airtribe.studentmanagement;

import com.airtribe.studentmanagement.entity.Student;
import com.airtribe.studentmanagement.entity.GraduateStudent;
import com.airtribe.studentmanagement.entity.Course;
import com.airtribe.studentmanagement.entity.Enrollment;
import com.airtribe.studentmanagement.service.StudentService;
import com.airtribe.studentmanagement.service.CourseService;
import com.airtribe.studentmanagement.service.EnrollmentService;
import com.airtribe.studentmanagement.exception.StudentNotFoundException;
import com.airtribe.studentmanagement.exception.InvalidDataException;
import com.airtribe.studentmanagement.util.AIHelper;
import com.airtribe.studentmanagement.util.FileManager;
import java.util.List;
import java.util.Scanner;

/**
 * Main class for Student Management System
 * Demonstrates menu-driven console interface
 * Entry point of the application
 */
public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static StudentService studentService = StudentService.getInstance();
    private static CourseService courseService = CourseService.getInstance();
    private static EnrollmentService enrollmentService = EnrollmentService.getInstance();

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  Student Management System");
        System.out.println("  Welcome to Airtribe Academy");
        System.out.println("========================================\n");

        // Load existing data
        try {
            FileManager.loadAllData();
        } catch (Exception e) {
            System.out.println("Note: Starting with empty database.");
        }

        // Main menu loop
        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");

            try {
                switch (choice) {
                    case 1:
                        studentMenu();
                        break;
                    case 2:
                        courseMenu();
                        break;
                    case 3:
                        enrollmentMenu();
                        break;
                    case 4:
                        aiFeaturesMenu();
                        break;
                    case 5:
                        viewReports();
                        break;
                    case 6:
                        FileManager.saveAllData();
                        System.out.println("Data saved successfully!");
                        break;
                    case 7:
                        FileManager.loadAllData();
                        System.out.println("Data loaded successfully!");
                        break;
                    case 0:
                        System.out.println("Saving data before exit...");
                        FileManager.saveAllData();
                        System.out.println("Thank you for using Student Management System!");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                e.printStackTrace();
            }

            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("4. AI Features");
        System.out.println("5. View Reports");
        System.out.println("6. Save Data");
        System.out.println("7. Load Data");
        System.out.println("0. Exit");
        System.out.println("===============================");
    }

    private static void studentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n========== STUDENT MENU ==========");
            System.out.println("1. Add Student");
            System.out.println("2. Add Graduate Student");
            System.out.println("3. View All Students");
            System.out.println("4. Search Student");
            System.out.println("5. Update Student");
            System.out.println("6. Delete Student");
            System.out.println("7. View Student Details");
            System.out.println("0. Back to Main Menu");
            System.out.println("==================================");

            int choice = getIntInput("Enter your choice: ");

            try {
                switch (choice) {
                    case 1:
                        addStudent();
                        break;
                    case 2:
                        addGraduateStudent();
                        break;
                    case 3:
                        viewAllStudents();
                        break;
                    case 4:
                        searchStudents();
                        break;
                    case 5:
                        updateStudent();
                        break;
                    case 6:
                        deleteStudent();
                        break;
                    case 7:
                        viewStudentDetails();
                        break;
                    case 0:
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void addStudent() throws InvalidDataException {
        System.out.println("\n--- Add New Student ---");
        String name = getStringInput("Enter name: ");
        int age = getIntInput("Enter age: ");
        String email = getStringInput("Enter email: ");
        String studentId = getStringInput("Enter student ID: ");
        String major = getStringInput("Enter major: ");
        double gpa = getDoubleInput("Enter GPA (0.0-4.0): ");

        Student student = new Student(name, age, email, studentId, major, gpa);
        studentService.addStudent(student);
        System.out.println("Student added successfully!");
    }

    private static void addGraduateStudent() throws InvalidDataException {
        System.out.println("\n--- Add New Graduate Student ---");
        String name = getStringInput("Enter name: ");
        int age = getIntInput("Enter age: ");
        String email = getStringInput("Enter email: ");
        String studentId = getStringInput("Enter student ID: ");
        String major = getStringInput("Enter major: ");
        double gpa = getDoubleInput("Enter GPA (0.0-4.0): ");
        String researchArea = getStringInput("Enter research area: ");
        String advisor = getStringInput("Enter advisor name: ");

        GraduateStudent gradStudent = new GraduateStudent(name, age, email, studentId, major, gpa, researchArea, advisor);
        studentService.addStudent(gradStudent);
        System.out.println("Graduate student added successfully!");
    }

    private static void viewAllStudents() {
        System.out.println("\n--- All Students ---");
        List<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            System.out.println("Total Students: " + students.size());
            for (int i = 0; i < students.size(); i++) {
                System.out.println((i + 1) + ". " + students.get(i));
            }
        }
    }

    private static void searchStudents() {
        System.out.println("\n--- Search Students ---");
        String searchTerm = getStringInput("Enter search term (ID, name, or major): ");
        List<Student> results = studentService.searchStudents(searchTerm);

        if (results.isEmpty()) {
            System.out.println("No students found matching: " + searchTerm);
        } else {
            System.out.println("Found " + results.size() + " student(s):");
            for (Student student : results) {
                System.out.println("- " + student);
            }
        }
    }

    private static void updateStudent() throws StudentNotFoundException, InvalidDataException {
        System.out.println("\n--- Update Student ---");
        String studentId = getStringInput("Enter student ID to update: ");
        Student existing = studentService.getStudentById(studentId);

        System.out.println("Current student info: " + existing);
        System.out.println("Enter new information (press Enter to keep current value):");

        String name = getStringInput("Enter name [" + existing.getName() + "]: ");
        if (name.isEmpty()) name = existing.getName();

        String ageStr = getStringInput("Enter age [" + existing.getAge() + "]: ");
        int age = ageStr.isEmpty() ? existing.getAge() : Integer.parseInt(ageStr);

        String email = getStringInput("Enter email [" + existing.getEmail() + "]: ");
        if (email.isEmpty()) email = existing.getEmail();

        String major = getStringInput("Enter major [" + existing.getMajor() + "]: ");
        if (major.isEmpty()) major = existing.getMajor();

        String gpaStr = getStringInput("Enter GPA [" + existing.getGpa() + "]: ");
        double gpa = gpaStr.isEmpty() ? existing.getGpa() : Double.parseDouble(gpaStr);

        Student updated = new Student(name, age, email, studentId, major, gpa);
        studentService.updateStudent(studentId, updated);
        System.out.println("Student updated successfully!");
    }

    private static void deleteStudent() throws StudentNotFoundException {
        System.out.println("\n--- Delete Student ---");
        String studentId = getStringInput("Enter student ID to delete: ");
        studentService.deleteStudent(studentId);
        System.out.println("Student deleted successfully!");
    }

    private static void viewStudentDetails() throws StudentNotFoundException {
        System.out.println("\n--- Student Details ---");
        String studentId = getStringInput("Enter student ID: ");
        Student student = studentService.getStudentById(studentId);
        student.displayInfo();

        // Show enrollments
        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudent(studentId);
        if (!enrollments.isEmpty()) {
            System.out.println("\nEnrollments:");
            for (Enrollment e : enrollments) {
                System.out.println("  - Course: " + e.getCourseId() + ", Grade: " + e.getGrade());
            }
        }
    }

    private static void courseMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n========== COURSE MENU ==========");
            System.out.println("1. Add Course");
            System.out.println("2. View All Courses");
            System.out.println("3. Search Course");
            System.out.println("4. Update Course");
            System.out.println("5. Delete Course");
            System.out.println("6. View Available Courses");
            System.out.println("0. Back to Main Menu");
            System.out.println("==================================");

            int choice = getIntInput("Enter your choice: ");

            try {
                switch (choice) {
                    case 1:
                        addCourse();
                        break;
                    case 2:
                        viewAllCourses();
                        break;
                    case 3:
                        searchCourses();
                        break;
                    case 4:
                        updateCourse();
                        break;
                    case 5:
                        deleteCourse();
                        break;
                    case 6:
                        viewAvailableCourses();
                        break;
                    case 0:
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void addCourse() throws InvalidDataException {
        System.out.println("\n--- Add New Course ---");
        String courseId = getStringInput("Enter course ID: ");
        String courseName = getStringInput("Enter course name: ");
        String instructor = getStringInput("Enter instructor name: ");
        int credits = getIntInput("Enter credits: ");
        int maxEnrollment = getIntInput("Enter max enrollment: ");

        Course course = new Course(courseId, courseName, instructor, credits, maxEnrollment);
        courseService.addCourse(course);
        System.out.println("Course added successfully!");
    }

    private static void viewAllCourses() {
        System.out.println("\n--- All Courses ---");
        List<Course> courses = courseService.getAllCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
        } else {
            System.out.println("Total Courses: " + courses.size());
            for (Course course : courses) {
                System.out.println("- " + course);
            }
        }
    }

    private static void searchCourses() {
        System.out.println("\n--- Search Courses ---");
        String searchTerm = getStringInput("Enter search term: ");
        List<Course> results = courseService.searchCourses(searchTerm);

        if (results.isEmpty()) {
            System.out.println("No courses found matching: " + searchTerm);
        } else {
            System.out.println("Found " + results.size() + " course(s):");
            for (Course course : results) {
                System.out.println("- " + course);
            }
        }
    }

    private static void updateCourse() throws InvalidDataException {
        System.out.println("\n--- Update Course ---");
        String courseId = getStringInput("Enter course ID to update: ");
        Course existing = courseService.findCourseById(courseId);

        if (existing == null) {
            throw new InvalidDataException("Course not found");
        }

        System.out.println("Enter new information:");
        String courseName = getStringInput("Enter course name [" + existing.getCourseName() + "]: ");
        if (courseName.isEmpty()) courseName = existing.getCourseName();

        String instructor = getStringInput("Enter instructor [" + existing.getInstructor() + "]: ");
        if (instructor.isEmpty()) instructor = existing.getInstructor();

        String creditsStr = getStringInput("Enter credits [" + existing.getCredits() + "]: ");
        int credits = creditsStr.isEmpty() ? existing.getCredits() : Integer.parseInt(creditsStr);

        Course updated = new Course(courseId, courseName, instructor, credits, existing.getMaxEnrollment());
        courseService.updateCourse(courseId, updated);
        System.out.println("Course updated successfully!");
    }

    private static void deleteCourse() {
        System.out.println("\n--- Delete Course ---");
        String courseId = getStringInput("Enter course ID to delete: ");
        courseService.deleteCourse(courseId);
        System.out.println("Course deleted successfully!");
    }

    private static void viewAvailableCourses() {
        System.out.println("\n--- Available Courses ---");
        List<Course> courses = courseService.getAvailableCourses();
        if (courses.isEmpty()) {
            System.out.println("No available courses.");
        } else {
            for (Course course : courses) {
                System.out.println("- " + course);
            }
        }
    }

    private static void enrollmentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n========== ENROLLMENT MENU ==========");
            System.out.println("1. Enroll Student in Course");
            System.out.println("2. View All Enrollments");
            System.out.println("3. View Student Enrollments");
            System.out.println("4. View Course Enrollments");
            System.out.println("5. Update Grade");
            System.out.println("6. Drop Enrollment");
            System.out.println("0. Back to Main Menu");
            System.out.println("======================================");

            int choice = getIntInput("Enter your choice: ");

            try {
                switch (choice) {
                    case 1:
                        enrollStudent();
                        break;
                    case 2:
                        viewAllEnrollments();
                        break;
                    case 3:
                        viewStudentEnrollments();
                        break;
                    case 4:
                        viewCourseEnrollments();
                        break;
                    case 5:
                        updateGrade();
                        break;
                    case 6:
                        dropEnrollment();
                        break;
                    case 0:
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void enrollStudent() throws InvalidDataException {
        System.out.println("\n--- Enroll Student ---");
        String studentId = getStringInput("Enter student ID: ");
        String courseId = getStringInput("Enter course ID: ");

        Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId);
        System.out.println("Student enrolled successfully! Enrollment ID: " + enrollment.getEnrollmentId());
    }

    private static void viewAllEnrollments() {
        System.out.println("\n--- All Enrollments ---");
        List<Enrollment> enrollments = enrollmentService.getAllEnrollments();
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found.");
        } else {
            for (Enrollment e : enrollments) {
                if (e.isActive()) {
                    System.out.println("- " + e);
                }
            }
        }
    }

    private static void viewStudentEnrollments() {
        System.out.println("\n--- Student Enrollments ---");
        String studentId = getStringInput("Enter student ID: ");
        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudent(studentId);

        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found for this student.");
        } else {
            System.out.println("Enrollments for Student " + studentId + ":");
            for (Enrollment e : enrollments) {
                System.out.println("- Course: " + e.getCourseId() + ", Grade: " + e.getGrade() +
                        ", Date: " + e.getEnrollmentDate());
            }
        }
    }

    private static void viewCourseEnrollments() {
        System.out.println("\n--- Course Enrollments ---");
        String courseId = getStringInput("Enter course ID: ");
        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByCourse(courseId);

        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found for this course.");
        } else {
            System.out.println("Enrollments for Course " + courseId + ":");
            for (Enrollment e : enrollments) {
                System.out.println("- Student: " + e.getStudentId() + ", Grade: " + e.getGrade());
            }
        }
    }

    private static void updateGrade() throws InvalidDataException {
        System.out.println("\n--- Update Grade ---");
        String studentId = getStringInput("Enter student ID: ");
        String courseId = getStringInput("Enter course ID: ");
        String grade = getStringInput("Enter grade (A, B, C, D, F): ");

        enrollmentService.updateGrade(studentId, courseId, grade);
        System.out.println("Grade updated successfully!");
    }

    private static void dropEnrollment() throws InvalidDataException {
        System.out.println("\n--- Drop Enrollment ---");
        String studentId = getStringInput("Enter student ID: ");
        String courseId = getStringInput("Enter course ID: ");

        enrollmentService.dropEnrollment(studentId, courseId);
        System.out.println("Enrollment dropped successfully!");
    }

    private static void aiFeaturesMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n========== AI FEATURES MENU ==========");
            System.out.println("1. Auto-Grade Assignment");
            System.out.println("2. Get Course Recommendations");
            System.out.println("3. Analyze Student Feedback");
            System.out.println("4. Predict Student Performance");
            System.out.println("5. Identify Struggling Students");
            System.out.println("0. Back to Main Menu");
            System.out.println("=======================================");

            int choice = getIntInput("Enter your choice: ");

            try {
                switch (choice) {
                    case 1:
                        autoGradeAssignment();
                        break;
                    case 2:
                        getCourseRecommendations();
                        break;
                    case 3:
                        analyzeFeedback();
                        break;
                    case 4:
                        predictPerformance();
                        break;
                    case 5:
                        identifyStrugglingStudents();
                        break;
                    case 0:
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void autoGradeAssignment() {
        System.out.println("\n--- Auto-Grade Assignment ---");
        String assignmentText = getStringInput("Enter assignment text: ");
        double grade = AIHelper.autoGradeAssignment(assignmentText);
        System.out.println("Auto-graded score: " + String.format("%.2f", grade) + " / 4.0");
    }

    private static void getCourseRecommendations() throws StudentNotFoundException {
        System.out.println("\n--- Course Recommendations ---");
        String studentId = getStringInput("Enter student ID: ");
        Student student = studentService.getStudentById(studentId);

        List<String> availableCourses = courseService.getAllCourses().stream()
                .map(Course::getCourseName)
                .toList();

        List<String> recommendations = AIHelper.recommendCourses(student, availableCourses);

        if (recommendations.isEmpty()) {
            System.out.println("No specific recommendations at this time.");
        } else {
            System.out.println("Recommended courses for " + student.getName() + ":");
            for (String course : recommendations) {
                System.out.println("- " + course);
            }
        }
    }

    private static void analyzeFeedback() {
        System.out.println("\n--- Analyze Feedback ---");
        String feedback = getStringInput("Enter student feedback: ");
        double sentiment = AIHelper.analyzeSentiment(feedback);
        String description = AIHelper.getSentimentDescription(sentiment);

        System.out.println("Sentiment Score: " + String.format("%.2f", sentiment));
        System.out.println("Sentiment: " + description);
    }

    private static void predictPerformance() throws StudentNotFoundException {
        System.out.println("\n--- Predict Performance ---");
        String studentId = getStringInput("Enter student ID: ");
        Student student = studentService.getStudentById(studentId);

        double attendance = getDoubleInput("Enter attendance percentage (0-100): ");
        double predictedGpa = AIHelper.predictPerformance(attendance, student.getGpa());

        System.out.println("Current GPA: " + student.getGpa());
        System.out.println("Predicted Final GPA: " + String.format("%.2f", predictedGpa));
    }

    private static void identifyStrugglingStudents() {
        System.out.println("\n--- Struggling Students ---");
        List<Student> students = studentService.getAllStudents();
        int strugglingCount = 0;

        for (Student student : students) {
            // Assume 80% attendance for demo (in real app, this would come from attendance records)
            double attendance = 80.0;
            if (AIHelper.isStudentStruggling(student.getGpa(), attendance)) {
                System.out.println("- " + student.getName() + " (ID: " + student.getStudentId() +
                        ", GPA: " + student.getGpa() + ")");
                strugglingCount++;
            }
        }

        if (strugglingCount == 0) {
            System.out.println("No struggling students identified.");
        } else {
            System.out.println("Total struggling students: " + strugglingCount);
        }
    }

    private static void viewReports() {
        System.out.println("\n========== REPORTS ==========");
        System.out.println("Total Students: " + studentService.getTotalStudents());
        System.out.println("Total Courses: " + courseService.getTotalCourses());
        System.out.println("Total Enrollments: " + enrollmentService.getTotalEnrollments());
        System.out.println("Average GPA: " + String.format("%.2f", studentService.getAverageGpa()));
        System.out.println("==============================");
    }

    // Helper methods for input
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
}
