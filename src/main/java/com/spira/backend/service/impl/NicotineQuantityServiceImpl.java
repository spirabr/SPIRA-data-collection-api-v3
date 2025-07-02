package com.spira.backend.service.impl;

import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.dto.parameter.ParameterDTO;
import com.spira.backend.exception.ResourceNotFoundException;
import com.spira.backend.model.nicotine.NicotineQuantity;
import com.spira.backend.repository.NicotineQuantityRepository;
import com.spira.backend.service.NicotineQuantityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NicotineQuantityServiceImpl implements NicotineQuantityService {

    @Autowired
    private NicotineQuantityRepository nicotineQuantityRepository;

    @Override
    public NicotineQuantity createNicotineQuantity(CreateUpdateParameterDTO createUpdateParameterDTO) {
        NicotineQuantity nicotineQuantity = new NicotineQuantity();
        nicotineQuantity.setAmount(createUpdateParameterDTO.getName());
        return nicotineQuantityRepository.save(nicotineQuantity);
    }

    @Override
    public List<NicotineQuantity> getAllNicotineQuantities() {
        return nicotineQuantityRepository.findAll();
    }

    public NicotineQuantity getNicotineQuantityById(Long id) {
        return nicotineQuantityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("NicotineQuantity not found with id " + id));
    }

    @Override
    public NicotineQuantity updateNicotineQuantity(Long id, CreateUpdateParameterDTO createUpdateParameterDTO) {
        Optional<NicotineQuantity> existingNicotineQuantity = nicotineQuantityRepository.findById(id);
        if (existingNicotineQuantity.isPresent()) {
            NicotineQuantity nicotineQuantity = existingNicotineQuantity.get();
            nicotineQuantity.setAmount(createUpdateParameterDTO.getName());
            return nicotineQuantityRepository.save(nicotineQuantity);
        }
        throw new RuntimeException("Nicotine quantity not found");
    }

    @Override
    public void deleteNicotineQuantity(Long id) {
        nicotineQuantityRepository.deleteById(id);
    }
}