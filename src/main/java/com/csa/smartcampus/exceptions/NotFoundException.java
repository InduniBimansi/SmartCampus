package com.csa.smartcampus.exceptions;

// When the resource cannot be found
// Scenario - A client enters a roomId that do not exist
public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }
}
