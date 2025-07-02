package com.spira.backend.dto.collect;

public record RespiratoryInsufficiencyDTO(
        Long id,
        String identifier,
        Double gasometryPaO2,
        Double gasometryPaCo2,
        Double gasometryPH,
        Integer hospitalizationDays,
        Long hospitalizationSiteId,
        Long respiratoryInsufficiencyTypeId,
        String hemodynamicAssessment,
        String medicalDiagnosis
) {}
