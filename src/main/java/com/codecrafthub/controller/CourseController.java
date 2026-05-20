package com.codecrafthub.controller;

import com.codecrafthub.dto.CourseStats;
import com.codecrafthub.exception.CourseNotFoundException;
import com.codecrafthub.exception.InvalidCourseStatusException;
import com.codecrafthub.exception.StorageException;
import com.codecrafthub.model.Course;
import com.codecrafthub.model.CourseStatus;
import com.codecrafthub.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * REST Controller for managing courses.
 * Provides endpoints for CRUD operations on courses.
 */
@RestController
@RequestMapping("/api/courses")
@CrossOrigin(origins = "http://localhost:63342")
public class CourseController {
    private final CourseService courseService;

    @Autowired
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    /**
     * Retrieves all courses.
     * @return List of all courses
     */
    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses() {
        List<Course> courses = courseService.getAllCourses();
        return ResponseEntity.ok(courses);
    }

    /**
     * Retrieves a course by its ID.
     * @param id The unique identifier of the course
     * @return The course with the specified ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable String id) {
        Course course = courseService.getCourseById(id);
        return ResponseEntity.ok(course);
    }

    /**
     * Creates a new course.
     * @param course The course to create (must have valid name, description, and status)
     * @return The created course with generated ID
     */
    @PostMapping
    public ResponseEntity<Course> createCourse(@Valid @RequestBody Course course) {
        Course createdCourse = courseService.createCourse(course);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdCourse);
    }

    /**
     * Updates an existing course.
     * @param id The ID of the course to update
     * @param course The updated course data (must have valid fields)
     * @return The updated course
     */
    @PutMapping("/{id}")
    public ResponseEntity<Course> updateCourse(@PathVariable String id, @Valid @RequestBody Course course) {
        Course updatedCourse = courseService.updateCourse(id, course);
        return ResponseEntity.ok(updatedCourse);
    }

    /**
     * Deletes a course by its ID.
     * @param id The ID of the course to delete
     * @return No content on successful deletion
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable String id) {
        boolean deleted = courseService.deleteCourse(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Retrieves courses filtered by status.
     * @param status The status to filter by
     * @return List of courses with the specified status
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Course>> getCoursesByStatus(@PathVariable CourseStatus status) {
        List<Course> courses = courseService.getCoursesByStatus(status);
        return ResponseEntity.ok(courses);
    }

    /**
     * Retrieves statistics about all courses.
     * @return CourseStats object containing total courses and counts by status
     */
    @GetMapping("/stats")
    public ResponseEntity<CourseStats> getCourseStats() {
        CourseStats stats = courseService.getCourseStats();
        return ResponseEntity.ok(stats);
    }

    /**
     * Handles validation errors for missing or invalid required fields.
     * @param ex The validation exception
     * @return Map of field names and error messages with BAD_REQUEST status
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }

    /**
     * Handles course not found errors.
     * @param ex The course not found exception
     * @return Error message with NOT_FOUND status
     */
    @ExceptionHandler(CourseNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleCourseNotFoundException(CourseNotFoundException ex) {
        Map<String, String> error = new HashMap<>();
        error.put("error", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    /**
     * Handles invalid course status errors.
     * @param ex The invalid status exception
     * @return Error message with BAD_REQUEST status
     */
    @ExceptionHandler(InvalidCourseStatusException.class)
    public ResponseEntity<Map<String, String>> handleInvalidStatusException(InvalidCourseStatusException ex) {
        Map<String, String> error = new HashMap<>();
        error.put("error", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    /**
     * Handles file storage errors (read/write failures).
     * @param ex The storage exception
     * @return Error message with INTERNAL_SERVER_ERROR status
     */
    @ExceptionHandler(StorageException.class)
    public ResponseEntity<Map<String, String>> handleStorageException(StorageException ex) {
        Map<String, String> error = new HashMap<>();
        error.put("error", "Storage error: " + ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}
