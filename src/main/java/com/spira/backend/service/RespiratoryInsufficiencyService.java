package com.spira.backend.service;

import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.dto.parameter.ParameterDTO;
import com.spira.backend.model.respiratory.RespiratoryInsufficiency;

import java.util.List;

public interface RespiratoryInsufficiencyService {
    RespiratoryInsufficiency createRespiratoryInsufficiency(CreateUpdateParameterDTO createUpdateParameterDTO);
    List<RespiratoryInsufficiency> getAllRespiratoryInsufficiencies();
    RespiratoryInsufficiency getRespiratoryInsufficiencyById(Long id);
    RespiratoryInsufficiency updateRespiratoryInsufficiency(Long id, CreateUpdateParameterDTO createUpdateParameterDTO);
    void deleteRespiratoryInsufficiency(Long id);
}