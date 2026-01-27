package com.spira.backend.service;

import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.dto.parameter.ParameterDTO;
import com.spira.backend.model.cessation.CessationTime;

import java.util.List;

public interface CessationTimeService {
    CessationTime createCessationTime(CreateUpdateParameterDTO createUpdateParameterDTO);
    List<CessationTime> getAllCessationTimes();
    CessationTime getCessationTimeById(Long id);
    List<CessationTime> getCessationTimeValid();
    CessationTime updateCessationTime(Long id, CreateUpdateParameterDTO createUpdateParameterDTO);
    void deleteCessationTime(Long id);
}