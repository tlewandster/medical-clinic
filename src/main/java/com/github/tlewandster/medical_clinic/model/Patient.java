package com.github.tlewandster.medical_clinic.model;

import com.github.tlewandster.medical_clinic.exception.MedicalClinicError;
import com.github.tlewandster.medical_clinic.exception.MedicalClinicException;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
public class Patient {
    private final String idCardNo;
    @Setter
    private Long id;
    @Setter
    private String email;
    private String password;
    @Setter
    private String firstName;
    @Setter
    private String lastName;
    @Setter
    private String phoneNumber;
    @Setter
    private LocalDate birthday;

    @Builder
    public Patient(String email, String password, String idCardNo, String firstName, String lastName, String phoneNumber, LocalDate birthday) {
        validatePassword(password);
        this.email = email;
        this.password = password;
        this.idCardNo = idCardNo;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.birthday = birthday;
    }

    public void changePassword(String oldPassword, String newPassword) {
        if (oldPassword == null || !oldPassword.equals(this.getPassword())) {
            throw new MedicalClinicException(MedicalClinicError.INCORRECT_OLD_PASSWORD, "Current password is incorrect");
        }
        validatePassword(newPassword);
        this.password = newPassword;
    }

    private void validatePassword(String password) {
        if (password == null || password.isBlank()) {
            throw new MedicalClinicException(MedicalClinicError.INCORRECT_NEW_PASSWORD, "Password is not correct");
        }
    }
}

