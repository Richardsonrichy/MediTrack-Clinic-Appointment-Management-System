package com.airtribe.meditrack.exception;

public class AppointmentNotFoundException extends Exception {

    // Default constructor
    public AppointmentNotFoundException() {
        super();
    }

    // Constructor with custom message
    public AppointmentNotFoundException(String message) {
        super(message);
    }
}

