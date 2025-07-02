package com.spira.backend.service.impl;

import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.dto.parameter.ParameterDTO;
import com.spira.backend.exception.ResourceNotFoundException;
import com.spira.backend.model.gender.Gender;
import com.spira.backend.repository.GenderRepository;
import com.spira.backend.service.GenderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GenderServiceImpl implements GenderService {

    @Autowired
    private GenderRepository genderRepository;

    @Override
    public Gender createGender(CreateUpdateParameterDTO createUpdateParameterDTO) {
        Gender gender = new Gender();
        gender.setGender(createUpdateParameterDTO.getName());
        return genderRepository.save(gender);
    }

    @Override
    public List<Gender> getAllGenders() {
        return genderRepository.findAll();
    }

    public Gender getGenderById(Long id) {
        return genderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Gender not found with id " + id));
    }

    @Override
    public Gender updateGender(Long id, CreateUpdateParameterDTO createUpdateParameterDTO) {
        Optional<Gender> existingGender = genderRepository.findById(id);
        if (existingGender.isPresent()) {
            Gender gender = existingGender.get();
            gender.setGender(createUpdateParameterDTO.getName());
            return genderRepository.save(gender);
        }
        throw new RuntimeException("Gender not found");
    }

    @Override
    public void deleteGender(Long id) {
        genderRepository.deleteById(id);
    }
}