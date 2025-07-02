package com.spira.backend.service.impl;

import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.dto.parameter.ParameterDTO;
import com.spira.backend.exception.ResourceNotFoundException;
import com.spira.backend.model.health.HealthPerception;
import com.spira.backend.repository.HealthPerceptionRepository;
import com.spira.backend.service.HealthPerceptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HealthPerceptionServiceImpl implements HealthPerceptionService {

    @Autowired
    private HealthPerceptionRepository healthPerceptionRepository;

    @Override
    public HealthPerception createHealthPerception(CreateUpdateParameterDTO createUpdateParameterDTO) {
        HealthPerception healthPerception = new HealthPerception();
        healthPerception.setPerception(createUpdateParameterDTO.getName());
        return healthPerceptionRepository.save(healthPerception);
    }

    @Override
    public List<HealthPerception> getAllHealthPerceptions() {
        return healthPerceptionRepository.findAll();
    }

    public HealthPerception getHealthPerceptionById(Long id) {
        return healthPerceptionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("HealthPerception not found with id " + id));
    }

    @Override
    public HealthPerception updateHealthPerception(Long id, CreateUpdateParameterDTO createUpdateParameterDTO) {
        Optional<HealthPerception> existingHealthPerception = healthPerceptionRepository.findById(id);
        if (existingHealthPerception.isPresent()) {
            HealthPerception healthPerception = existingHealthPerception.get();
            healthPerception.setPerception(createUpdateParameterDTO.getName());
            return healthPerceptionRepository.save(healthPerception);
        }
        throw new RuntimeException("Health perception not found");
    }

    @Override
    public void deleteHealthPerception(Long id) {
        healthPerceptionRepository.deleteById(id);
    }
}