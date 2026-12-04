package com.github.tlewandster.medical_clinic.repository;

import com.github.tlewandster.medical_clinic.model.Patient;

import java.util.List;
import java.util.Optional;

public interface PatientRepository {
    Patient save(Patient patient);

    Optional<Patient> findByEmail(String email);

    List<Patient> findAll();

    void remove(Patient patient);
}
