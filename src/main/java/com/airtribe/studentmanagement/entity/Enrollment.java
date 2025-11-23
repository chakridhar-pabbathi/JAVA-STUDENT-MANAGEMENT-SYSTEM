package com.airtribe.studentmanagement.entity;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Enrollment entity representing the relationship between Student and Course
 * Demonstrates composition and association
 */
public class Enrollment implements Serializable {

    private static final long serialVersionUID = 1L;

    // Private attributes
    private String enrollmentId;
    private String studentId;
    private String courseId;
    private LocalDate enrollmentDate;
    private String grade;
    private boolean isActive;

    // Static variable for enrollment count
    private static int enrollmentCount = 0;

    // Default constructor
    public Enrollment() {
        this.enrollmentDate = LocalDate.now();
        this.isActive = true;
        this.grade = "N/A";
        enrollmentCount++;
    }

    // Parameterized constructor (studentId + courseId)
    public Enrollment(String studentId, String courseId) {
        this.enrollmentId = generateEnrollmentId();
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrollmentDate = LocalDate.now();
        this.isActive = true;
        this.grade = "N/A";
        enrollmentCount++;
    }

    // Constructor with grade
    public Enrollment(String studentId, String courseId, String grade) {
        this(studentId, courseId); // Constructor chaining
        this.grade = grade;
    }

    // Generate unique enrollment ID
    private String generateEnrollmentId() {
        return "ENR" + System.currentTimeMillis();
    }

    // Getter methods
    public String getEnrollmentId() {
        return enrollmentId;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getCourseId() {
        return courseId;
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    public String getGrade() {
        return grade;
    }

    public boolean isActive() {
        return isActive;
    }

    public static int getEnrollmentCount() {
        return enrollmentCount;
    }

    // Setter methods
    public void setEnrollmentId(String enrollmentId) {
        this.enrollmentId = enrollmentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setEnrollmentDate(LocalDate enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    // Convert grade letter to grade points (for GPA)
    public double getGradePoints() {
        if (grade == null || grade.equalsIgnoreCase("N/A")) {
            return 0.0;
        }
        switch (grade.toUpperCase()) {
            case "A": return 4.0;
            case "B": return 3.0;
            case "C": return 2.0;
            case "D": return 1.0;
            case "F": return 0.0;
            default:  return 0.0;
        }
    }

    @Override
    public String toString() {
        return "Enrollment{" +
                "enrollmentId='" + enrollmentId + '\'' +
                ", studentId='" + studentId + '\'' +
                ", courseId='" + courseId + '\'' +
                ", enrollmentDate=" + enrollmentDate +
                ", grade='" + grade + '\'' +
                ", isActive=" + isActive +
                '}';
    }
}
