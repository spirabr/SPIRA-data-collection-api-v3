package com.spira.backend.repository;

import com.spira.backend.model.nicotine.NicotineQuantity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NicotineQuantityRepository extends JpaRepository<NicotineQuantity, Long> {
}