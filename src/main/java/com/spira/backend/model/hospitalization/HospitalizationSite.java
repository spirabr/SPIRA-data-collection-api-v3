package com.spira.backend.model.hospitalization;

import jakarta.persistence.*;
import lombok.*;

@Setter
@Getter
@Entity
public class HospitalizationSite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String site;

}