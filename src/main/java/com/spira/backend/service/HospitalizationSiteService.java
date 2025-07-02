package com.spira.backend.service;

import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.dto.parameter.ParameterDTO;
import com.spira.backend.model.hospitalization.HospitalizationSite;

import java.util.List;

public interface HospitalizationSiteService {
    HospitalizationSite createHospitalizationSite(CreateUpdateParameterDTO createUpdateParameterDTO);
    List<HospitalizationSite> getAllHospitalizationSites();
    HospitalizationSite getHospitalizationSiteById(Long id);
    HospitalizationSite updateHospitalizationSite(Long id, CreateUpdateParameterDTO createUpdateParameterDTO);
    void deleteHospitalizationSite(Long id);
}