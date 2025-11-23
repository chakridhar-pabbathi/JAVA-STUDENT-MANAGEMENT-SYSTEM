package com.airtribe.studentmanagement.service;

import com.airtribe.studentmanagement.entity.Enrollment;
import com.airtribe.studentmanagement.entity.Student;
import com.airtribe.studentmanagement.entity.Course;
import com.airtribe.studentmanagement.exception.InvalidDataException;
import com.airtribe.studentmanagement.service.CourseService;
import com.airtribe.studentmanagement.service.StudentService;
import com.airtribe.studentmanagement.util.InputValidator;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service class for Enrollment management
 * Handles student-course enrollment relationships
 */
public class EnrollmentService {
    private List<Enrollment> enrollments;
    private StudentService studentService;
    private CourseService courseService;

    // Singleton pattern
    private static EnrollmentService instance;

    private EnrollmentService() {
        this.enrollments = new ArrayList<>();
        this.studentService = StudentService.getInstance();
        this.courseService = CourseService.getInstance();
    }

    public static synchronized EnrollmentService getInstance() {
        if (instance == null) {
            instance = new EnrollmentService();
        }
        return instance;
    }

    /**
     * Enroll a student in a course (CREATE)
     */
    public Enrollment enrollStudent(String studentId, String courseId) throws InvalidDataException {
        // Validate student exists
        Student student = studentService.findStudentById(studentId);
        if (student == null) {
            throw new InvalidDataException("Student not found with ID: " + studentId);
        }

        // Validate course exists
        Course course = courseService.findCourseById(courseId);
        if (course == null) {
            throw new InvalidDataException("Course not found with ID: " + courseId);
        }

        // Check if already enrolled
        if (isEnrolled(studentId, courseId)) {
            throw new InvalidDataException("Student is already enrolled in this course");
        }

        // Check if course has available seats
        if (!course.hasAvailableSeats()) {
            throw new InvalidDataException("Course is full");
        }

        // Create enrollment
        Enrollment enrollment = new Enrollment(studentId, courseId);
        enrollments.add(enrollment);

        // Update course enrollment count
        course.enrollStudent();

        // Add course to student's enrolled courses
        student.enrollInCourse(courseId);

        return enrollment;
    }

    /**
     * Get all enrollments (READ)
     */
    public List<Enrollment> getAllEnrollments() {
        return new ArrayList<>(enrollments);
    }

    /**
     * Get enrollments for a specific student
     */
    public List<Enrollment> getEnrollmentsByStudent(String studentId) {
        if (studentId == null) {
            return new ArrayList<>();
        }

        return enrollments.stream()
                .filter(e -> e.getStudentId().equals(studentId) && e.isActive())
                .collect(Collectors.toList());
    }

    /**
     * Get enrollments for a specific course
     */
    public List<Enrollment> getEnrollmentsByCourse(String courseId) {
        if (courseId == null) {
            return new ArrayList<>();
        }

        return enrollments.stream()
                .filter(e -> e.getCourseId().equals(courseId) && e.isActive())
                .collect(Collectors.toList());
    }

    /**
     * Check if student is enrolled in course
     */
    public boolean isEnrolled(String studentId, String courseId) {
        return enrollments.stream()
                .anyMatch(e -> e.getStudentId().equals(studentId) &&
                        e.getCourseId().equals(courseId) &&
                        e.isActive());
    }

    /**
     * Drop a student from a course (DELETE)
     */
    public void dropEnrollment(String studentId, String courseId) throws InvalidDataException {
        Enrollment enrollment = enrollments.stream()
                .filter(e -> e.getStudentId().equals(studentId) &&
                        e.getCourseId().equals(courseId) &&
                        e.isActive())
                .findFirst()
                .orElse(null);

        if (enrollment == null) {
            throw new InvalidDataException("Enrollment not found");
        }

        // Mark as inactive
        enrollment.setActive(false);

        // Update course enrollment count
        Course course = courseService.findCourseById(courseId);
        if (course != null) {
            course.dropStudent();
        }

        // Remove from student's enrolled courses
        Student student = studentService.findStudentById(studentId);
        if (student != null) {
            student.dropCourse(courseId);
        }
    }

    /**
     * Update grade for an enrollment (UPDATE)
     */
    public void updateGrade(String studentId, String courseId, String grade) throws InvalidDataException {
        if (!InputValidator.isValidGrade(grade)) {
            throw new InvalidDataException("Invalid grade format. Use A, B, C, D, F, or N/A");
        }

        Enrollment enrollment = enrollments.stream()
                .filter(e -> e.getStudentId().equals(studentId) &&
                        e.getCourseId().equals(courseId) &&
                        e.isActive())
                .findFirst()
                .orElse(null);

        if (enrollment == null) {
            throw new InvalidDataException("Enrollment not found");
        }

        enrollment.setGrade(grade);
    }

    /**
     * Calculate student's GPA based on enrollments
     */
    public double calculateStudentGpa(String studentId) {
        List<Enrollment> studentEnrollments = getEnrollmentsByStudent(studentId);

        if (studentEnrollments.isEmpty()) {
            return 0.0;
        }

        double totalPoints = studentEnrollments.stream()
                .mapToDouble(Enrollment::getGradePoints)
                .sum();

        return totalPoints / studentEnrollments.size();
    }

    /**
     * Get total number of enrollments
     */
    public int getTotalEnrollments() {
        return enrollments.size();
    }

    /**
     * Clear all enrollments
     */
    public void clearAll() {
        enrollments.clear();
    }

    /**
     * Load enrollments from list (for file I/O)
     */
    public void loadEnrollments(List<Enrollment> enrollmentsToLoad) {
        if (enrollmentsToLoad != null) {
            this.enrollments.clear();
            this.enrollments.addAll(enrollmentsToLoad);
        }
    }
}
