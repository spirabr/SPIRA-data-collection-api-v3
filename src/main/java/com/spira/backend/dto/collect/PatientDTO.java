package com.spira.backend.dto.collect;

import java.time.LocalDateTime;
import java.util.List;

public record PatientDTO(
        Long id,
        String collectionSite,
        String identifier,
        String otherComorbidities,
        Long smokerId,
        Long genderId,
        Long educationId,
        Double weight,
        Double height,
        String bloodPressure,
        Integer age,
        Integer heartRate,
        Integer respiratoryRate,
        Double saturation,
        Long studyTypeId,
        Long collectorUserId,
        LocalDateTime collectionDate,
        RespiratoryInsufficiencyDTO respiratoryInsufficiency,
        SmokingDTO smokingData,
        byte[] audioNoise,
        byte[] audioVocal,
        byte[] audioSentence,
        byte[] audioNurseryRhyme,
        List<Long> comorbidityIds
) {}
