package com.github.tlewandster.medical_clinic.controller;

import com.github.tlewandster.medical_clinic.dto.CreatePatientCommand;
import com.github.tlewandster.medical_clinic.dto.ChangePasswordCommand;
import com.github.tlewandster.medical_clinic.dto.PatientDto;
import com.github.tlewandster.medical_clinic.dto.UpdatePatientCommand;
import com.github.tlewandster.medical_clinic.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {
    private final PatientService patientService;

    @GetMapping
    public List<PatientDto> findAll() {
        return patientService.findAll();
    }

    @GetMapping(params = "email")
    public ResponseEntity<PatientDto> findByEmail(@RequestParam String email) {
        return patientService.findByEmail(email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<PatientDto> add(@Valid @RequestBody CreatePatientCommand command) {
        PatientDto saved = patientService.add(command);
        return ResponseEntity.created(URI.create("/patients/" + saved.id())).body(saved);
    }

    @DeleteMapping(params = "email")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteByEmail(@RequestParam String email) {
        patientService.deleteByEmail(email);
    }

    @PutMapping(params = "email")
    public ResponseEntity<PatientDto> updateByEmail(@RequestParam String email, @Valid @RequestBody UpdatePatientCommand command) {
        return patientService.updateByEmail(email, command)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping(path = "/password")
    public ResponseEntity<Void> changePassword(@RequestParam String email, @Valid @RequestBody ChangePasswordCommand command) {
        return patientService.changePassword(email, command.oldPassword(), command.newPassword())
                .map(patient -> ResponseEntity.noContent().<Void>build())
                .orElse(ResponseEntity.notFound().build());
    }
}
