package com.spira.backend.dto.collect;

public record SmokingDTO(
        Long id,
        String identifier,
        Long cigaretteTypeId,
        Double carbonMonoxide,
        Double tobaccoLoad,
        Double tobaccoLoadTraditional,
        Double tobaccoLoadVaping,
        Integer consumptionDurationYears,
        Integer consumptionDurationMonths,
        Long nicotineQuantityId,
        Integer consumptionDurationTraditionalYears,
        Integer consumptionDurationTraditionalMonths,
        Integer consumptionDurationVapingYears,
        Integer consumptionDurationVapingMonths,
        Integer cessationTimeTraditionalYears,
        Integer cessationTimeTraditionalMonths,
        Integer cessationTimeVapingYears,
        Integer cessationTimeVapingMonths,
        Integer participationWeek,
        Long cessationTimeId,
        Long healthPerceptionId
) {}
