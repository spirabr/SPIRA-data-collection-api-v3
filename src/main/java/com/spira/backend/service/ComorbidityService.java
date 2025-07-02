package com.spira.backend.service;

import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.dto.parameter.ParameterDTO;
import com.spira.backend.model.comorbidity.Comorbidity;

import java.util.List;

public interface ComorbidityService {
    Comorbidity createComorbidity(CreateUpdateParameterDTO createUpdateParameterDTO);
    List<Comorbidity> getAllComorbidities();
    Comorbidity getComorbidityById(Long id);
    Comorbidity updateComorbidity(Long id, CreateUpdateParameterDTO createUpdateParameterDTO);
    void deleteComorbidity(Long id);
}