package com.spira.backend.service.impl;

import com.spira.backend.model.education.Education;
import com.spira.backend.repository.EducationRepository;
import com.spira.backend.service.EducationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EducationServiceImpl implements EducationService {

    @Autowired
    private EducationRepository educationRepository;

    @Override
    public List<Education> getAllEducations(){
        List<Education> allEducation = educationRepository.findAll();
        return allEducation.stream()
                .filter(e -> !e.getLevel().equalsIgnoreCase("Não Informado"))
                .toList();
    }
}
