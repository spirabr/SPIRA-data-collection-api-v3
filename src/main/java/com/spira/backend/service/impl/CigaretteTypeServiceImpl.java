package com.spira.backend.service.impl;

import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.dto.parameter.ParameterDTO;
import com.spira.backend.exception.ResourceNotFoundException;
import com.spira.backend.model.cigarette.CigaretteType;
import com.spira.backend.repository.CigaretteTypeRepository;
import com.spira.backend.service.CigaretteTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CigaretteTypeServiceImpl implements CigaretteTypeService {

    @Autowired
    private CigaretteTypeRepository cigaretteTypeRepository;

    @Override
    public CigaretteType createCigaretteType(CreateUpdateParameterDTO createUpdateParameterDTO) {
        CigaretteType cigaretteType = new CigaretteType();
        cigaretteType.setType(createUpdateParameterDTO.getName());
        return cigaretteTypeRepository.save(cigaretteType);
    }

    @Override
    public List<CigaretteType> getAllCigaretteTypes() {
        return cigaretteTypeRepository.findAll();
    }

    public CigaretteType getCigaretteTypeById(Long id) {
        return cigaretteTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("CigaretteType not found with id " + id));
    }

    @Override
    public CigaretteType updateCigaretteType(Long id, CreateUpdateParameterDTO createUpdateParameterDTO) {
        Optional<CigaretteType> existingCigaretteType = cigaretteTypeRepository.findById(id);
        if (existingCigaretteType.isPresent()) {
            CigaretteType cigaretteType = existingCigaretteType.get();
            cigaretteType.setType(createUpdateParameterDTO.getName());
            return cigaretteTypeRepository.save(cigaretteType);
        }
        throw new RuntimeException("Cigarette type not found");
    }

    @Override
    public void deleteCigaretteType(Long id) {
        cigaretteTypeRepository.deleteById(id);
    }
}