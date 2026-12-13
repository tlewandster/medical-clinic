package com.github.tlewandster.medical_clinic.mapper;

import com.github.tlewandster.medical_clinic.dto.CreatePatientCommand;
import com.github.tlewandster.medical_clinic.dto.PatientDto;
import com.github.tlewandster.medical_clinic.dto.UpdatePatientCommand;
import com.github.tlewandster.medical_clinic.model.Patient;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface PatientMapper {
    PatientDto toDto(Patient patient);

    Patient toEntity(CreatePatientCommand command);

    @Mapping(target = "id", ignore = true)
    void update(UpdatePatientCommand command, @MappingTarget Patient patient);
}
