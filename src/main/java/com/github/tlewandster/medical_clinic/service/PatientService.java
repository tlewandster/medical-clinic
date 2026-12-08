package com.github.tlewandster.medical_clinic.service;

import com.github.tlewandster.medical_clinic.dto.CreatePatientCommand;
import com.github.tlewandster.medical_clinic.dto.PatientDto;
import com.github.tlewandster.medical_clinic.dto.UpdatePatientCommand;
import com.github.tlewandster.medical_clinic.exception.EmailAlreadyExistsException;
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

    public PatientDto add(CreatePatientCommand command) {
        checkIfEmailExists(command.email());
        Patient patient = Patient.builder()
                .email(command.email())
                .password(command.password())
                .idCardNo(command.idCardNo())
                .firstName(command.firstName())
                .lastName(command.lastName())
                .phoneNumber(command.phoneNumber())
                .birthday(command.birthday())
                .build();
        return toDto(patientRepository.save(patient));
    }

    public List<PatientDto> findAll() {
        return patientRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    public Optional<PatientDto> findByEmail(String email) {
        return patientRepository.findByEmail(email)
                .map(this::toDto);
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
                    existing.setEmail(command.email());
                    existing.setIdCardNo(command.idCardNo());
                    existing.setFirstName(command.firstName());
                    existing.setLastName(command.lastName());
                    existing.setPhoneNumber(command.phoneNumber());
                    existing.setBirthday(command.birthday());
                    return patientRepository.save(existing);
                })
                .map(this::toDto);
    }

    public Optional<PatientDto> changePassword(String email, String oldPassword, String newPassword) {
        return patientRepository.findByEmail(email)
                .map(existing -> {
                    existing.changePassword(oldPassword,newPassword);
                    return toDto(patientRepository.save(existing));
                });
    }

    private void checkIfEmailExists(String email) {
        if (patientRepository.findByEmail(email).isPresent()) {
            throw new EmailAlreadyExistsException(email);
        }
    }

    private PatientDto toDto(Patient patient) {
        return new PatientDto(
                patient.getId(),
                patient.getEmail(),
                patient.getFirstName(),
                patient.getLastName(),
                patient.getPhoneNumber(),
                patient.getBirthday()
        );
    }
}
