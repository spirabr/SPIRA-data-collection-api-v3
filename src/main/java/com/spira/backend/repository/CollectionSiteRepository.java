package com.spira.backend.repository;

import com.spira.backend.model.collect.CollectionSite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CollectionSiteRepository extends JpaRepository<CollectionSite, Long> {
}