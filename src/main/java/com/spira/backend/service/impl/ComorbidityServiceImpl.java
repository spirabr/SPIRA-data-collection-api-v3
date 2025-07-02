package com.spira.backend.service.impl;

import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.dto.parameter.ParameterDTO;
import com.spira.backend.exception.ResourceNotFoundException;
import com.spira.backend.model.comorbidity.Comorbidity;
import com.spira.backend.repository.ComorbidityRepository;
import com.spira.backend.service.ComorbidityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ComorbidityServiceImpl implements ComorbidityService {

    @Autowired
    private ComorbidityRepository comorbidityRepository;

    @Override
    public Comorbidity createComorbidity(CreateUpdateParameterDTO createUpdateParameterDTO) {
        Comorbidity comorbidity = new Comorbidity();
        comorbidity.setName(createUpdateParameterDTO.getName());
        return comorbidityRepository.save(comorbidity);
    }

    @Override
    public List<Comorbidity> getAllComorbidities() {
        return comorbidityRepository.findAll();
    }

    public Comorbidity getComorbidityById(Long id) {
        return comorbidityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Comorbidity not found with id " + id));
    }

    @Override
    public Comorbidity updateComorbidity(Long id, CreateUpdateParameterDTO createUpdateParameterDTO) {
        Optional<Comorbidity> existingComorbidity = comorbidityRepository.findById(id);
        if (existingComorbidity.isPresent()) {
            Comorbidity comorbidity = existingComorbidity.get();
            comorbidity.setName(createUpdateParameterDTO.getName());
            return comorbidityRepository.save(comorbidity);
        }
        throw new RuntimeException("Comorbidity not found");
    }

    @Override
    public void deleteComorbidity(Long id) {
        comorbidityRepository.deleteById(id);
    }
}