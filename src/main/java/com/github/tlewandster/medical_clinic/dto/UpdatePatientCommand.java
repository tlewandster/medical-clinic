package com.github.tlewandster.medical_clinic.dto;

import java.time.LocalDate;

public record UpdatePatientCommand(String email, String firstName, String lastName,
                                   String phoneNumber, LocalDate birthday) {
}
