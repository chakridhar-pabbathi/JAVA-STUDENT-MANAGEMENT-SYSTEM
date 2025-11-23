package com.airtribe.studentmanagement.util;

import com.airtribe.studentmanagement.entity.Student;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

/**
 * AI Helper class for bonus features
 * Implements simple AI features without requiring dedicated AI sessions:
 * - Auto-grading system
 * - Smart recommendations
 * - Sentiment analysis
 * - Predictive modeling
 */
public class AIHelper {

    // Private constructor (utility class pattern)
    private AIHelper() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }

    // Keywords for auto-grading
    private static final Map<String, Double> GRADE_KEYWORDS = new HashMap<>();

    static {
        // Initialize keyword-based grading system
        GRADE_KEYWORDS.put("excellent", 4.0);
        GRADE_KEYWORDS.put("outstanding", 4.0);
        GRADE_KEYWORDS.put("exceptional", 4.0);
        GRADE_KEYWORDS.put("good", 3.0);
        GRADE_KEYWORDS.put("satisfactory", 2.5);
        GRADE_KEYWORDS.put("average", 2.0);
        GRADE_KEYWORDS.put("poor", 1.0);
        GRADE_KEYWORDS.put("incomplete", 0.5);
        GRADE_KEYWORDS.put("missing", 0.0);
    }

    /**
     * Auto-grading system based on keywords in assignment text
     * @param assignmentText The assignment text to analyze
     * @return Grade points (0.0 - 4.0)
     */
    public static double autoGradeAssignment(String assignmentText) {
        if (assignmentText == null || assignmentText.trim().isEmpty()) {
            return 0.0;
        }

        String lowerText = assignmentText.toLowerCase();
        double totalScore = 0.0;
        int keywordCount = 0;

        // Check for keywords
        for (Map.Entry<String, Double> entry : GRADE_KEYWORDS.entrySet()) {
            if (lowerText.contains(entry.getKey())) {
                totalScore += entry.getValue();
                keywordCount++;
            }
        }

        // Calculate average if keywords found
        if (keywordCount > 0) {
            return Math.min(4.0, totalScore / keywordCount);
        }

        // Base score on length and structure
        int wordCount = assignmentText.split("\\s+").length;
        if (wordCount > 500) return 3.5;
        if (wordCount > 300) return 3.0;
        if (wordCount > 150) return 2.5;
        if (wordCount > 50) return 2.0;
        return 1.0;
    }

    /**
     * Smart course recommendations based on student performance
     * @param student The student to recommend courses for
     * @param availableCourses List of available course names
     * @return List of recommended courses
     */
    public static List<String> recommendCourses(Student student, List<String> availableCourses) {
        List<String> recommendations = new ArrayList<>();

        if (student == null || availableCourses == null || availableCourses.isEmpty()) {
            return recommendations;
        }

        double gpa = student.getGpa();
        String major = student.getMajor().toLowerCase();

        // Recommend based on GPA and major
        for (String course : availableCourses) {
            String lowerCourse = course.toLowerCase();

            // High GPA students get advanced courses
            if (gpa >= 3.5 && (lowerCourse.contains("advanced") ||
                    lowerCourse.contains("graduate") ||
                    lowerCourse.contains("research"))) {
                recommendations.add(course);
            }
            // Major-specific recommendations
            else if (lowerCourse.contains(major) ||
                    (major.contains("computer") && lowerCourse.contains("programming")) ||
                    (major.contains("business") && lowerCourse.contains("management"))) {
                recommendations.add(course);
            }
            // Average GPA students get foundational courses
            else if (gpa >= 2.0 && gpa < 3.5 &&
                    (lowerCourse.contains("introduction") ||
                            lowerCourse.contains("fundamentals") ||
                            lowerCourse.contains("basic"))) {
                recommendations.add(course);
            }
        }

        return recommendations;
    }

    /**
     * Simple sentiment analysis of student feedback
     * @param feedback The feedback text to analyze
     * @return Sentiment score (-1.0 to 1.0, where positive is good)
     */
    public static double analyzeSentiment(String feedback) {
        if (feedback == null || feedback.trim().isEmpty()) {
            return 0.0;
        }

        String lowerText = feedback.toLowerCase();

        // Positive keywords
        String[] positiveWords = {"excellent", "great", "good", "wonderful", "amazing",
                "helpful", "clear", "understand", "love", "enjoy",
                "satisfied", "recommend", "best", "perfect"};

        // Negative keywords
        String[] negativeWords = {"bad", "terrible", "awful", "hate", "confusing",
                "difficult", "hard", "poor", "worst", "disappointed",
                "frustrated", "unclear", "boring", "waste"};

        int positiveCount = 0;
        int negativeCount = 0;

        for (String word : positiveWords) {
            if (lowerText.contains(word)) {
                positiveCount++;
            }
        }

        for (String word : negativeWords) {
            if (lowerText.contains(word)) {
                negativeCount++;
            }
        }

        // Calculate sentiment score
        int total = positiveCount + negativeCount;
        if (total == 0) {
            return 0.0; // Neutral
        }

        return (double)(positiveCount - negativeCount) / total;
    }

    /**
     * Predicts student performance based on attendance and current grades
     * @param attendancePercentage Attendance percentage (0-100)
     * @param currentGpa Current GPA
     * @return Predicted final GPA
     */
    public static double predictPerformance(double attendancePercentage, double currentGpa) {
        if (attendancePercentage < 0 || attendancePercentage > 100) {
            attendancePercentage = Math.max(0, Math.min(100, attendancePercentage));
        }

        if (currentGpa < 0 || currentGpa > 4.0) {
            currentGpa = Math.max(0, Math.min(4.0, currentGpa));
        }

        // Simple predictive model: attendance has 30% weight, current GPA has 70% weight
        double attendanceFactor = (attendancePercentage / 100.0) * 4.0;
        double predictedGpa = (currentGpa * 0.7) + (attendanceFactor * 0.3);

        // Adjust based on attendance thresholds
        if (attendancePercentage >= 90) {
            predictedGpa += 0.2; // Bonus for excellent attendance
        } else if (attendancePercentage < 70) {
            predictedGpa -= 0.3; // Penalty for poor attendance
        }

        return Math.max(0.0, Math.min(4.0, predictedGpa));
    }

    /**
     * Identifies students who might be struggling
     * @param gpa Student's GPA
     * @param attendancePercentage Attendance percentage
     * @return true if student might be struggling
     */
    public static boolean isStudentStruggling(double gpa, double attendancePercentage) {
        return gpa < 2.0 || attendancePercentage < 70;
    }

    /**
     * Gets sentiment description from score
     */
    public static String getSentimentDescription(double sentimentScore) {
        if (sentimentScore > 0.5) return "Very Positive";
        if (sentimentScore > 0.2) return "Positive";
        if (sentimentScore > -0.2) return "Neutral";
        if (sentimentScore > -0.5) return "Negative";
        return "Very Negative";
    }
}
