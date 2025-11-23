package com.airtribe.studentmanagement.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Utility class for date operations
 * Demonstrates LocalDate API usage (Java 8+)
 */
public class DateUtil {

    // Private constructor (utility class pattern)
    private DateUtil() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }

    // Date formatters
    private static final DateTimeFormatter DEFAULT_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter DISPLAY_FORMATTER = DateTimeFormatter.ofPattern("MMM dd, yyyy");

    /**
     * Formats LocalDate to default string format
     */
    public static String formatDate(LocalDate date) {
        if (date == null) {
            return "N/A";
        }
        return date.format(DEFAULT_FORMATTER);
    }

    /**
     * Formats LocalDate to display format
     */
    public static String formatDateForDisplay(LocalDate date) {
        if (date == null) {
            return "N/A";
        }
        return date.format(DISPLAY_FORMATTER);
    }

    /**
     * Parses string to LocalDate
     */
    public static LocalDate parseDate(String dateString) throws DateTimeParseException {
        if (dateString == null || dateString.trim().isEmpty()) {
            return null;
        }
        return LocalDate.parse(dateString.trim(), DEFAULT_FORMATTER);
    }

    /**
     * Gets current date
     */
    public static LocalDate getCurrentDate() {
        return LocalDate.now();
    }

    /**
     * Checks if date is in the past
     */
    public static boolean isPastDate(LocalDate date) {
        if (date == null) {
            return false;
        }
        return date.isBefore(LocalDate.now());
    }

    /**
     * Checks if date is in the future
     */
    public static boolean isFutureDate(LocalDate date) {
        if (date == null) {
            return false;
        }
        return date.isAfter(LocalDate.now());
    }

    /**
     * Calculates days between two dates
     */
    public static long daysBetween(LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) {
            return 0;
        }
        return Math.abs(java.time.temporal.ChronoUnit.DAYS.between(startDate, endDate));
    }
}
