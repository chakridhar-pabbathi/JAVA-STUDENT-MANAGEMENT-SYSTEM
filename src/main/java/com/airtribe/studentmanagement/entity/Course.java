package com.airtribe.studentmanagement.entity;

import com.airtribe.studentmanagement.interface_.Searchable;
import java.io.Serializable;

/**
 * Course entity class
 * Implements Searchable interface for search functionality
 */
public class Course implements Searchable, Serializable {

    private static final long serialVersionUID = 1L;

    // Private attributes (encapsulation)
    private String courseId;
    private String courseName;
    private String instructor;
    private int credits;
    private int maxEnrollment;
    private int currentEnrollment;

    // Default constructor
    public Course() {
        this.currentEnrollment = 0;
    }

    // Parameterized constructor
    public Course(String courseId, String courseName, String instructor, int credits, int maxEnrollment) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.instructor = instructor;
        this.credits = credits;
        this.maxEnrollment = maxEnrollment;
        this.currentEnrollment = 0;
    }

    // Copy constructor
    public Course(Course other) {
        this.courseId = other.courseId;
        this.courseName = other.courseName;
        this.instructor = other.instructor;
        this.credits = other.credits;
        this.maxEnrollment = other.maxEnrollment;
        this.currentEnrollment = other.currentEnrollment;
    }

    // Getter methods
    public String getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getInstructor() {
        return instructor;
    }

    public int getCredits() {
        return credits;
    }

    public int getMaxEnrollment() {
        return maxEnrollment;
    }

    public int getCurrentEnrollment() {
        return currentEnrollment;
    }

    // Setter methods
    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public void setCredits(int credits) {
        if (credits > 0) {
            this.credits = credits;
        }
    }

    public void setMaxEnrollment(int maxEnrollment) {
        if (maxEnrollment > 0) {
            this.maxEnrollment = maxEnrollment;
        }
    }

    // Method to enroll a student
    public boolean enrollStudent() {
        if (currentEnrollment < maxEnrollment) {
            currentEnrollment++;
            return true;
        }
        return false;
    }

    // Method to drop a student
    public void dropStudent() {
        if (currentEnrollment > 0) {
            currentEnrollment--;
        }
    }

    // Check if course has available seats
    public boolean hasAvailableSeats() {
        return currentEnrollment < maxEnrollment;
    }

    // Implementation of Searchable interface (null-safe)
    @Override
    public boolean matches(String searchTerm) {
        if (searchTerm == null) return false;
        String s = searchTerm.toLowerCase();

        String id = courseId == null ? "" : courseId.toLowerCase();
        String name = courseName == null ? "" : courseName.toLowerCase();
        String inst = instructor == null ? "" : instructor.toLowerCase();

        return id.contains(s) || name.contains(s) || inst.contains(s);
    }

    @Override
    public String toString() {
        return "Course[" +
                "ID=" + courseId +
                ", Name=" + courseName +
                ", Instructor=" + instructor +
                ", Credits=" + credits +
                ", Enrollment=" + currentEnrollment + "/" + maxEnrollment +
                "]";
    }
}
