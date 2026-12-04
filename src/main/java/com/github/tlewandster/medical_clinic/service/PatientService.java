package com.github.tlewandster.medical_clinic.service;

import com.github.tlewandster.medical_clinic.exception.EmailAlreadyExistsException;
import com.github.tlewandster.medical_clinic.exception.InvalidCurrentPasswordException;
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

    public Patient add(Patient newPatient) {
        String newPatientEmail = newPatient.getEmail();
        checkIfEmailExists(newPatientEmail);
        newPatient.setId(null);
        return patientRepository.save(newPatient);
    }

    public List<Patient> findAll() {
        return patientRepository.findAll();
    }

    public Optional<Patient> findByEmail(String email) {
        return patientRepository.findByEmail(email);
    }

    public void deleteByEmail(String email) {
        findByEmail(email).ifPresent(patientRepository::remove);
    }

    public Optional<Patient> updateByEmail(String email, Patient changes) {
        return patientRepository.findByEmail(email)
                .map(existing -> {
                    if (!email.equalsIgnoreCase(changes.getEmail())) {
                        checkIfEmailExists(changes.getEmail());
                    }
                    existing.setEmail(changes.getEmail());
                    existing.setPassword(changes.getPassword());
                    existing.setIdCardNo(changes.getIdCardNo());
                    existing.setFirstName(changes.getFirstName());
                    existing.setLastName(changes.getLastName());
                    existing.setPhoneNumber(changes.getPhoneNumber());
                    existing.setBirthday(changes.getBirthday());
                    return patientRepository.save(existing);
                });
    }

    private void checkIfEmailExists(String email) {
        if (patientRepository.findByEmail(email).isPresent()) {
            throw new EmailAlreadyExistsException(email);
        }
    }

    public Optional<Patient> changePassword(String email, String oldPassword, String newPassword) {
        return patientRepository.findByEmail(email)
                .map(existing -> {
                    if(!oldPassword.equals(existing.getPassword())){
                        throw new InvalidCurrentPasswordException();
                    }
                    existing.setPassword(newPassword);
                    return patientRepository.save(existing);
                });
    }
}
