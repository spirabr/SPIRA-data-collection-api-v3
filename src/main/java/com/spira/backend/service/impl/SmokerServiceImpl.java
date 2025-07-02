package com.spira.backend.service.impl;

import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.dto.parameter.ParameterDTO;
import com.spira.backend.exception.ResourceNotFoundException;
import com.spira.backend.model.smoker.Smoker;
import com.spira.backend.repository.SmokerRepository;
import com.spira.backend.service.SmokerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SmokerServiceImpl implements SmokerService {

    @Autowired
    private SmokerRepository smokerRepository;

    @Override
    public Smoker createSmoker(CreateUpdateParameterDTO createUpdateParameterDTO) {
        Smoker smoker = new Smoker();
        smoker.setStatus(createUpdateParameterDTO.getName());
        return smokerRepository.save(smoker);
    }

    @Override
    public List<Smoker> getAllSmokers() {
        return smokerRepository.findAll();
    }

    public Smoker getSmokerById(Long id) {
        return smokerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Smoker not found with id " + id));
    }

    @Override
    public Smoker updateSmoker(Long id, CreateUpdateParameterDTO createUpdateParameterDTO) {
        Optional<Smoker> existingSmoker = smokerRepository.findById(id);
        if (existingSmoker.isPresent()) {
            Smoker smoker = existingSmoker.get();
            smoker.setStatus(createUpdateParameterDTO.getName());
            return smokerRepository.save(smoker);
        }
        throw new RuntimeException("Smoker not found");
    }

    @Override
    public void deleteSmoker(Long id) {
        smokerRepository.deleteById(id);
    }
}