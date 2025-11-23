package com.airtribe.studentmanagement.interface_;

/**
 * Gradeable interface demonstrating interface with default methods (Java 8+)
 * Classes implementing this can calculate grades
 */
public interface Gradeable {
    /**
     * Calculates the grade/GPA
     * @return the calculated grade value
     */
    double calculateGrade();

    /**
     * Gets the grade level description
     * @return grade level string
     */
    String getGradeLevel();

    // Default method (Java 8+ feature)
    default boolean isPassing() {
        return calculateGrade() >= 2.0;
    }

    // Default method for grade category
    default String getGradeCategory() {
        double grade = calculateGrade();
        if (grade >= 3.5) return "Honors";
        if (grade >= 2.0) return "Passing";
        return "Failing";
    }
}
