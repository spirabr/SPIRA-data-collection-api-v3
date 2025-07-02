package com.spira.backend.service.impl;

import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.dto.parameter.ParameterDTO;
import com.spira.backend.exception.ResourceNotFoundException;
import com.spira.backend.model.respiratory.RespiratoryInsufficiency;
import com.spira.backend.repository.RespiratoryInsufficiencyRepository;
import com.spira.backend.service.RespiratoryInsufficiencyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RespiratoryInsufficiencyServiceImpl implements RespiratoryInsufficiencyService {

    @Autowired
    private RespiratoryInsufficiencyRepository respiratoryInsufficiencyRepository;

    @Override
    public RespiratoryInsufficiency createRespiratoryInsufficiency(CreateUpdateParameterDTO createUpdateParameterDTO) {
        RespiratoryInsufficiency respiratoryInsufficiency = new RespiratoryInsufficiency();
        respiratoryInsufficiency.setType(createUpdateParameterDTO.getName());
        return respiratoryInsufficiencyRepository.save(respiratoryInsufficiency);
    }

    @Override
    public List<RespiratoryInsufficiency> getAllRespiratoryInsufficiencies() {
        return respiratoryInsufficiencyRepository.findAll();
    }

    public RespiratoryInsufficiency getRespiratoryInsufficiencyById(Long id) {
        return respiratoryInsufficiencyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("RespiratoryInsufficiency not found with id " + id));
    }

    @Override
    public RespiratoryInsufficiency updateRespiratoryInsufficiency(Long id, CreateUpdateParameterDTO createUpdateParameterDTO) {
        Optional<RespiratoryInsufficiency> existingRespiratoryInsufficiency = respiratoryInsufficiencyRepository.findById(id);
        if (existingRespiratoryInsufficiency.isPresent()) {
            RespiratoryInsufficiency respiratoryInsufficiency = existingRespiratoryInsufficiency.get();
            respiratoryInsufficiency.setType(createUpdateParameterDTO.getName());
            return respiratoryInsufficiencyRepository.save(respiratoryInsufficiency);
        }
        throw new RuntimeException("Respiratory insufficiency not found");
    }

    @Override
    public void deleteRespiratoryInsufficiency(Long id) {
        respiratoryInsufficiencyRepository.deleteById(id);
    }
}