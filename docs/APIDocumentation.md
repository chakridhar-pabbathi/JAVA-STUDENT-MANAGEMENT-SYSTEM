# API Documentation

## Student Management System API

This document provides API documentation for all classes and methods in the Student Management System.

## Package: com.airtribe.studentmanagement.entity

### Class: Person

Base class demonstrating inheritance and encapsulation.

**Constructors:**
- `Person()` - Default constructor
- `Person(String name, int age, String email)` - Parameterized constructor
- `Person(Person other)` - Copy constructor

**Methods:**
- `String getName()` - Getter for name
- `int getAge()` - Getter for age
- `String getEmail()` - Getter for email
- `static int getTotalPersons()` - Get total persons created
- `void setName(String name)` - Setter for name
- `void setAge(int age)` - Setter for age
- `void setEmail(String email)` - Setter for email
- `void displayInfo()` - Display person information (can be overridden)
- `String toString()` - String representation

### Class: Student extends Person

Student class demonstrating inheritance from Person.

**Constructors:**
- `Student()` - Default constructor
- `Student(String name, int age, String email, String studentId, String major)` - Parameterized constructor
- `Student(Student other)` - Copy constructor
- `Student(String name, int age, String email, String studentId, String major, double gpa)` - Constructor with GPA

**Methods:**
- `String getStudentId()` - Get student ID
- `String getMajor()` - Get major
- `double getGpa()` - Get GPA
- `List<String> getEnrolledCourses()` - Get enrolled courses
- `static int getStudentCount()` - Get total student count
- `void setStudentId(String studentId)` - Set student ID
- `void setMajor(String major)` - Set major
- `void setGpa(double gpa)` - Set GPA (validates 0.0-4.0)
- `void enrollInCourse(String courseId)` - Enroll in a course
- `void dropCourse(String courseId)` - Drop a course
- `void displayInfo()` - Override: Display student information
- `boolean matches(String searchTerm)` - Implementation of Searchable interface
- `double calculateGrade()` - Implementation of Gradeable interface
- `String getGradeLevel()` - Get grade level description

### Class: GraduateStudent extends Student

Graduate student class demonstrating multilevel inheritance.

**Constructors:**
- `GraduateStudent()` - Default constructor
- `GraduateStudent(String name, int age, String email, String studentId, String major, String researchArea, String advisorName)` - Parameterized constructor
- `GraduateStudent(String name, int age, String email, String studentId, String major, double gpa, String researchArea, String advisorName)` - Constructor with GPA

**Methods:**
- `String getResearchArea()` - Get research area
- `String getAdvisorName()` - Get advisor name
- `List<String> getPublications()` - Get publications list
- `boolean isThesisCompleted()` - Check if thesis completed
- `static int getGraduateStudentCount()` - Get graduate student count
- `void setResearchArea(String researchArea)` - Set research area
- `void setAdvisorName(String advisorName)` - Set advisor name
- `void addPublication(String publication)` - Add a publication
- `void setThesisCompleted(boolean thesisCompleted)` - Set thesis status
- `void displayInfo()` - Override: Display graduate student information
- `String getGradeLevel()` - Override: Get grade level (includes PhD Ready)

### Class: Course

Course entity class implementing Searchable interface.

**Constructors:**
- `Course()` - Default constructor
- `Course(String courseId, String courseName, String instructor, int credits, int maxEnrollment)` - Parameterized constructor
- `Course(Course other)` - Copy constructor

**Methods:**
- `String getCourseId()` - Get course ID
- `String getCourseName()` - Get course name
- `String getInstructor()` - Get instructor name
- `int getCredits()` - Get credits
- `int getMaxEnrollment()` - Get max enrollment
- `int getCurrentEnrollment()` - Get current enrollment
- `void setCourseId(String courseId)` - Set course ID
- `void setCourseName(String courseName)` - Set course name
- `void setInstructor(String instructor)` - Set instructor
- `void setCredits(int credits)` - Set credits
- `void setMaxEnrollment(int maxEnrollment)` - Set max enrollment
- `boolean enrollStudent()` - Enroll a student (returns true if successful)
- `void dropStudent()` - Drop a student
- `boolean hasAvailableSeats()` - Check if course has available seats
- `boolean matches(String searchTerm)` - Implementation of Searchable interface

### Class: Enrollment

Enrollment entity representing Student-Course relationship.

**Constructors:**
- `Enrollment()` - Default constructor
- `Enrollment(String studentId, String courseId)` - Parameterized constructor
- `Enrollment(String studentId, String courseId, String grade)` - Constructor with grade

**Methods:**
- `String getEnrollmentId()` - Get enrollment ID
- `String getStudentId()` - Get student ID
- `String getCourseId()` - Get course ID
- `LocalDate getEnrollmentDate()` - Get enrollment date
- `String getGrade()` - Get grade
- `boolean isActive()` - Check if enrollment is active
- `static int getEnrollmentCount()` - Get total enrollment count
- `void setEnrollmentId(String enrollmentId)` - Set enrollment ID
- `void setStudentId(String studentId)` - Set student ID
- `void setCourseId(String courseId)` - Set course ID
- `void setEnrollmentDate(LocalDate enrollmentDate)` - Set enrollment date
- `void setGrade(String grade)` - Set grade
- `void setActive(boolean active)` - Set active status
- `double getGradePoints()` - Calculate GPA points from grade (A=4.0, B=3.0, etc.)

## Package: com.airtribe.studentmanagement.service

### Class: StudentService (Singleton)

Service class for student management operations.

**Methods:**
- `static StudentService getInstance()` - Get singleton instance
- `void addStudent(Student student) throws InvalidDataException` - Add a student
- `List<Student> getAllStudents()` - Get all students
- `Student findStudentById(String studentId)` - Find student by ID (returns null if not found)
- `Student getStudentById(String studentId) throws StudentNotFoundException` - Get student by ID (throws exception if not found)
- `List<Student> searchStudents(String searchTerm)` - Search students by ID, name, or major
- `void updateStudent(String studentId, Student updatedStudent) throws StudentNotFoundException, InvalidDataException` - Update student
- `void deleteStudent(String studentId) throws StudentNotFoundException` - Delete student
- `List<Student> getStudentsByMajor(String major)` - Get students by major
- `List<Student> getHighPerformingStudents(double gpaThreshold)` - Get students with GPA above threshold
- `List<GraduateStudent> getGraduateStudents()` - Get all graduate students
- `double getAverageGpa()` - Calculate average GPA of all students
- `int getTotalStudents()` - Get total student count
- `void clearAll()` - Clear all students (for testing)
- `void loadStudents(List<Student> studentsToLoad)` - Load students from list (for file I/O)

### Class: CourseService (Singleton)

Service class for course management operations.

**Methods:**
- `static CourseService getInstance()` - Get singleton instance
- `void addCourse(Course course) throws InvalidDataException` - Add a course
- `List<Course> getAllCourses()` - Get all courses
- `Course findCourseById(String courseId)` - Find course by ID
- `List<Course> searchCourses(String searchTerm)` - Search courses
- `void updateCourse(String courseId, Course updatedCourse) throws InvalidDataException` - Update course
- `void deleteCourse(String courseId)` - Delete course
- `List<Course> getAvailableCourses()` - Get courses with available seats
- `List<Course> getCoursesByInstructor(String instructor)` - Get courses by instructor
- `int getTotalCourses()` - Get total course count
- `void clearAll()` - Clear all courses
- `void loadCourses(List<Course> coursesToLoad)` - Load courses from list

### Class: EnrollmentService (Singleton)

Service class for enrollment management.

**Methods:**
- `static EnrollmentService getInstance()` - Get singleton instance
- `Enrollment enrollStudent(String studentId, String courseId) throws InvalidDataException` - Enroll student in course
- `List<Enrollment> getAllEnrollments()` - Get all enrollments
- `List<Enrollment> getEnrollmentsByStudent(String studentId)` - Get enrollments for a student
- `List<Enrollment> getEnrollmentsByCourse(String courseId)` - Get enrollments for a course
- `boolean isEnrolled(String studentId, String courseId)` - Check if student is enrolled
- `void dropEnrollment(String studentId, String courseId) throws InvalidDataException` - Drop enrollment
- `void updateGrade(String studentId, String courseId, String grade) throws InvalidDataException` - Update grade
- `double calculateStudentGpa(String studentId)` - Calculate student's GPA from enrollments
- `int getTotalEnrollments()` - Get total enrollment count
- `void clearAll()` - Clear all enrollments
- `void loadEnrollments(List<Enrollment> enrollmentsToLoad)` - Load enrollments from list

## Package: com.airtribe.studentmanagement.util

### Class: InputValidator

Utility class for input validation (all static methods).

**Methods:**
- `static boolean isValidEmail(String email)` - Validate email format
- `static boolean isValidStudentId(String studentId)` - Validate student ID format
- `static boolean isValidAge(int age)` - Validate age range
- `static boolean isValidGpa(double gpa)` - Validate GPA range
- `static boolean isValidName(String name)` - Validate name
- `static boolean isValidCourseId(String courseId)` - Validate course ID format
- `static boolean isValidGrade(String grade)` - Validate grade format (A-F)
- `static void validateEmail(String email) throws InvalidDataException` - Validate and throw exception
- `static void validateStudentId(String studentId) throws InvalidDataException` - Validate and throw exception
- `static void validateAge(int age) throws InvalidDataException` - Validate and throw exception
- `static void validateGpa(double gpa) throws InvalidDataException` - Validate and throw exception
- `static String sanitize(String input)` - Sanitize input string

### Class: DateUtil

Utility class for date operations using LocalDate API.

**Methods:**
- `static String formatDate(LocalDate date)` - Format date to default format (yyyy-MM-dd)
- `static String formatDateForDisplay(LocalDate date)` - Format date for display (MMM dd, yyyy)
- `static LocalDate parseDate(String dateString) throws DateTimeParseException` - Parse string to LocalDate
- `static LocalDate getCurrentDate()` - Get current date
- `static boolean isPastDate(LocalDate date)` - Check if date is in past
- `static boolean isFutureDate(LocalDate date)` - Check if date is in future
- `static long daysBetween(LocalDate startDate, LocalDate endDate)` - Calculate days between dates

### Class: AIHelper

Utility class for AI features (all static methods).

**Methods:**
- `static double autoGradeAssignment(String assignmentText)` - Auto-grade assignment (0.0-4.0)
- `static List<String> recommendCourses(Student student, List<String> availableCourses)` - Get course recommendations
- `static double analyzeSentiment(String feedback)` - Analyze sentiment (-1.0 to 1.0)
- `static double predictPerformance(double attendancePercentage, double currentGpa)` - Predict final GPA
- `static boolean isStudentStruggling(double gpa, double attendancePercentage)` - Identify struggling students
- `static String getSentimentDescription(double sentimentScore)` - Get sentiment description

### Class: FileManager

Utility class for file I/O operations (all static methods).

**Methods:**
- `static void initializeDataDirectory()` - Create data directory if not exists
- `static void saveStudents(List<Student> students)` - Save students to file
- `static List<Student> loadStudents()` - Load students from file
- `static void saveCourses(List<Course> courses)` - Save courses to file
- `static List<Course> loadCourses()` - Load courses from file
- `static void saveEnrollments(List<Enrollment> enrollments)` - Save enrollments to file
- `static List<Enrollment> loadEnrollments()` - Load enrollments from file
- `static void saveAllData()` - Save all data
- `static void loadAllData()` - Load all data

## Package: com.airtribe.studentmanagement.exception

### Class: StudentNotFoundException extends Exception

Custom exception for when student is not found.

**Constructors:**
- `StudentNotFoundException()` - Default constructor
- `StudentNotFoundException(String message)` - Constructor with message
- `StudentNotFoundException(String message, String studentId)` - Constructor with message and student ID
- `StudentNotFoundException(String message, Throwable cause)` - Constructor with message and cause

**Methods:**
- `String getStudentId()` - Get student ID

### Class: InvalidDataException extends Exception

Custom exception for invalid data input.

**Constructors:**
- `InvalidDataException()` - Default constructor
- `InvalidDataException(String message)` - Constructor with message
- `InvalidDataException(String message, String fieldName)` - Constructor with message and field name
- `InvalidDataException(String message, Throwable cause)` - Constructor with message and cause

**Methods:**
- `String getFieldName()` - Get field name

## Package: com.airtribe.studentmanagement.interface_

### Interface: Searchable

Interface for searchable objects.

**Methods:**
- `boolean matches(String searchTerm)` - Check if object matches search term

**Implementations:**
- `Student` - Searches by ID, name, major
- `Course` - Searches by ID, name, instructor

### Interface: Gradeable

Interface for Gradeable objects with default methods (Java 8+).

**Methods:**
- `double calculateGrade()` - Calculate grade/GPA
- `String getGradeLevel()` - Get grade level description
- `default boolean isPassing()` - Check if passing (default: GPA >= 2.0)
- `default String getGradeCategory()` - Get grade category (default implementation)

**Implementations:**
- `Student` - Uses GPA for grading
- `GraduateStudent` - Overrides getGradeLevel() for PhD Ready status

## Usage Examples

### Adding a Student
```java
StudentService service = StudentService.getInstance();
Student student = new Student("John Doe", 20, "john@example.com", "STU001", "CS", 3.5);
service.addStudent(student);
```

### Searching Students
```java
List<Student> results = service.searchStudents("John");
```

### Using AI Features
```java
double grade = AIHelper.autoGradeAssignment("Excellent work on the assignment...");
List<String> recommendations = AIHelper.recommendCourses(student, availableCourses);
double sentiment = AIHelper.analyzeSentiment("Great course, very helpful!");
```

### File I/O
```java
// Save data
FileManager.saveAllData();

// Load data
FileManager.loadAllData();
```

## Error Handling

All service methods that can fail throw appropriate exceptions:
- `InvalidDataException` - For invalid input data
- `StudentNotFoundException` - When student is not found

Always use try-catch blocks when calling these methods.

## Notes

- All service classes use Singleton pattern
- Entity classes implement `Serializable` for file I/O
- Utility classes have private constructors (cannot be instantiated)
- All validation is done through `InputValidator` utility class



