package com.example.demo.exception;

/**
 * Thrown when requested order or cart quantity exceeds available product inventory.
 */
public class InsufficientStockException extends RuntimeException {

    public InsufficientStockException(String message) {
        super(message);
    }
}
