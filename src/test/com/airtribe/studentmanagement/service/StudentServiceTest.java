package com.airtribe.studentmanagement.service;
import com.airtribe.studentmanagement.entity.Student;
import com.airtribe.studentmanagement.entity.GraduateStudent;
import com.airtribe.studentmanagement.service.StudentService;
import com.airtribe.studentmanagement.exception.StudentNotFoundException;
import com.airtribe.studentmanagement.exception.InvalidDataException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for StudentService
 * Demonstrates unit testing
 * Note: Requires JUnit 5 (Jupiter) to run
 */
public class StudentServiceTest {
    private StudentService studentService;

    @BeforeEach
    public void setUp() {
        // Get fresh instance and clear data
        studentService = StudentService.getInstance();
        studentService.clearAll();
    }

    @Test
    public void testAddStudent() throws InvalidDataException {
        // Arrange
        Student student = new Student("John Doe", 20, "john@example.com", "STU001", "Computer Science", 3.5);

        // Act
        studentService.addStudent(student);

        // Assert
        assertEquals(1, studentService.getTotalStudents());
        assertNotNull(studentService.findStudentById("STU001"));
    }

    @Test
    public void testAddStudentDuplicateId() throws InvalidDataException {
        // Arrange
        Student student1 = new Student("John Doe", 20, "john@example.com", "STU001", "CS", 3.5);
        Student student2 = new Student("Jane Smith", 21, "jane@example.com", "STU001", "CS", 3.8);

        // Act & Assert
        studentService.addStudent(student1);
        assertThrows(InvalidDataException.class, () -> {
            studentService.addStudent(student2);
        });
    }

    @Test
    public void testFindStudentById() throws InvalidDataException {
        // Arrange
        Student student = new Student("John Doe", 20, "john@example.com", "STU001", "CS", 3.5);
        studentService.addStudent(student);

        // Act
        Student found = studentService.findStudentById("STU001");

        // Assert
        assertNotNull(found);
        assertEquals("STU001", found.getStudentId());
        assertEquals("John Doe", found.getName());
    }

    @Test
    public void testGetStudentByIdNotFound() {
        // Act & Assert
        assertThrows(StudentNotFoundException.class, () -> {
            studentService.getStudentById("NONEXISTENT");
        });
    }

    @Test
    public void testSearchStudents() throws InvalidDataException {
        // Arrange
        Student student1 = new Student("John Doe", 20, "john@example.com", "STU001", "Computer Science", 3.5);
        Student student2 = new Student("Jane Smith", 21, "jane@example.com", "STU002", "Mathematics", 3.8);
        studentService.addStudent(student1);
        studentService.addStudent(student2);

        // Act
        var results = studentService.searchStudents("John");

        // Assert
        assertEquals(1, results.size());
        assertEquals("STU001", results.get(0).getStudentId());
    }

    @Test
    public void testUpdateStudent() throws InvalidDataException, StudentNotFoundException {
        // Arrange
        Student student = new Student("John Doe", 20, "john@example.com", "STU001", "CS", 3.5);
        studentService.addStudent(student);

        // Act
        Student updated = new Student("John Updated", 21, "john.updated@example.com", "STU001", "CS", 3.7);
        studentService.updateStudent("STU001", updated);

        // Assert
        Student found = studentService.getStudentById("STU001");
        assertEquals("John Updated", found.getName());
        assertEquals(21, found.getAge());
    }

    @Test
    public void testDeleteStudent() throws InvalidDataException, StudentNotFoundException {
        // Arrange
        Student student = new Student("John Doe", 20, "john@example.com", "STU001", "CS", 3.5);
        studentService.addStudent(student);

        // Act
        studentService.deleteStudent("STU001");

        // Assert
        assertEquals(0, studentService.getTotalStudents());
        assertNull(studentService.findStudentById("STU001"));
    }

    @Test
    public void testGetStudentsByMajor() throws InvalidDataException {
        // Arrange
        Student student1 = new Student("John Doe", 20, "john@example.com", "STU001", "Computer Science", 3.5);
        Student student2 = new Student("Jane Smith", 21, "jane@example.com", "STU002", "Mathematics", 3.8);
        Student student3 = new Student("Bob Johnson", 22, "bob@example.com", "STU003", "Computer Science", 3.6);
        studentService.addStudent(student1);
        studentService.addStudent(student2);
        studentService.addStudent(student3);

        // Act
        var csStudents = studentService.getStudentsByMajor("Computer Science");

        // Assert
        assertEquals(2, csStudents.size());
    }

    @Test
    public void testGetHighPerformingStudents() throws InvalidDataException {
        // Arrange
        Student student1 = new Student("John Doe", 20, "john@example.com", "STU001", "CS", 3.8);
        Student student2 = new Student("Jane Smith", 21, "jane@example.com", "STU002", "CS", 2.5);
        Student student3 = new Student("Bob Johnson", 22, "bob@example.com", "STU003", "CS", 3.9);
        studentService.addStudent(student1);
        studentService.addStudent(student2);
        studentService.addStudent(student3);

        // Act
        var highPerformers = studentService.getHighPerformingStudents(3.5);

        // Assert
        assertEquals(2, highPerformers.size());
    }

    @Test
    public void testGetGraduateStudents() throws InvalidDataException {
        // Arrange
        Student undergrad = new Student("John Doe", 20, "john@example.com", "STU001", "CS", 3.5);
        GraduateStudent grad = new GraduateStudent("Jane Smith", 25, "jane@example.com", "GRAD001", "CS", 3.8, "AI", "Dr. Smith");
        studentService.addStudent(undergrad);
        studentService.addStudent(grad);

        // Act
        var gradStudents = studentService.getGraduateStudents();

        // Assert
        assertEquals(1, gradStudents.size());
        assertTrue(gradStudents.get(0) instanceof GraduateStudent);
    }

    @Test
    public void testGetAverageGpa() throws InvalidDataException {
        // Arrange
        Student student1 = new Student("John Doe", 20, "john@example.com", "STU001", "CS", 3.0);
        Student student2 = new Student("Jane Smith", 21, "jane@example.com", "STU002", "CS", 4.0);
        studentService.addStudent(student1);
        studentService.addStudent(student2);

        // Act
        double avgGpa = studentService.getAverageGpa();

        // Assert
        assertEquals(3.5, avgGpa, 0.01);
    }

    @Test
    public void testGetAverageGpaEmpty() {
        // Act
        double avgGpa = studentService.getAverageGpa();

        // Assert
        assertEquals(0.0, avgGpa);
    }
}



