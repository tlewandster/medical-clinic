package com.github.tlewandster.medical_clinic.model;

import com.github.tlewandster.medical_clinic.exception.InvalidCurrentPasswordException;
import com.github.tlewandster.medical_clinic.exception.InvalidPasswordException;
import lombok.*;

import java.time.LocalDate;

@Data
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Patient {
    @EqualsAndHashCode.Include
    private Long id;
    private String email;
    @ToString.Exclude
    @Setter(AccessLevel.PRIVATE)
    private String password;
    @ToString.Exclude
    private String idCardNo;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private LocalDate birthday;

    public static Patient create(String email, String password, String idCardNo, String firstName, String lastName, String phoneNumber, LocalDate birthday) {
        Patient patient = new Patient();
        patient.validatePassword(password);
        patient.email = email;
        patient.idCardNo = idCardNo;
        patient.firstName = firstName;
        patient.lastName = lastName;
        patient.phoneNumber = phoneNumber;
        patient.birthday = birthday;
        return patient;
    }

    private void validatePassword(String password) {
        if (password==null || password.isBlank()) {
            throw new InvalidPasswordException();
        }
        this.setPassword(password);
    }

    public void changePassword(String oldPassword, String newPassword) {
        if (oldPassword==null || !oldPassword.equals(this.getPassword())) {
            throw new InvalidCurrentPasswordException();
        }
        validatePassword(newPassword);
    }


}

