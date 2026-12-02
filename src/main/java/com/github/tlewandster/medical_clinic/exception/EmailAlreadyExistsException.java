package com.github.tlewandster.medical_clinic.exception;

public class EmailAlreadyExistsException extends RuntimeException {
    public EmailAlreadyExistsException(String email) {
        super("Patient with email " + email + " already exists.");
    }
}
