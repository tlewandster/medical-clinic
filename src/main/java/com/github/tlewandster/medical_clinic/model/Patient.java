package com.github.tlewandster.medical_clinic.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDate;

@Data
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Patient {
    private Long id;
    private final String email;
    @ToString.Exclude
    private final String password;
    @EqualsAndHashCode.Include
    @ToString.Exclude
    private final String idCardNo;
    private final String firstName;
    private final String lastName;
    private final String phoneNumber;
    private final LocalDate birthday;
}

