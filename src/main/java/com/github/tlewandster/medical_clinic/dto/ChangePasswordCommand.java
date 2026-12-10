package com.github.tlewandster.medical_clinic.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ChangePasswordCommand(
        @NotBlank(message = "old password is required")
        String oldPassword,
        @NotBlank(message = "new password is required")
        @Size(min = 10, message = "password must be at least 10 characters long")
        String newPassword
) {
    @Override
    public String toString() {
        return "ChangePasswordCommand{" +
                "oldPassword='" + "***" + '\'' +
                ", newPassword='" + "***" + '\'' +
                '}';
    }
}
