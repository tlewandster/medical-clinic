package com.github.tlewandster.medical_clinic.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDate;

@Data
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Patient {
    @EqualsAndHashCode.Include
    private Long id;
    private String email;
    @ToString.Exclude
    private String password;
    @ToString.Exclude
    private String idCardNo;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private LocalDate birthday;
}

