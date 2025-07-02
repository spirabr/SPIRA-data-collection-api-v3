package com.spira.backend.service.impl;

import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.dto.parameter.ParameterDTO;
import com.spira.backend.exception.ResourceNotFoundException;
import com.spira.backend.model.collect.CollectionSite;
import com.spira.backend.repository.CollectionSiteRepository;
import com.spira.backend.service.CollectionSiteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CollectionSiteServiceImpl implements CollectionSiteService {

    @Autowired
    private CollectionSiteRepository collectionSiteRepository;

    @Override
    public CollectionSite createCollectionSite(CreateUpdateParameterDTO createUpdateParameterDTO) {
        CollectionSite collectionSite = new CollectionSite();
        collectionSite.setName(createUpdateParameterDTO.getName());
        return collectionSiteRepository.save(collectionSite);
    }

    @Override
    public List<CollectionSite> getAllCollectionSites() {
        return collectionSiteRepository.findAll();
    }

    public CollectionSite getCollectionSiteById(Long id) {
        return collectionSiteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("CollectionSite not found with id " + id));
    }

    @Override
    public CollectionSite updateCollectionSite(Long id, CreateUpdateParameterDTO createUpdateParameterDTO) {
        Optional<CollectionSite> existingCollectionSite = collectionSiteRepository.findById(id);
        if (existingCollectionSite.isPresent()) {
            CollectionSite collectionSite = existingCollectionSite.get();
            collectionSite.setName(createUpdateParameterDTO.getName());
            return collectionSiteRepository.save(collectionSite);
        }
        throw new RuntimeException("Collection site not found");
    }

    @Override
    public void deleteCollectionSite(Long id) {
        collectionSiteRepository.deleteById(id);
    }
}