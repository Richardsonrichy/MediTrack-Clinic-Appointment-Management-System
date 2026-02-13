package com.airtribe.meditrack.util;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.exception.InvalidDataException;

public class Validator {

    // Validate name
    public static void validateName(String name)
            throws InvalidDataException {

        if (name == null || name.trim().isEmpty()) {
            throw new InvalidDataException("Name cannot be empty");
        }
    }

    // Validate age
    public static void validateAge(int age)
            throws InvalidDataException {

        if (age < 0 || age > 120) {
            throw new InvalidDataException("Invalid age: " + age);
        }
    }

    // Validate phone
    public static void validatePhone(String phone)
            throws InvalidDataException {

        if (phone == null || !phone.matches("\\d{10}")) {
            throw new InvalidDataException("Invalid phone number");
        }
    }

    private Validator() {
        // utility class
    }
}

