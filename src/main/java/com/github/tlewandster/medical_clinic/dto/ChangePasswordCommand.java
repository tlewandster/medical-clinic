package com.github.tlewandster.medical_clinic.dto;

public record ChangePasswordCommand(String oldPassword, String newPassword) {
    @Override
    public String toString() {
        return "ChangePasswordCommand{" +
                "oldPassword='" + "***" + '\'' +
                ", newPassword='" + "***" + '\'' +
                '}';
    }
}
