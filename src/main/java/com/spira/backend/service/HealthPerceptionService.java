package com.spira.backend.service;

import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.dto.parameter.ParameterDTO;
import com.spira.backend.model.health.HealthPerception;

import java.util.List;

public interface HealthPerceptionService {
    HealthPerception createHealthPerception(CreateUpdateParameterDTO createUpdateParameterDTO);
    List<HealthPerception> getAllHealthPerceptions();
    HealthPerception getHealthPerceptionById(Long id);
    HealthPerception updateHealthPerception(Long id, CreateUpdateParameterDTO createUpdateParameterDTO);
    void deleteHealthPerception(Long id);
}