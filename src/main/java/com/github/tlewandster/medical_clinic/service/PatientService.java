package com.github.tlewandster.medical_clinic.service;

import com.github.tlewandster.medical_clinic.dto.CreatePatientCommand;
import com.github.tlewandster.medical_clinic.dto.PatientDto;
import com.github.tlewandster.medical_clinic.dto.UpdatePatientCommand;
import com.github.tlewandster.medical_clinic.exception.EmailAlreadyExistsException;
import com.github.tlewandster.medical_clinic.mapper.PatientMapper;
import com.github.tlewandster.medical_clinic.model.Patient;
import com.github.tlewandster.medical_clinic.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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

    public Optional<PatientDto> findByEmail(String email) {
        return patientRepository.findByEmail(email)
                .map(patientMapper::toDto);
    }

    public void deleteByEmail(String email) {
        patientRepository.findByEmail(email).ifPresent(patientRepository::remove);
    }

    public Optional<PatientDto> updateByEmail(String email, UpdatePatientCommand command) {
        return patientRepository.findByEmail(email)
                .map(existing -> {
                    if (!email.equalsIgnoreCase(command.email())) {
                        checkIfEmailExists(command.email());
                    }
                    patientMapper.update(command, existing);
                    return patientRepository.save(existing);
                })
                .map(patientMapper::toDto);
    }

    public Optional<PatientDto> changePassword(String email, String oldPassword, String newPassword) {
        return patientRepository.findByEmail(email)
                .map(existing -> {
                    existing.changePassword(oldPassword, newPassword);
                    return patientMapper.toDto(patientRepository.save(existing));
                });
    }

    private void checkIfEmailExists(String email) {
        if (patientRepository.findByEmail(email).isPresent()) {
            throw new EmailAlreadyExistsException(email);
        }
    }
}
