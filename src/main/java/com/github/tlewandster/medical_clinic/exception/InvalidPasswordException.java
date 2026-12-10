package com.github.tlewandster.medical_clinic.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.UNPROCESSABLE_CONTENT)
public class InvalidPasswordException extends RuntimeException {
    public InvalidPasswordException() {
        super("Password is not correct");
    }
}
