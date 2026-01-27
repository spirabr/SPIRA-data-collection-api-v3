package com.spira.backend.model.cessation;

import jakarta.persistence.*;
import lombok.*;

@Setter
@Getter
@Entity
public class CessationTime {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String time;

    private Boolean excluido;
}
