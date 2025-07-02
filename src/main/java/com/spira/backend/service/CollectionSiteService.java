package com.spira.backend.service;

import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.dto.parameter.ParameterDTO;
import com.spira.backend.model.collect.CollectionSite;

import java.util.List;

public interface CollectionSiteService {
    CollectionSite createCollectionSite(CreateUpdateParameterDTO createUpdateParameterDTO);
    List<CollectionSite> getAllCollectionSites();
    CollectionSite getCollectionSiteById(Long id);
    CollectionSite updateCollectionSite(Long id, CreateUpdateParameterDTO createUpdateParameterDTO);
    void deleteCollectionSite(Long id);
}