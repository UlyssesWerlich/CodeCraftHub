package com.codecrafthub.exception;

/**
 * Exception thrown when an invalid course status is provided.
 */
public class InvalidCourseStatusException extends RuntimeException {

    public InvalidCourseStatusException(String message) {
        super(message);
    }
}
