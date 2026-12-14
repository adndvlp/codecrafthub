package com.codecrafthub.service;

import com.codecrafthub.model.Course;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

// Service layer: all data operations go through here.
// Courses are stored in a simple JSON file (courses.json);
// the file is created automatically if it does not exist.
@Service
public class CourseService {

    private static final String DATA_FILE = "courses.json";
    private final ObjectMapper objectMapper = new ObjectMapper();

    // Load courses from the JSON file (creates an empty file if missing)
    public List<Course> loadCourses() throws IOException {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            saveCourses(new ArrayList<>());
            return new ArrayList<>();
        }

        try {
            return objectMapper.readValue(file, new TypeReference<List<Course>>() {});
        } catch (IOException e) {
            // Unreadable/corrupt file: log it and start from an empty list
            System.err.println("Error reading courses file: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    // Save courses to the JSON file (pretty-printed for readability)
    public void saveCourses(List<Course> courses) throws IOException {
        try {
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(new File(DATA_FILE), courses);
        } catch (IOException e) {
            System.err.println("Error saving courses: " + e.getMessage());
            throw e;
        }
    }

    // Generate the next ID: max existing ID + 1 (starting from 1)
    public Integer getNextId(List<Course> courses) {
        if (courses == null || courses.isEmpty()) {
            return 1;
        }
        return courses.stream()
                .mapToInt(course -> course.getId() == null ? 0 : course.getId())
                .max()
                .orElse(0) + 1;
    }

    // Find a course by its ID within a list
    public java.util.Optional<Course> findCourseById(List<Course> courses, Integer courseId) {
        if (courses == null || courseId == null) {
            return java.util.Optional.empty();
        }
        return courses.stream()
                .filter(course -> courseId.equals(course.getId()))
                .findFirst();
    }

    // Find the index of a course by its ID, or -1 if not found
    public int findCourseIndex(List<Course> courses, Integer courseId) {
        if (courses == null || courseId == null) {
            return -1;
        }
        for (int i = 0; i < courses.size(); i++) {
            if (courseId.equals(courses.get(i).getId())) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Validate a course before creating/updating it.
     *
     * @param course        course to validate
     * @param checkRequired whether required fields must be present
     * @return error message if invalid, null if valid
     */
    public String validateCourse(Course course, boolean checkRequired) {
        if (course == null) {
            return "No course data provided";
        }

        List<String> validStatuses = List.of("Not Started", "In Progress", "Completed");

        if (checkRequired) {
            if (course.getName() == null || course.getName().trim().isEmpty()) {
                return "Missing required field: name";
            }
            if (course.getDescription() == null || course.getDescription().trim().isEmpty()) {
                return "Missing required field: description";
            }
            if (course.getTargetDate() == null || course.getTargetDate().trim().isEmpty()) {
                return "Missing required field: target_date";
            }
            if (course.getStatus() == null || course.getStatus().trim().isEmpty()) {
                return "Missing required field: status";
            }
        }

        if (course.getStatus() != null && !validStatuses.contains(course.getStatus())) {
            return "Status must be one of: " + String.join(", ", validStatuses);
        }

        return null;
    }

    // Bonus: statistics about a list of courses (snake_case keys)
    public java.util.Map<String, Object> getStatistics(List<Course> courses) {
        java.util.Map<String, Object> stats = new java.util.HashMap<>();
        List<Course> safe = courses == null ? List.of() : courses;
        stats.put("total_courses", safe.size());
        stats.put("not_started", safe.stream().filter(c -> "Not Started".equals(c.getStatus())).count());
        stats.put("in_progress", safe.stream().filter(c -> "In Progress".equals(c.getStatus())).count());
        stats.put("completed", safe.stream().filter(c -> "Completed".equals(c.getStatus())).count());
        return stats;
    }

    // Bonus: search courses whose name or description contains the term
    public List<Course> searchCourses(List<Course> courses, String query) {
        if (query == null || query.isBlank()) {
            return new ArrayList<>();
        }
        String term = query.toLowerCase();
        return courses.stream()
                .filter(course -> containsIgnoreCase(course.getName(), term)
                        || containsIgnoreCase(course.getDescription(), term))
                .collect(Collectors.toList());
    }

    private boolean containsIgnoreCase(String text, String lowerTerm) {
        return text != null && text.toLowerCase().contains(lowerTerm);
    }
}
