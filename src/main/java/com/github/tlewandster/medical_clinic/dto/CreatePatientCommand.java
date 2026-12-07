package com.github.tlewandster.medical_clinic.dto;

import java.time.LocalDate;

public record CreatePatientCommand(String email, String password, String idCardNo, String firstName, String lastName,
                                   String phoneNumber, LocalDate birthday) {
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
