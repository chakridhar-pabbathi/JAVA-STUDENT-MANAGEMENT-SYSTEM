package com.airtribe.studentmanagement.service;

import com.airtribe.studentmanagement.entity.Course;
import com.airtribe.studentmanagement.exception.InvalidDataException;
import com.airtribe.studentmanagement.util.InputValidator;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service class for Course management operations
 * Demonstrates CRUD operations for courses
 */
public class CourseService {
    private List<Course> courses;

    // Singleton pattern
    private static CourseService instance;

    private CourseService() {
        this.courses = new ArrayList<>();
    }

    public static synchronized CourseService getInstance() {
        if (instance == null) {
            instance = new CourseService();
        }
        return instance;
    }

    /**
     * Add a new course (CREATE)
     */
    public void addCourse(Course course) throws InvalidDataException {
        if (course == null) {
            throw new InvalidDataException("Course cannot be null");
        }

        InputValidator.validateCourseId(course.getCourseId());

        // Check for duplicate course ID
        if (findCourseById(course.getCourseId()) != null) {
            throw new InvalidDataException("Course with ID " + course.getCourseId() + " already exists");
        }

        courses.add(course);
    }

    /**
     * Get all courses (READ)
     */
    public List<Course> getAllCourses() {
        return new ArrayList<>(courses);
    }

    /**
     * Find course by ID
     */
    public Course findCourseById(String courseId) {
        if (courseId == null) {
            return null;
        }

        return courses.stream()
                .filter(c -> c.getCourseId().equals(courseId))
                .findFirst()
                .orElse(null);
    }

    /**
     * Search courses by name, ID, or instructor
     */
    public List<Course> searchCourses(String searchTerm) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return new ArrayList<>();
        }

        return courses.stream()
                .filter(c -> c.matches(searchTerm))
                .collect(Collectors.toList());
    }

    /**
     * Update course (UPDATE)
     */
    public void updateCourse(String courseId, Course updatedCourse) throws InvalidDataException {
        Course existingCourse = findCourseById(courseId);
        if (existingCourse == null) {
            throw new InvalidDataException("Course not found with ID: " + courseId);
        }

        int index = courses.indexOf(existingCourse);
        if (index != -1) {
            courses.set(index, updatedCourse);
        }
    }

    /**
     * Delete course (DELETE)
     */
    public void deleteCourse(String courseId) {
        Course course = findCourseById(courseId);
        if (course != null) {
            courses.remove(course);
        }
    }

    /**
     * Get courses with available seats
     */
    public List<Course> getAvailableCourses() {
        return courses.stream()
                .filter(Course::hasAvailableSeats)
                .collect(Collectors.toList());
    }

    /**
     * Get courses by instructor
     */
    public List<Course> getCoursesByInstructor(String instructor) {
        if (instructor == null) {
            return new ArrayList<>();
        }

        return courses.stream()
                .filter(c -> c.getInstructor().equalsIgnoreCase(instructor))
                .collect(Collectors.toList());
    }

    /**
     * Get total number of courses
     */
    public int getTotalCourses() {
        return courses.size();
    }

    /**
     * Clear all courses
     */
    public void clearAll() {
        courses.clear();
    }

    /**
     * Load courses from list (for file I/O)
     */
    public void loadCourses(List<Course> coursesToLoad) {
        if (coursesToLoad != null) {
            this.courses.clear();
            this.courses.addAll(coursesToLoad);
        }
    }
}
