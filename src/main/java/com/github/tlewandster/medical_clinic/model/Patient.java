package com.github.tlewandster.medical_clinic.model;

import com.github.tlewandster.medical_clinic.exception.MedicalClinicError;
import com.github.tlewandster.medical_clinic.exception.MedicalClinicException;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Entity
@Table(name = "patients")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Setter
    @Column(nullable = false, unique = true)
    private String email;
    @Column(nullable = false)
    private String password;
    @Column(nullable = false)
    private String idCardNo;
    @Setter
    @Column(nullable = false)
    private String firstName;
    @Setter
    @Column(nullable = false)
    private String lastName;
    @Setter
    @Column(nullable = false)
    private String phoneNumber;
    @Setter
    @Column(nullable = false)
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

