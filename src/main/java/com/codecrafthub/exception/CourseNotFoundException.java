package com.codecrafthub.exception;

/**
 * Exception thrown when a course with the specified ID is not found.
 */
public class CourseNotFoundException extends RuntimeException {

    public CourseNotFoundException(String message) {
        super(message);
    }
}
