package com.airtribe.studentmanagement.entity;

import com.airtribe.studentmanagement.interface_.Gradeable;
import com.airtribe.studentmanagement.interface_.Searchable;
import java.util.ArrayList;
import java.util.List;

/**
 * Student class demonstrating inheritance from Person
 * Implements interfaces for searchable and gradeable functionality
 */
public class Student extends Person implements Searchable, Gradeable {
    private static final long serialVersionUID = 1L;
    // Private attributes (encapsulation)
    private String studentId;
    private String major;
    private double gpa;
    private List<String> enrolledCourses;

    // Static variable for student count
    private static int studentCount = 0;

    // Default constructor with constructor chaining
    public Student() {
        super(); // Calls Person's default constructor
        this.enrolledCourses = new ArrayList<>();
        studentCount++;
    }

    // Parameterized constructor
    public Student(String name, int age, String email, String studentId, String major) {
        super(name, age, email); // Constructor chaining using super()
        this.studentId = studentId;
        this.major = major;
        this.gpa = 0.0;
        this.enrolledCourses = new ArrayList<>();
        studentCount++;
    }

    // Copy constructor
    public Student(Student other) {
        super(other); // Calls Person's copy constructor
        this.studentId = other.studentId;
        this.major = other.major;
        this.gpa = other.gpa;
        this.enrolledCourses = new ArrayList<>(other.enrolledCourses);
        studentCount++;
    }

    // Constructor overloading - with GPA
    public Student(String name, int age, String email, String studentId, String major, double gpa) {
        this(name, age, email, studentId, major); // Constructor chaining using this()
        this.gpa = gpa;
    }

    // Getter methods
    public String getStudentId() {
        return studentId;
    }

    public String getMajor() {
        return major;
    }

    public double getGpa() {
        return gpa;
    }

    public List<String> getEnrolledCourses() {
        return new ArrayList<>(enrolledCourses); // Return copy for encapsulation
    }

    public static int getStudentCount() {
        return studentCount;
    }

    // Setter methods
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        }
    }

    // Method to enroll in a course
    public void enrollInCourse(String courseId) {
        if (courseId != null && !enrolledCourses.contains(courseId)) {
            enrolledCourses.add(courseId);
        }
    }

    // Method to drop a course
    public void dropCourse(String courseId) {
        enrolledCourses.remove(courseId);
    }

    // Method overriding from Person class (polymorphism)
    @Override
    public void displayInfo() {
        super.displayInfo(); // Call parent class method
        System.out.println("Student ID: " + studentId);
        System.out.println("Major: " + major);
        System.out.println("GPA: " + gpa);
        System.out.println("Enrolled Courses: " + enrolledCourses.size());
    }

    // Implementation of Searchable interface
    @Override
    public boolean matches(String searchTerm) {
        if (searchTerm == null) return false;
        String lowerSearch = searchTerm.toLowerCase();
        return studentId.toLowerCase().contains(lowerSearch) ||
                getName().toLowerCase().contains(lowerSearch) ||
                major.toLowerCase().contains(lowerSearch);
    }

    // Implementation of Gradeable interface
    @Override
    public double calculateGrade() {
        return gpa;
    }

    @Override
    public String getGradeLevel() {
        if (gpa >= 3.5) return "Excellent";
        if (gpa >= 3.0) return "Good";
        if (gpa >= 2.0) return "Average";
        return "Needs Improvement";
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", name='" + getName() + '\'' +
                ", major='" + major + '\'' +
                ", gpa=" + gpa +
                ", age=" + getAge() +
                '}';
    }
}
