package com.spira.backend.service.impl;

import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.dto.parameter.ParameterDTO;
import com.spira.backend.exception.ResourceNotFoundException;
import com.spira.backend.model.hospitalization.HospitalizationSite;
import com.spira.backend.repository.HospitalizationSiteRepository;
import com.spira.backend.service.HospitalizationSiteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HospitalizationSiteServiceImpl implements HospitalizationSiteService {

    @Autowired
    private HospitalizationSiteRepository hospitalizationSiteRepository;

    @Override
    public HospitalizationSite createHospitalizationSite(CreateUpdateParameterDTO createUpdateParameterDTO) {
        HospitalizationSite hospitalizationSite = new HospitalizationSite();
        hospitalizationSite.setSite(createUpdateParameterDTO.getName());
        return hospitalizationSiteRepository.save(hospitalizationSite);
    }

    @Override
    public List<HospitalizationSite> getAllHospitalizationSites() {
        return hospitalizationSiteRepository.findAll();
    }

    public HospitalizationSite getHospitalizationSiteById(Long id) {
        return hospitalizationSiteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("HospitalizationSite not found with id " + id));
    }

    @Override
    public HospitalizationSite updateHospitalizationSite(Long id, CreateUpdateParameterDTO createUpdateParameterDTO) {
        Optional<HospitalizationSite> existingHospitalizationSite = hospitalizationSiteRepository.findById(id);
        if (existingHospitalizationSite.isPresent()) {
            HospitalizationSite hospitalizationSite = existingHospitalizationSite.get();
            hospitalizationSite.setSite(createUpdateParameterDTO.getName());
            return hospitalizationSiteRepository.save(hospitalizationSite);
        }
        throw new RuntimeException("Hospitalization site not found");
    }

    @Override
    public void deleteHospitalizationSite(Long id) {
        hospitalizationSiteRepository.deleteById(id);
    }
}