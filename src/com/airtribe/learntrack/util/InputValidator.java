package com.airtribe.learntrack.util;

import com.airtribe.learntrack.exception.InvalidInputException;

public final class InputValidator {
    private InputValidator() {}

    public static void requireNonBlank(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new InvalidInputException(fieldName + " cannot be empty.");
        }
    }

    public static void requireValidEmail(String email) {
        if (email == null || !email.contains("@") || !email.contains(".")) {
            throw new InvalidInputException("Invalid email format: " + email);
        }
    }

    public static void requirePositive(int number, String fieldName) {
        if (number <= 0) {
            throw new InvalidInputException(fieldName + " must be greater than zero.");
        }
    }
}