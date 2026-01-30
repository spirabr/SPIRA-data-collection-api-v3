package com.spira.backend.service.impl;

import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.exception.ResourceNotFoundException;
import com.spira.backend.model.cessation.CessationTime;
import com.spira.backend.repository.CessationTimeRepository;
import com.spira.backend.service.CessationTimeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CessationTimeServiceImpl implements CessationTimeService {

    @Autowired
    private CessationTimeRepository cessationTimeRepository;

    @Override
    public CessationTime createCessationTime(CreateUpdateParameterDTO createUpdateParameterDTO) {
        CessationTime cessationTime = new CessationTime();
        cessationTime.setTime(createUpdateParameterDTO.getName());
        return cessationTimeRepository.save(cessationTime);
    }

    @Override
    public List<CessationTime> getAllCessationTimes() {
        return cessationTimeRepository.findAll();
    }

    public CessationTime getCessationTimeById(Long id) {
        return cessationTimeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("CessationTime not found with id " + id));
    }

    @Override
    public List<CessationTime> getCessationTimeValid() {
        List<CessationTime> allCessations = cessationTimeRepository.findAll();

        return allCessations.stream()
                .filter(item -> !item.getDeleted())
                .collect(Collectors.toList());
    }

    @Override
    public CessationTime updateCessationTime(Long id, CreateUpdateParameterDTO createUpdateParameterDTO) {
        Optional<CessationTime> existingCessationTime = cessationTimeRepository.findById(id);
        if (existingCessationTime.isPresent()) {
            CessationTime cessationTime = existingCessationTime.get();
            cessationTime.setTime(createUpdateParameterDTO.getName());
            return cessationTimeRepository.save(cessationTime);
        }
        throw new RuntimeException("Cessation time not found");
    }

    @Override
    public void deleteCessationTime(Long id) {
        cessationTimeRepository.deleteById(id);
    }
}