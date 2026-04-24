package com.csa.smartcampus.exceptions;

// Scenario - A client tries to remove a room with sensors
public class RoomNotEmptyException extends RuntimeException {
    public RoomNotEmptyException(String message) {
        super(message);
    }
}
