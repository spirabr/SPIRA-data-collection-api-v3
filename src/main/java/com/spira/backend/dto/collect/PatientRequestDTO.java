package com.spira.backend.dto.collect;

public record PatientRequestDTO(
        PatientDTO patient,
        RespiratoryInsufficiencyDTO respiratoryInsufficiency,
        SmokingDTO smokingData
) {}

