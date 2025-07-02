package com.spira.backend.model.collect;

import jakarta.persistence.*;
import lombok.*;

@Setter
@Getter
@Entity
public class CollectionSite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

}
