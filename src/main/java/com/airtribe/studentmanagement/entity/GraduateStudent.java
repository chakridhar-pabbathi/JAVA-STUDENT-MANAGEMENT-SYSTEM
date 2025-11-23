package com.airtribe.studentmanagement.entity;

import java.util.ArrayList;
import java.util.List;

/**
 * GraduateStudent class demonstrating multilevel inheritance
 * Person → Student → GraduateStudent
 */
public class GraduateStudent extends Student {

    // Private attributes specific to graduate students
    private String researchArea;
    private String advisorName;
    private List<String> publications;
    private boolean thesisCompleted;

    // Static counter for graduate students
    private static int graduateStudentCount = 0;

    // Default constructor
    public GraduateStudent() {
        super(); // Calls Student's default constructor
        this.publications = new ArrayList<>();
        this.thesisCompleted = false;
        graduateStudentCount++;
    }

    // Parameterized constructor
    public GraduateStudent(String name, int age, String email, String studentId,
                           String major, String researchArea, String advisorName) {
        super(name, age, email, studentId, major); // Constructor chaining
        this.researchArea = researchArea;
        this.advisorName = advisorName;
        this.publications = new ArrayList<>();
        this.thesisCompleted = false;
        graduateStudentCount++;
    }

    // Constructor with GPA
    public GraduateStudent(String name, int age, String email, String studentId,
                           String major, double gpa, String researchArea, String advisorName) {
        super(name, age, email, studentId, major, gpa); // Constructor chaining
        this.researchArea = researchArea;
        this.advisorName = advisorName;
        this.publications = new ArrayList<>();
        this.thesisCompleted = false;
        graduateStudentCount++;
    }

    // Getter methods
    public String getResearchArea() {
        return researchArea;
    }

    public String getAdvisorName() {
        return advisorName;
    }

    public List<String> getPublications() {
        return new ArrayList<>(publications); // defensive copy
    }

    public boolean isThesisCompleted() {
        return thesisCompleted;
    }

    public static int getGraduateStudentCount() {
        return graduateStudentCount;
    }

    // Setter methods
    public void setResearchArea(String researchArea) {
        this.researchArea = researchArea;
    }

    public void setAdvisorName(String advisorName) {
        this.advisorName = advisorName;
    }

    public void addPublication(String publication) {
        if (publication != null && !publications.contains(publication)) {
            publications.add(publication);
        }
    }

    public void setThesisCompleted(boolean thesisCompleted) {
        this.thesisCompleted = thesisCompleted;
    }

    // Method overriding - demonstrates runtime polymorphism
    @Override
    public void displayInfo() {
        super.displayInfo(); // Call Student's displayInfo
        System.out.println("Research Area: " + researchArea);
        System.out.println("Advisor: " + advisorName);
        System.out.println("Publications: " + publications.size());
        System.out.println("Thesis Completed: " + (thesisCompleted ? "Yes" : "No"));
    }

    // Override grade-level logic for graduates
    @Override
    public String getGradeLevel() {
        double gpa = getGpa();
        if (thesisCompleted && gpa >= 3.5) return "PhD Ready";
        if (gpa >= 3.5) return "Excellent";
        if (gpa >= 3.0) return "Good";
        if (gpa >= 2.5) return "Average";
        return "Needs Improvement";
    }

    // ✔ SIMPLE & CLEAN toString()
    @Override
    public String toString() {
        return "GraduateStudent[" +
                "ID=" + getStudentId() +
                ", Name=" + getName() +
                ", ResearchArea=" + researchArea +
                ", Advisor=" + advisorName +
                ", GPA=" + getGpa() +
                ", ThesisCompleted=" + thesisCompleted +
                "]";
    }
}

