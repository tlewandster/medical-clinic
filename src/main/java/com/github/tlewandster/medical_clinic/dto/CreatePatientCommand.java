package com.github.tlewandster.medical_clinic.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record CreatePatientCommand(
        @NotBlank(message = "email is required")
        @Email(message = "email must be in correct format")
        String email,
        @NotBlank(message = "password is required")
        @Size(min = 10, message = "password must be at least 10 characters long")
        String password,
        @NotBlank(message = "id card no. is required")
        @Pattern(regexp = "[A-Z]{3}\\d{6}", message = "id card must be in the format ABC123456")
        String idCardNo,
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
    @Override
    public String toString() {
        return "CreatePatientCommand{" +
                "email='" + email + '\'' +
                ", password='" + "***" + '\'' +
                ", idCardNo='" + idCardNo + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", birthday=" + birthday +
                '}';
    }
}
