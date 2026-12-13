package com.github.tlewandster.medical_clinic.repository;

import com.github.tlewandster.medical_clinic.model.Patient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryPatientRepository implements PatientRepository{
    private final Map<Long,Patient> patients = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    @Override
    public Patient save(Patient patient) {
        if (patient.getId() == null) {
            patient.setId(nextId.getAndIncrement());
        }
        patients.put(patient.getId(), patient);
        return patient;
    }

    @Override
    public Optional<Patient> findByEmail(String email) {
        return patients.values().stream()
                .filter(patient -> email.equalsIgnoreCase(patient.getEmail()))
                .findFirst();
    }

    @Override
    public List<Patient> findAll() {
        return List.copyOf(patients.values());
    }

    @Override
    public void remove(Patient patient) {
        patients.remove(patient.getId());
    }
}
