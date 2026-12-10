package com.github.tlewandster.medical_clinic.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record UpdatePatientCommand(
        @NotBlank(message = "email is required")
        @Email(message = "email must be in correct format")
        String email,
        @NotBlank(message = "first name is required")
        String firstName,
        @NotBlank(message = "last name is required")
        String lastName,
        @NotBlank(message = "phone number is required")
        @Pattern(regexp = "\\d{9}", message = "phone number must have exactly 9 numbers")
        String phoneNumber,
        @NotNull(message = "birthday date is required")
        @Past(message = "birth date must be in the past")
        LocalDate birthday
) {
}
