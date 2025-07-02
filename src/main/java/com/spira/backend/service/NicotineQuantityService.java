package com.spira.backend.service;

import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.dto.parameter.ParameterDTO;
import com.spira.backend.model.nicotine.NicotineQuantity;

import java.util.List;

public interface NicotineQuantityService {
    NicotineQuantity createNicotineQuantity(CreateUpdateParameterDTO createUpdateParameterDTO);
    List<NicotineQuantity> getAllNicotineQuantities();
    NicotineQuantity getNicotineQuantityById(Long id);
    NicotineQuantity updateNicotineQuantity(Long id, CreateUpdateParameterDTO createUpdateParameterDTO);
    void deleteNicotineQuantity(Long id);
}