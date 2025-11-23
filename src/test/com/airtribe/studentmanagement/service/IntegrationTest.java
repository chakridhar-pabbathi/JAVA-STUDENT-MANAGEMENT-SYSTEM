package com.airtribe.studentmanagement.service;

import com.airtribe.studentmanagement.entity.Student;
import com.airtribe.studentmanagement.entity.GraduateStudent;
import com.airtribe.studentmanagement.entity.Course;
import com.airtribe.studentmanagement.entity.Enrollment;
import com.airtribe.studentmanagement.service.StudentService;
import com.airtribe.studentmanagement.service.CourseService;
import com.airtribe.studentmanagement.service.EnrollmentService;
import com.airtribe.studentmanagement.exception.StudentNotFoundException;
import com.airtribe.studentmanagement.exception.InvalidDataException;
import com.airtribe.studentmanagement.util.AIHelper;
import com.airtribe.studentmanagement.util.FileManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

/**
 * Integration Test class for Student Management System
 * Tests interactions between multiple services and components
 * Demonstrates integration testing
 * Note: Requires JUnit 5 (Jupiter) to run
 */
@DisplayName("Integration Tests for Student Management System")
public class IntegrationTest {

    private StudentService studentService;
    private CourseService courseService;
    private EnrollmentService enrollmentService;

    @BeforeEach
    public void setUp() {
        // Initialize all services (integration testing requires multiple services)
        studentService = StudentService.getInstance();
        courseService = CourseService.getInstance();
        enrollmentService = EnrollmentService.getInstance();

        // Clear all data before each test
        studentService.clearAll();
        courseService.clearAll();
        enrollmentService.clearAll();
    }

    @Test
    @DisplayName("Test complete student enrollment workflow")
    public void testCompleteEnrollmentWorkflow() throws InvalidDataException {
        // Arrange: Create student and course
        Student student = new Student("John Doe", 20, "john@example.com", "STU001", "Computer Science", 3.5);
        Course course = new Course("CS101", "Introduction to Programming", "Prof. Smith", 3, 30);

        // Act: Add student and course, then enroll
        studentService.addStudent(student);
        courseService.addCourse(course);
        Enrollment enrollment = enrollmentService.enrollStudent("STU001", "CS101");

        // Assert: Verify complete integration
        assertNotNull(enrollment);
        assertEquals("STU001", enrollment.getStudentId());
        assertEquals("CS101", enrollment.getCourseId());
        assertTrue(enrollment.isActive());

        // Verify student has course in enrolled list
        Student enrolledStudent = studentService.findStudentById("STU001");
        assertTrue(enrolledStudent.getEnrolledCourses().contains("CS101"));

        // Verify course enrollment count increased
        Course enrolledCourse = courseService.findCourseById("CS101");
        assertEquals(1, enrolledCourse.getCurrentEnrollment());
    }

    @Test
    @DisplayName("Test enrollment affects multiple services simultaneously")
    public void testEnrollmentAffectsMultipleServices() throws InvalidDataException {
        // Arrange: Setup multiple students and courses
        Student student1 = new Student("Alice", 20, "alice@example.com", "STU001", "CS", 3.8);
        Student student2 = new Student("Bob", 21, "bob@example.com", "STU002", "CS", 3.5);
        Course course = new Course("CS101", "Programming", "Prof. X", 3, 2);

        studentService.addStudent(student1);
        studentService.addStudent(student2);
        courseService.addCourse(course);

        // Act: Enroll both students
        enrollmentService.enrollStudent("STU001", "CS101");
        enrollmentService.enrollStudent("STU002", "CS101");

        // Assert: Verify integration across services
        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByCourse("CS101");
        assertEquals(2, enrollments.size());

        Course updatedCourse = courseService.findCourseById("CS101");
        assertEquals(2, updatedCourse.getCurrentEnrollment());
        assertFalse(updatedCourse.hasAvailableSeats());

        Student s1 = studentService.findStudentById("STU001");
        Student s2 = studentService.findStudentById("STU002");
        assertTrue(s1.getEnrolledCourses().contains("CS101"));
        assertTrue(s2.getEnrolledCourses().contains("CS101"));
    }

    @Test
    @DisplayName("Test GPA calculation from enrollments")
    public void testGpaCalculationFromEnrollments() throws InvalidDataException {
        // Arrange: Setup student with multiple course enrollments
        Student student = new Student("Charlie", 20, "charlie@example.com", "STU001", "CS", 3.0);
        Course course1 = new Course("CS101", "Programming", "Prof. A", 3, 30);
        Course course2 = new Course("CS201", "Data Structures", "Prof. B", 4, 25);
        Course course3 = new Course("MATH101", "Calculus", "Prof. C", 4, 40);

        studentService.addStudent(student);
        courseService.addCourse(course1);
        courseService.addCourse(course2);
        courseService.addCourse(course3);

        // Act: Enroll and assign grades
        enrollmentService.enrollStudent("STU001", "CS101");
        enrollmentService.enrollStudent("STU001", "CS201");
        enrollmentService.enrollStudent("STU001", "MATH101");

        enrollmentService.updateGrade("STU001", "CS101", "A"); // 4.0
        enrollmentService.updateGrade("STU001", "CS201", "B"); // 3.0
        enrollmentService.updateGrade("STU001", "MATH101", "A"); // 4.0

        // Assert: Calculate GPA from enrollments
        double calculatedGpa = enrollmentService.calculateStudentGpa("STU001");
        double expectedGpa = (4.0 + 3.0 + 4.0) / 3.0;
        assertEquals(expectedGpa, calculatedGpa, 0.01);
    }

    @Test
    @DisplayName("Test search functionality across multiple entities")
    public void testSearchAcrossMultipleEntities() throws InvalidDataException {
        // Arrange: Create various entities
        Student student1 = new Student("John Doe", 20, "john@example.com", "STU001", "Computer Science", 3.5);
        Student student2 = new Student("Jane Smith", 21, "jane@example.com", "STU002", "Mathematics", 3.8);
        Course course1 = new Course("CS101", "Introduction to Programming", "Prof. John", 3, 30);
        Course course2 = new Course("MATH101", "Calculus", "Prof. Jane", 4, 40);

        studentService.addStudent(student1);
        studentService.addStudent(student2);
        courseService.addCourse(course1);
        courseService.addCourse(course2);

        // Act: Search across different entities
        List<Student> studentResults = studentService.searchStudents("John");
        List<Course> courseResults = courseService.searchCourses("John");

        // Assert: Verify search works across entities
        assertEquals(1, studentResults.size());
        assertEquals("STU001", studentResults.get(0).getStudentId());

        assertEquals(1, courseResults.size());
        assertEquals("CS101", courseResults.get(0).getCourseId());
    }

    @Test
    @DisplayName("Test AI features integration with student data")
    public void testAIFeaturesIntegration() throws InvalidDataException {
        // Arrange: Create students with different GPAs
        Student highPerformer = new Student("Alice", 20, "alice@example.com", "STU001", "Computer Science", 3.8);
        Student averagePerformer = new Student("Bob", 21, "bob@example.com", "STU002", "Mathematics", 2.5);

        studentService.addStudent(highPerformer);
        studentService.addStudent(averagePerformer);

        List<String> availableCourses = List.of(
                "Advanced Machine Learning",
                "Introduction to Java",
                "Computer Science Fundamentals",
                "Research Methods"
        );

        // Act: Get AI recommendations
        List<String> recommendations1 = AIHelper.recommendCourses(highPerformer, availableCourses);
        List<String> recommendations2 = AIHelper.recommendCourses(averagePerformer, availableCourses);

        // Assert: Verify AI recommendations based on student performance
        assertTrue(recommendations1.contains("Advanced Machine Learning") ||
                recommendations1.contains("Research Methods") ||
                recommendations1.contains("Computer Science Fundamentals"));

        assertTrue(recommendations2.contains("Introduction to Java") ||
                recommendations2.contains("Computer Science Fundamentals"));
    }

    @Test
    @DisplayName("Test performance prediction with real student data")
    public void testPerformancePredictionIntegration() throws InvalidDataException {
        // Arrange: Create student
        Student student = new Student("Charlie", 20, "charlie@example.com", "STU001", "CS", 3.5);
        studentService.addStudent(student);

        // Act: Predict performance
        double predictedGpa = AIHelper.predictPerformance(95.0, student.getGpa());

        // Assert: Verify prediction is reasonable
        assertTrue(predictedGpa >= 0.0 && predictedGpa <= 4.0);
        assertTrue(predictedGpa >= student.getGpa() - 0.5);
    }

    @Test
    @DisplayName("Test drop enrollment affects all services")
    public void testDropEnrollmentIntegration() throws InvalidDataException {
        // Arrange: Create enrollment
        Student student = new Student("David", 20, "david@example.com", "STU001", "CS", 3.5);
        Course course = new Course("CS101", "Programming", "Prof. X", 3, 30);

        studentService.addStudent(student);
        courseService.addCourse(course);
        enrollmentService.enrollStudent("STU001", "CS101");

        // Verify initial state
        Course initialCourse = courseService.findCourseById("CS101");
        assertEquals(1, initialCourse.getCurrentEnrollment());

        // Act: Drop enrollment
        enrollmentService.dropEnrollment("STU001", "CS101");

        // Assert: Verify all services updated
        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudent("STU001");
        assertEquals(0, enrollments.size());

        Course updatedCourse = courseService.findCourseById("CS101");
        assertEquals(0, updatedCourse.getCurrentEnrollment());

        Student updatedStudent = studentService.findStudentById("STU001");
        assertFalse(updatedStudent.getEnrolledCourses().contains("CS101"));
    }

    @Test
    @DisplayName("Test graduate student specific features integration")
    public void testGraduateStudentIntegration() throws InvalidDataException {
        // Arrange: Create graduate student
        GraduateStudent gradStudent = new GraduateStudent(
                "Dr. Eve", 28, "eve@example.com", "GRAD001",
                "Computer Science", 3.9, "Machine Learning", "Dr. Supervisor"
        );

        Course course = new Course("CS501", "Advanced Research", "Dr. Supervisor", 4, 10);

        studentService.addStudent(gradStudent);
        courseService.addCourse(course);

        // Act: Enroll graduate student
        enrollmentService.enrollStudent("GRAD001", "CS501");

        // Assert: Verify graduate student specific behavior
        List<GraduateStudent> gradStudents = studentService.getGraduateStudents();
        assertEquals(1, gradStudents.size());
        assertTrue(gradStudents.get(0) instanceof GraduateStudent);

        GraduateStudent retrieved = (GraduateStudent) studentService.findStudentById("GRAD001");
        assertEquals("Machine Learning", retrieved.getResearchArea());
        assertEquals("Dr. Supervisor", retrieved.getAdvisorName());
    }

    @Test
    @DisplayName("Test system statistics across all services")
    public void testSystemStatisticsIntegration() throws InvalidDataException {
        // Arrange: Create multiple entities
        Student student1 = new Student("Alice", 20, "alice@example.com", "STU001", "CS", 3.8);
        Student student2 = new Student("Bob", 21, "bob@example.com", "STU002", "CS", 3.5);
        Course course1 = new Course("CS101", "Programming", "Prof. A", 3, 30);
        Course course2 = new Course("CS201", "Data Structures", "Prof. B", 4, 25);

        studentService.addStudent(student1);
        studentService.addStudent(student2);
        courseService.addCourse(course1);
        courseService.addCourse(course2);

        enrollmentService.enrollStudent("STU001", "CS101");
        enrollmentService.enrollStudent("STU001", "CS201");
        enrollmentService.enrollStudent("STU002", "CS101");

        // Act: Get system-wide statistics
        int totalStudents = studentService.getTotalStudents();
        int totalCourses = courseService.getTotalCourses();
        int totalEnrollments = enrollmentService.getTotalEnrollments();
        double averageGpa = studentService.getAverageGpa();

        // Assert: Verify integrated statistics
        assertEquals(2, totalStudents);
        assertEquals(2, totalCourses);
        assertEquals(3, totalEnrollments);
        assertEquals(3.65, averageGpa, 0.01); // (3.8 + 3.5) / 2
    }

    @Test
    @DisplayName("Test exception handling across service boundaries")
    public void testExceptionHandlingIntegration() {
        // Test: Try to enroll non-existent student
        assertThrows(InvalidDataException.class, () -> {
            enrollmentService.enrollStudent("NONEXISTENT", "CS101");
        });

        // Test: Try to enroll in non-existent course
        Student student = new Student("Test", 20, "test@example.com", "STU001", "CS", 3.0);
        try {
            studentService.addStudent(student);
        } catch (InvalidDataException e) {
            fail("Should not throw exception for valid student");
        }

        assertThrows(InvalidDataException.class, () -> {
            enrollmentService.enrollStudent("STU001", "NONEXISTENT");
        });
    }

    @Test
    @DisplayName("Test full student lifecycle integration")
    public void testFullStudentLifecycleIntegration() throws InvalidDataException, StudentNotFoundException {
        // 1. Create student
        Student student = new Student("New Student", 20, "new@example.com", "STU001", "CS", 3.0);
        studentService.addStudent(student);

        // 2. Add courses
        Course course1 = new Course("CS101", "Programming", "Prof. A", 3, 30);
        Course course2 = new Course("CS201", "Data Structures", "Prof. B", 4, 25);
        courseService.addCourse(course1);
        courseService.addCourse(course2);

        // 3. Enroll in courses
        enrollmentService.enrollStudent("STU001", "CS101");
        enrollmentService.enrollStudent("STU001", "CS201");

        // 4. Update grades
        enrollmentService.updateGrade("STU001", "CS101", "A");
        enrollmentService.updateGrade("STU001", "CS201", "B");

        // 5. Calculate new GPA
        double newGpa = enrollmentService.calculateStudentGpa("STU001");

        // 6. Update student GPA
        Student updatedStudent = studentService.getStudentById("STU001");
        Student newStudent = new Student(
                updatedStudent.getName(),
                updatedStudent.getAge(),
                updatedStudent.getEmail(),
                "STU001",
                updatedStudent.getMajor(),
                newGpa
        );
        studentService.updateStudent("STU001", newStudent);

        // 7. Verify final state
        Student finalStudent = studentService.getStudentById("STU001");
        assertEquals(3.5, finalStudent.getGpa(), 0.01); // (4.0 + 3.0) / 2

        // 8. Search for student
        List<Student> results = studentService.searchStudents("New Student");
        assertEquals(1, results.size());
    }
}
