package com.spira.backend.service.impl;

import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.exception.ResourceNotFoundException;
import com.spira.backend.model.study.StudyType;
import com.spira.backend.repository.StudyTypeRepository;
import com.spira.backend.service.StudyTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudyTypeServiceImpl implements StudyTypeService {

    @Autowired
    private StudyTypeRepository studyTypeRepository;

    @Override
    public StudyType createStudyType(CreateUpdateParameterDTO createUpdateParameterDTO) {
        StudyType studyType = new StudyType();
        studyType.setName(createUpdateParameterDTO.getName());
        return studyTypeRepository.save(studyType);
    }

    @Override
    public List<StudyType> getAllStudyTypes() {
        return studyTypeRepository.findAll();
    }

    public StudyType getStudyTypeById(Long id) {
        return studyTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("StudyType not found with id " + id));
    }


    @Override
    public StudyType updateStudyType(Long id, CreateUpdateParameterDTO createUpdateParameterDTO) {
        Optional<StudyType> existingStudyType = studyTypeRepository.findById(id);
        if (existingStudyType.isPresent()) {
            StudyType studyType = existingStudyType.get();
            studyType.setName(createUpdateParameterDTO.getName());
            return studyTypeRepository.save(studyType);
        }
        throw new RuntimeException("Study type not found");
    }

    @Override
    public void deleteStudyType(Long id) {
        studyTypeRepository.deleteById(id);
    }
}

