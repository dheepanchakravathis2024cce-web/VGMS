package com.example.demo.exception;

/**
 * Thrown when a client submits an invalid business operation.
 */
public class BadRequestException extends RuntimeException {

    public BadRequestException(String message) {
        super(message);
    }
}
