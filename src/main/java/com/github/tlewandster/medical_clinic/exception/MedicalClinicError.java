package com.github.tlewandster.medical_clinic.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum MedicalClinicError {
    PATIENT_NOT_FOUND(HttpStatus.NOT_FOUND),
    EMAIL_TAKEN(HttpStatus.CONFLICT),
    INCORRECT_OLD_PASSWORD(HttpStatus.FORBIDDEN),
    INCORRECT_NEW_PASSWORD(HttpStatus.UNPROCESSABLE_CONTENT);

    private final HttpStatus status;
}
