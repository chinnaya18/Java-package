package com.digitallibrary.exception;

/**
 * Custom exception for invalid book data.
 * Thrown when book validation fails:
 * - Title is empty
 * - Price is negative
 * - Author name is empty
 * 
 * This demonstrates proper exception handling in the application.
 */
public class InvalidBookException extends Exception {
    
    /**
     * Constructor with error message
     * @param message The error message describing validation failure
     */
    public InvalidBookException(String message) {
        super(message);
    }
    
    /**
     * Constructor with error message and cause
     * @param message The error message
     * @param cause The root cause of the exception
     */
    public InvalidBookException(String message, Throwable cause) {
        super(message, cause);
    }
}
