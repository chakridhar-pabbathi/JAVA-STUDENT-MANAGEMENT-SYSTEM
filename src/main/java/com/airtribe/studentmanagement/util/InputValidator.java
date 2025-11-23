package com.airtribe.studentmanagement.util;

import com.airtribe.studentmanagement.exception.InvalidDataException;

/**
 * Utility class for input validation
 * Demonstrates static methods and utility class pattern
 */
public class InputValidator {

    // Private constructor to prevent instantiation (utility class pattern)
    private InputValidator() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }

    /**
     * Validates email format
     */
    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return email.contains("@") && email.contains(".") && email.length() > 5;
    }

    /**
     * Validates student ID format
     */
    public static boolean isValidStudentId(String studentId) {
        if (studentId == null || studentId.trim().isEmpty()) {
            return false;
        }
        // Student ID should be alphanumeric and at least 3 characters
        return studentId.matches("^[A-Za-z0-9]{3,}$");
    }

    /**
     * Validates age range
     */
    public static boolean isValidAge(int age) {
        return age > 0 && age < 150;
    }

    /**
     * Validates GPA range
     */
    public static boolean isValidGpa(double gpa) {
        return gpa >= 0.0 && gpa <= 4.0;
    }

    /**
     * Validates name (non-empty, reasonable length)
     */
    public static boolean isValidName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        return name.trim().length() >= 2 && name.trim().length() <= 100;
    }

    /**
     * Validates course ID format
     */
    public static boolean isValidCourseId(String courseId) {
        if (courseId == null || courseId.trim().isEmpty()) {
            return false;
        }
        // Course ID should be alphanumeric
        return courseId.matches("^[A-Za-z0-9]{2,}$");
    }

    /**
     * Validates grade format (A, B, C, D, F)
     */
    public static boolean isValidGrade(String grade) {
        if (grade == null) {
            return false;
        }
        String upperGrade = grade.toUpperCase().trim();
        return upperGrade.matches("^[A-F]$") || upperGrade.equals("N/A");
    }

    /**
     * Validates and throws exception if email is invalid
     */
    public static void validateEmail(String email) throws InvalidDataException {
        if (!isValidEmail(email)) {
            throw new InvalidDataException("Invalid email format", "email");
        }
    }

    /**
     * Validates and throws exception if student ID is invalid
     */
    public static void validateStudentId(String studentId) throws InvalidDataException {
        if (!isValidStudentId(studentId)) {
            throw new InvalidDataException("Invalid student ID format", "studentId");
        }
    }

    /**
     * Validates and throws exception if age is invalid
     */
    public static void validateAge(int age) throws InvalidDataException {
        if (!isValidAge(age)) {
            throw new InvalidDataException("Age must be between 1 and 149", "age");
        }
    }

    /**
     * Validates and throws exception if GPA is invalid
     */
    public static void validateGpa(double gpa) throws InvalidDataException {
        if (!isValidGpa(gpa)) {
            throw new InvalidDataException("GPA must be between 0.0 and 4.0", "gpa");
        }
    }

    /**
     * Validates and throws exception if course ID is invalid
     */
    public static void validateCourseId(String courseId) throws InvalidDataException {
        if (!isValidCourseId(courseId)) {
            throw new InvalidDataException("Invalid course ID format", "courseId");
        }
    }

    /**
     * Sanitizes input string (removes leading/trailing whitespace)
     */
    public static String sanitize(String input) {
        if (input == null) {
            return "";
        }
        return input.trim();
    }
}
