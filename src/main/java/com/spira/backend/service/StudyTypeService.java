package com.spira.backend.service;

import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.dto.parameter.ParameterDTO;
import com.spira.backend.model.study.StudyType;

import java.util.List;

public interface StudyTypeService {
    StudyType createStudyType(CreateUpdateParameterDTO createUpdateParameterDTO);
    List<StudyType> getAllStudyTypes();
    StudyType getStudyTypeById(Long id);
    StudyType updateStudyType(Long id, CreateUpdateParameterDTO createUpdateParameterDTO);
    void deleteStudyType(Long id);
}

