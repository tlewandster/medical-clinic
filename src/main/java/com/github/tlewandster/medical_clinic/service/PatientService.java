package com.github.tlewandster.medical_clinic.service;

import com.github.tlewandster.medical_clinic.exception.EmailAlreadyExistsException;
import com.github.tlewandster.medical_clinic.model.Patient;
import com.github.tlewandster.medical_clinic.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;

    public Patient add(Patient newPatient) {
        String newPatientEmail = newPatient.getEmail();
        if (patientRepository.findByEmail(newPatientEmail).isPresent()) {
            throw new EmailAlreadyExistsException(newPatientEmail);
        }
        return patientRepository.save(newPatient);
    }

    public List<Patient> findAll() {
        return patientRepository.findAll();
    }
}
