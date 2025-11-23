package com.airtribe.studentmanagement.exception;

/**
 * Custom exception for invalid data input
 * Demonstrates custom exception handling
 */
public class InvalidDataException extends Exception {
    private String fieldName;

    // Default constructor
    public InvalidDataException() {
        super("Invalid data provided");
    }

    // Constructor with message
    public InvalidDataException(String message) {
        super(message);
    }

    // Constructor with message and field name
    public InvalidDataException(String message, String fieldName) {
        super(message);
        this.fieldName = fieldName;
    }

    // Constructor with message and cause
    public InvalidDataException(String message, Throwable cause) {
        super(message, cause);
    }

    public String getFieldName() {
        return fieldName;
    }

    @Override
    public String toString() {
        if (fieldName != null) {
            return "InvalidDataException: " + getMessage() + " (Field: " + fieldName + ")";
        }
        return "InvalidDataException: " + getMessage();
    }
}
