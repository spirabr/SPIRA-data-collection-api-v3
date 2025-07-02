package com.spira.backend.service;

import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.dto.parameter.ParameterDTO;
import com.spira.backend.model.cigarette.CigaretteType;

import java.util.List;

public interface CigaretteTypeService {
    CigaretteType createCigaretteType(CreateUpdateParameterDTO createUpdateParameterDTO);
    List<CigaretteType> getAllCigaretteTypes();
    CigaretteType getCigaretteTypeById(Long id);
    CigaretteType updateCigaretteType(Long id, CreateUpdateParameterDTO createUpdateParameterDTO);
    void deleteCigaretteType(Long id);
}