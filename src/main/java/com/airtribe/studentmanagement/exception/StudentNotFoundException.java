package com.airtribe.studentmanagement.exception;

/**
 * Custom exception for when a student is not found
 * Demonstrates custom exception handling
 */
public class StudentNotFoundException extends Exception {
    private String studentId;

    // Default constructor
    public StudentNotFoundException() {
        super("Student not found");
    }

    // Constructor with message
    public StudentNotFoundException(String message) {
        super(message);
    }

    // Constructor with message and student ID
    public StudentNotFoundException(String message, String studentId) {
        super(message);
        this.studentId = studentId;
    }

    // Constructor with message and cause
    public StudentNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public String getStudentId() {
        return studentId;
    }

    @Override
    public String toString() {
        if (studentId != null) {
            return "StudentNotFoundException: " + getMessage() + " (Student ID: " + studentId + ")";
        }
        return "StudentNotFoundException: " + getMessage();
    }
}
