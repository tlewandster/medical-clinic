package com.github.tlewandster.medical_clinic.service;

import com.github.tlewandster.medical_clinic.dto.CreatePatientCommand;
import com.github.tlewandster.medical_clinic.dto.PatientDto;
import com.github.tlewandster.medical_clinic.dto.UpdatePatientCommand;
import com.github.tlewandster.medical_clinic.exception.MedicalClinicError;
import com.github.tlewandster.medical_clinic.exception.MedicalClinicException;
import com.github.tlewandster.medical_clinic.mapper.PatientMapper;
import com.github.tlewandster.medical_clinic.model.Patient;
import com.github.tlewandster.medical_clinic.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;

    public PatientDto add(CreatePatientCommand command) {
        checkIfEmailExists(command.email());
        Patient patient = patientMapper.toEntity(command);
        return patientMapper.toDto(patientRepository.save(patient));
    }

    public List<PatientDto> findAll() {
        return patientRepository.findAll().stream()
                .map(patientMapper::toDto)
                .toList();
    }

    public PatientDto findByEmail(String email) {
        return patientMapper.toDto(findPatient(email));
    }

    public void deleteByEmail(String email) {
        patientRepository.findByEmailIgnoreCase(email).ifPresent(patientRepository::delete);
    }

    public PatientDto updateByEmail(String email, UpdatePatientCommand command) {
        Patient patient = findPatient(email);
        if (!email.equalsIgnoreCase(command.email())) {
            checkIfEmailExists(command.email());
        }
        patientMapper.update(command, patient);
        return patientMapper.toDto(patientRepository.save(patient));
    }

    public void changePassword(String email, String oldPassword, String newPassword) {
        Patient patient = findPatient(email);
        patient.changePassword(oldPassword, newPassword);
        patientRepository.save(patient);
    }

    private void checkIfEmailExists(String email) {
        if (patientRepository.existsByEmailIgnoreCase(email)) {
            throw new MedicalClinicException(MedicalClinicError.EMAIL_TAKEN, "Patient with this email already exists");
        }
    }

    private Patient findPatient(String email) {
        return patientRepository.findByEmailIgnoreCase(email).orElseThrow(() -> new MedicalClinicException(MedicalClinicError.PATIENT_NOT_FOUND, "Patient not found"));
    }
}
