package com.github.tlewandster.medical_clinic.controller;

import com.github.tlewandster.medical_clinic.model.Patient;
import com.github.tlewandster.medical_clinic.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {
    private final PatientService patientService;

    @GetMapping
    public List<Patient> findAll() {
        return patientService.findAll();
    }

    @GetMapping(params = "email")
    public ResponseEntity<Patient> findByEmail(@RequestParam String email) {
        return patientService.findByEmail(email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Patient> add(@RequestBody Patient newPatient) {
        Patient saved = patientService.add(newPatient);
        return ResponseEntity.created(URI.create("/patients/" + saved.getId())).body(saved);
    }

    @DeleteMapping(params = "email")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteByEmail(@RequestParam String email) {
        patientService.deleteByEmail(email);
    }

    @PutMapping(params = "email")
    public ResponseEntity<Patient> updateByEmail(@RequestParam String email, @RequestBody Patient patient) {
        return patientService.updateByEmail(email, patient)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping(path = "/password")
    public ResponseEntity<Void> changePassword(@RequestParam String email, @RequestBody ChangePasswordRequest req) {
        if (req.oldPassword()==null || !StringUtils.hasText(req.newPassword())) {
            return ResponseEntity.badRequest().build();
        }
        return patientService.changePassword(email, req.oldPassword(), req.newPassword())
                .map(patient -> ResponseEntity.noContent().<Void>build())
                .orElse(ResponseEntity.notFound().build());
    }
}
