package com.airtribe.studentmanagement.service;

import com.airtribe.studentmanagement.entity.Student;
import com.airtribe.studentmanagement.entity.GraduateStudent;
import com.airtribe.studentmanagement.exception.StudentNotFoundException;
import com.airtribe.studentmanagement.exception.InvalidDataException;
import com.airtribe.studentmanagement.util.InputValidator;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service class for Student management operations
 * Demonstrates CRUD operations and business logic
 * Uses Java Streams for data processing (Java 8+)
 */
public class StudentService {
    // Using ArrayList for dynamic data management
    private List<Student> students;

    // Singleton pattern for service instance
    private static StudentService instance;

    // Private constructor for singleton
    private StudentService() {
        this.students = new ArrayList<>();
    }

    // Singleton getInstance method
    public static synchronized StudentService getInstance() {
        if (instance == null) {
            instance = new StudentService();
        }
        return instance;
    }

    /**
     * Add a new student (CREATE operation)
     */
    public void addStudent(Student student) throws InvalidDataException {
        if (student == null) {
            throw new InvalidDataException("Student cannot be null");
        }

        // Validate student data
        InputValidator.validateStudentId(student.getStudentId());
        InputValidator.validateEmail(student.getEmail());
        InputValidator.validateAge(student.getAge());
        InputValidator.validateGpa(student.getGpa());

        // Check for duplicate student ID
        if (findStudentById(student.getStudentId()) != null) {
            throw new InvalidDataException("Student with ID " + student.getStudentId() + " already exists");
        }

        students.add(student);
    }

    /**
     * Get all students (READ operation)
     */
    public List<Student> getAllStudents() {
        return new ArrayList<>(students); // Return copy for encapsulation
    }

    /**
     * Find student by ID
     */
    public Student findStudentById(String studentId) {
        if (studentId == null) {
            return null;
        }

        // Using Java Streams for filtering (Java 8+)
        return students.stream()
                .filter(s -> s.getStudentId().equals(studentId))
                .findFirst()
                .orElse(null);
    }

    /**
     * Find student by ID or throw exception
     */
    public Student getStudentById(String studentId) throws StudentNotFoundException {
        Student student = findStudentById(studentId);
        if (student == null) {
            throw new StudentNotFoundException("Student not found with ID: " + studentId, studentId);
        }
        return student;
    }

    /**
     * Search students by name or ID
     */
    public List<Student> searchStudents(String searchTerm) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return new ArrayList<>();
        }

        // Using Java Streams and interface method (polymorphism)
        return students.stream()
                .filter(s -> s.matches(searchTerm))
                .collect(Collectors.toList());
    }

    /**
     * Update student information (UPDATE operation)
     */
    public void updateStudent(String studentId, Student updatedStudent)
            throws StudentNotFoundException, InvalidDataException {
        Student existingStudent = getStudentById(studentId);

        // Validate updated data
        if (updatedStudent.getEmail() != null) {
            InputValidator.validateEmail(updatedStudent.getEmail());
        }
        if (updatedStudent.getAge() > 0) {
            InputValidator.validateAge(updatedStudent.getAge());
        }
        if (updatedStudent.getGpa() >= 0) {
            InputValidator.validateGpa(updatedStudent.getGpa());
        }

        // Update fields
        int index = students.indexOf(existingStudent);
        if (index != -1) {
            students.set(index, updatedStudent);
        }
    }

    /**
     * Delete a student (DELETE operation)
     */
    public void deleteStudent(String studentId) throws StudentNotFoundException {
        Student student = getStudentById(studentId);
        students.remove(student);
    }

    /**
     * Get students by major
     */
    public List<Student> getStudentsByMajor(String major) {
        if (major == null) {
            return new ArrayList<>();
        }

        return students.stream()
                .filter(s -> s.getMajor().equalsIgnoreCase(major))
                .collect(Collectors.toList());
    }

    /**
     * Get students with GPA above threshold
     */
    public List<Student> getHighPerformingStudents(double gpaThreshold) {
        return students.stream()
                .filter(s -> s.getGpa() >= gpaThreshold)
                .collect(Collectors.toList());
    }

    /**
     * Get all graduate students (demonstrating instanceof and polymorphism)
     */
    public List<GraduateStudent> getGraduateStudents() {
        return students.stream()
                .filter(s -> s instanceof GraduateStudent)
                .map(s -> (GraduateStudent) s)
                .collect(Collectors.toList());
    }

    /**
     * Calculate average GPA of all students
     */
    public double getAverageGpa() {
        if (students.isEmpty()) {
            return 0.0;
        }

        return students.stream()
                .mapToDouble(Student::getGpa)
                .average()
                .orElse(0.0);
    }

    /**
     * Get total number of students
     */
    public int getTotalStudents() {
        return students.size();
    }

    /**
     * Clear all students (for testing/reset)
     */
    public void clearAll() {
        students.clear();
    }

    /**
     * Load students from list (for file I/O)
     */
    public void loadStudents(List<Student> studentsToLoad) {
        if (studentsToLoad != null) {
            this.students.clear();
            this.students.addAll(studentsToLoad);
        }
    }
}
