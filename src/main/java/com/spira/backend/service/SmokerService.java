package com.spira.backend.service;

import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.dto.parameter.ParameterDTO;
import com.spira.backend.model.smoker.Smoker;

import java.util.List;

public interface SmokerService {
    Smoker createSmoker(CreateUpdateParameterDTO createUpdateParameterDTO);
    List<Smoker> getAllSmokers();
    Smoker getSmokerById(Long id);
    Smoker updateSmoker(Long id, CreateUpdateParameterDTO createUpdateParameterDTO);
    void deleteSmoker(Long id);
}