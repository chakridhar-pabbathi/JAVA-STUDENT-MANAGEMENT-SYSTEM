package com.airtribe.studentmanagement;

import com.airtribe.studentmanagement.entity.Student;
import com.airtribe.studentmanagement.entity.GraduateStudent;
import com.airtribe.studentmanagement.entity.Course;
import com.airtribe.studentmanagement.service.StudentService;
import com.airtribe.studentmanagement.service.CourseService;
import com.airtribe.studentmanagement.service.EnrollmentService;
import com.airtribe.studentmanagement.util.AIHelper;
import com.airtribe.studentmanagement.exception.InvalidDataException;

/**
 * Demo class to show system output without requiring interactive input
 */
public class SystemDemo {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  Student Management System - Demo");
        System.out.println("========================================\n");

        StudentService studentService = StudentService.getInstance();
        CourseService courseService = CourseService.getInstance();
        EnrollmentService enrollmentService = EnrollmentService.getInstance();

        try {
            // Demo 1: Add Students
            System.out.println("1. Adding Students...");
            Student student1 = new Student("John Doe", 20, "john@example.com", "STU001", "Computer Science", 3.5);
            Student student2 = new Student("Jane Smith", 21, "jane@example.com", "STU002", "Mathematics", 3.8);
            GraduateStudent grad1 = new GraduateStudent("Dr. Alice Brown", 28, "alice@example.com",
                    "GRAD001", "Computer Science", 3.9, "Machine Learning", "Dr. Johnson");

            studentService.addStudent(student1);
            studentService.addStudent(student2);
            studentService.addStudent(grad1);
            System.out.println("   ✓ Added 3 students (2 regular, 1 graduate)");
            System.out.println("   Total students: " + studentService.getTotalStudents() + "\n");

            // Demo 2: Add Courses
            System.out.println("2. Adding Courses...");
            Course course1 = new Course("CS101", "Introduction to Programming", "Prof. Smith", 3, 30);
            Course course2 = new Course("CS201", "Data Structures", "Prof. Johnson", 4, 25);
            Course course3 = new Course("MATH101", "Calculus I", "Prof. Williams", 4, 40);

            courseService.addCourse(course1);
            courseService.addCourse(course2);
            courseService.addCourse(course3);
            System.out.println("   ✓ Added 3 courses");
            System.out.println("   Total courses: " + courseService.getTotalCourses() + "\n");

            // Demo 3: Enrollments
            System.out.println("3. Creating Enrollments...");
            enrollmentService.enrollStudent("STU001", "CS101");
            enrollmentService.enrollStudent("STU001", "CS201");
            enrollmentService.enrollStudent("STU002", "MATH101");
            enrollmentService.enrollStudent("GRAD001", "CS201");
            System.out.println("   ✓ Created 4 enrollments\n");

            // Demo 4: Update Grades
            System.out.println("4. Updating Grades...");
            enrollmentService.updateGrade("STU001", "CS101", "A");
            enrollmentService.updateGrade("STU001", "CS201", "B");
            enrollmentService.updateGrade("STU002", "MATH101", "A");
            System.out.println("   ✓ Updated grades\n");

            // Demo 5: Search Functionality
            System.out.println("5. Search Functionality...");
            var searchResults = studentService.searchStudents("John");
            System.out.println("   Search for 'John': Found " + searchResults.size() + " student(s)");
            for (Student s : searchResults) {
                System.out.println("     - " + s.getName() + " (ID: " + s.getStudentId() + ")");
            }
            System.out.println();

            // Demo 6: Statistics
            System.out.println("6. System Statistics...");
            System.out.println("   Total Students: " + studentService.getTotalStudents());
            System.out.println("   Total Courses: " + courseService.getTotalCourses());
            System.out.println("   Total Enrollments: " + enrollmentService.getTotalEnrollments());
            System.out.println("   Average GPA: " + String.format("%.2f", studentService.getAverageGpa()));
            System.out.println();

            // Demo 7: AI Features
            System.out.println("7. AI Features Demo...");

            // Auto-grading
            String assignment = "Excellent work on the assignment. Outstanding analysis and clear explanations.";
            double autoGrade = AIHelper.autoGradeAssignment(assignment);
            System.out.println("   Auto-Grading:");
            System.out.println("     Assignment text: \"" + assignment.substring(0, 30) + "...\"");
            System.out.println("     Auto-graded score: " + String.format("%.2f", autoGrade) + " / 4.0");

            // Sentiment Analysis
            String feedback = "Great course! Very helpful and clear explanations. I really enjoyed it.";
            double sentiment = AIHelper.analyzeSentiment(feedback);
            System.out.println("   Sentiment Analysis:");
            System.out.println("     Feedback: \"" + feedback.substring(0, 40) + "...\"");
            System.out.println("     Sentiment: " + AIHelper.getSentimentDescription(sentiment) +
                    " (Score: " + String.format("%.2f", sentiment) + ")");

            // Performance Prediction
            double predictedGpa = AIHelper.predictPerformance(95.0, 3.5);
            System.out.println("   Performance Prediction:");
            System.out.println("     Current GPA: 3.50, Attendance: 95%");
            System.out.println("     Predicted Final GPA: " + String.format("%.2f", predictedGpa));
            System.out.println();

            // Demo 8: Display Student Info
            System.out.println("8. Student Information Display...");
            System.out.println("   Student Details:");
            student1.displayInfo();
            System.out.println();

            System.out.println("   Graduate Student Details:");
            grad1.displayInfo();
            System.out.println();

            // Demo 9: Interface Demonstrations
            System.out.println("9. Interface Demonstrations...");
            System.out.println("   Gradeable Interface:");
            System.out.println("     Student " + student1.getName() + ":");
            System.out.println("       - GPA: " + student1.calculateGrade());
            System.out.println("       - Grade Level: " + student1.getGradeLevel());
            System.out.println("       - Is Passing: " + student1.isPassing());
            System.out.println("       - Grade Category: " + student1.getGradeCategory());
            System.out.println();

            System.out.println("========================================");
            System.out.println("Demo completed successfully!");
            System.out.println("========================================");
            System.out.println("\nTo use the interactive menu, run:");
            System.out.println("  java -cp out com.airtripe.studentmanagement.Main");

        } catch (InvalidDataException e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}


