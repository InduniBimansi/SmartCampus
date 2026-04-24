package com.csa.smartcampus.exceptions;

// To catch when the linked resources cannot be found
// Scenario - A client attempts to POST a new Sensor with a roomld that does not exist.
public class LinkedResourceNotFoundException extends RuntimeException {
    public LinkedResourceNotFoundException(String message) {
        super(message);
    }
}
