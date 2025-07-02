package com.spira.backend.service;

import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.dto.parameter.ParameterDTO;
import com.spira.backend.model.gender.Gender;
import com.spira.backend.model.study.StudyType;

import java.util.List;

public interface GenderService {
    Gender createGender(CreateUpdateParameterDTO createUpdateParameterDTO);
    List<Gender> getAllGenders();
    Gender getGenderById(Long id);
    Gender updateGender(Long id, CreateUpdateParameterDTO createUpdateParameterDTO);
    void deleteGender(Long id);
}