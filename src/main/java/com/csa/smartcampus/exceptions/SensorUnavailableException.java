package com.csa.smartcampus.exceptions;

// When sensor cannot accessed to accept readings since of maintenance
public class SensorUnavailableException extends RuntimeException {
    public SensorUnavailableException(String message) {
        super(message);
    }
}
