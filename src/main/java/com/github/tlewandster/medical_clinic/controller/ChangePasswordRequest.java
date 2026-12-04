package com.github.tlewandster.medical_clinic.controller;

public record ChangePasswordRequest(String oldPassword, String newPassword) {
}
