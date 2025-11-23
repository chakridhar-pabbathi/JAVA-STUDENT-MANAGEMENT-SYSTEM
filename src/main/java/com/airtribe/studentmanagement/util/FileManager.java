package com.airtribe.studentmanagement.util;

import com.airtribe.studentmanagement.entity.Student;
import com.airtribe.studentmanagement.entity.Course;
import com.airtribe.studentmanagement.entity.Enrollment;
import com.airtribe.studentmanagement.service.StudentService;
import com.airtribe.studentmanagement.service.CourseService;
import com.airtribe.studentmanagement.service.EnrollmentService;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * File Manager for data persistence
 * Demonstrates File I/O operations (bonus feature)
 * Handles saving and loading student data
 */
public class FileManager {
    private static final String DATA_DIR = "data";
    private static final String STUDENTS_FILE = DATA_DIR + "/students.dat";
    private static final String COURSES_FILE = DATA_DIR + "/courses.dat";
    private static final String ENROLLMENTS_FILE = DATA_DIR + "/enrollments.dat";

    // Private constructor (utility class)
    private FileManager() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }

    /**
     * Initialize data directory
     */
    public static void initializeDataDirectory() {
        try {
            Path dataPath = Paths.get(DATA_DIR);
            if (!Files.exists(dataPath)) {
                Files.createDirectories(dataPath);
            }
        } catch (IOException e) {
            System.err.println("Error creating data directory: " + e.getMessage());
        }
    }

    /**
     * Save students to file
     */
    public static void saveStudents(List<Student> students) {
        initializeDataDirectory();

        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(STUDENTS_FILE))) {
            oos.writeObject(students);
            System.out.println("Students saved successfully to " + STUDENTS_FILE);
        } catch (IOException e) {
            System.err.println("Error saving students: " + e.getMessage());
        }
    }

    /**
     * Load students from file
     */
    @SuppressWarnings("unchecked")
    public static List<Student> loadStudents() {
        List<Student> students = new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(STUDENTS_FILE))) {
            students = (List<Student>) ois.readObject();
            System.out.println("Students loaded successfully from " + STUDENTS_FILE);
        } catch (FileNotFoundException e) {
            System.out.println("No existing student data found. Starting fresh.");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading students: " + e.getMessage());
        }

        return students;
    }

    /**
     * Save courses to file
     */
    public static void saveCourses(List<Course> courses) {
        initializeDataDirectory();

        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(COURSES_FILE))) {
            oos.writeObject(courses);
            System.out.println("Courses saved successfully to " + COURSES_FILE);
        } catch (IOException e) {
            System.err.println("Error saving courses: " + e.getMessage());
        }
    }

    /**
     * Load courses from file
     */
    @SuppressWarnings("unchecked")
    public static List<Course> loadCourses() {
        List<Course> courses = new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(COURSES_FILE))) {
            courses = (List<Course>) ois.readObject();
            System.out.println("Courses loaded successfully from " + COURSES_FILE);
        } catch (FileNotFoundException e) {
            System.out.println("No existing course data found. Starting fresh.");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading courses: " + e.getMessage());
        }

        return courses;
    }

    /**
     * Save enrollments to file
     */
    public static void saveEnrollments(List<Enrollment> enrollments) {
        initializeDataDirectory();

        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(ENROLLMENTS_FILE))) {
            oos.writeObject(enrollments);
            System.out.println("Enrollments saved successfully to " + ENROLLMENTS_FILE);
        } catch (IOException e) {
            System.err.println("Error saving enrollments: " + e.getMessage());
        }
    }

    /**
     * Load enrollments from file
     */
    @SuppressWarnings("unchecked")
    public static List<Enrollment> loadEnrollments() {
        List<Enrollment> enrollments = new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(ENROLLMENTS_FILE))) {
            enrollments = (List<Enrollment>) ois.readObject();
            System.out.println("Enrollments loaded successfully from " + ENROLLMENTS_FILE);
        } catch (FileNotFoundException e) {
            System.out.println("No existing enrollment data found. Starting fresh.");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading enrollments: " + e.getMessage());
        }

        return enrollments;
    }

    /**
     * Save all data
     */
    public static void saveAllData() {
        StudentService studentService = StudentService.getInstance();
        CourseService courseService = CourseService.getInstance();
        EnrollmentService enrollmentService = EnrollmentService.getInstance();

        saveStudents(studentService.getAllStudents());
        saveCourses(courseService.getAllCourses());
        saveEnrollments(enrollmentService.getAllEnrollments());
    }

    /**
     * Load all data
     */
    public static void loadAllData() {
        StudentService studentService = StudentService.getInstance();
        CourseService courseService = CourseService.getInstance();
        EnrollmentService enrollmentService = EnrollmentService.getInstance();

        // Load students
        List<Student> students = loadStudents();
        studentService.loadStudents(students);

        // Load courses
        List<Course> courses = loadCourses();
        courseService.loadCourses(courses);

        // Load enrollments
        List<Enrollment> enrollments = loadEnrollments();
        enrollmentService.loadEnrollments(enrollments);
    }
}
