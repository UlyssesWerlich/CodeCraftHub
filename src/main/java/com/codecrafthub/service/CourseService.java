package com.codecrafthub.service;

import com.codecrafthub.dto.CourseStats;
import com.codecrafthub.exception.CourseNotFoundException;
import com.codecrafthub.exception.InvalidCourseStatusException;
import com.codecrafthub.model.Course;
import com.codecrafthub.model.CourseStatus;
import com.codecrafthub.storage.JsonFileStorage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class CourseService {
    private final JsonFileStorage jsonFileStorage;

    @Autowired
    public CourseService(JsonFileStorage jsonFileStorage) {
        this.jsonFileStorage = jsonFileStorage;
    }

    public List<Course> getAllCourses() {
        return jsonFileStorage.loadCourses();
    }

    /**
     * Retrieves a course by its ID.
     * @param id The unique identifier of the course
     * @return The course with the specified ID
     * @throws CourseNotFoundException if no course with the given ID exists
     */
    public Course getCourseById(String id) {
        return jsonFileStorage.loadCourses().stream()
                .filter(course -> course.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new CourseNotFoundException(id));
    }

    /**
     * Creates a new course with validation.
     * @param course The course to create
     * @return The created course with generated ID
     * @throws InvalidCourseStatusException if the course status is invalid
     */
    public Course createCourse(Course course) {
        validateCourseStatus(course.getStatus());
        List<Course> courses = jsonFileStorage.loadCourses();
        course.setId(UUID.randomUUID().toString());
        courses.add(course);
        jsonFileStorage.saveCourses(courses);
        return course;
    }

    /**
     * Updates an existing course.
     * @param id The ID of the course to update
     * @param updatedCourse The updated course data
     * @return The updated course
     * @throws CourseNotFoundException if no course with the given ID exists
     * @throws InvalidCourseStatusException if the course status is invalid
     */
    public Course updateCourse(String id, Course updatedCourse) {
        validateCourseStatus(updatedCourse.getStatus());
        List<Course> courses = jsonFileStorage.loadCourses();
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId().equals(id)) {
                updatedCourse.setId(id);
                courses.set(i, updatedCourse);
                jsonFileStorage.saveCourses(courses);
                return updatedCourse;
            }
        }
        throw new CourseNotFoundException(id);
    }

    public boolean deleteCourse(String id) {
        List<Course> courses = jsonFileStorage.loadCourses();
        List<Course> filteredCourses = courses.stream()
                .filter(course -> !course.getId().equals(id))
                .collect(Collectors.toList());
        
        if (filteredCourses.size() < courses.size()) {
            jsonFileStorage.saveCourses(filteredCourses);
            return true;
        }
        return false;
    }

    /**
     * Retrieves courses filtered by status.
     * @param status The status to filter by
     * @return List of courses with the specified status
     */
    public List<Course> getCoursesByStatus(CourseStatus status) {
        return jsonFileStorage.loadCourses().stream()
                .filter(course -> course.getStatus() == status)
                .collect(Collectors.toList());
    }

    /**
     * Validates that the course status is not null.
     * @param status The status to validate
     * @throws InvalidCourseStatusException if status is null
     */
    private void validateCourseStatus(CourseStatus status) {
        if (status == null) {
            throw new InvalidCourseStatusException("Course status cannot be null");
        }
    }

    /**
     * Calculates statistics about all courses.
     * @return CourseStats object containing total courses and counts by status
     */
    public CourseStats getCourseStats() {
        List<Course> courses = jsonFileStorage.loadCourses();
        
        long totalCourses = courses.size();
        long notStartedCount = courses.stream()
                .filter(course -> course.getStatus() == CourseStatus.NOT_STARTED)
                .count();
        long inProgressCount = courses.stream()
                .filter(course -> course.getStatus() == CourseStatus.IN_PROGRESS)
                .count();
        long completedCount = courses.stream()
                .filter(course -> course.getStatus() == CourseStatus.COMPLETED)
                .count();
        
        return new CourseStats(totalCourses, notStartedCount, inProgressCount, completedCount);
    }
}
