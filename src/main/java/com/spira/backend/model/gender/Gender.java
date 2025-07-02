package com.spira.backend.model.gender;

import jakarta.persistence.*;
import lombok.*;

@Setter
@Getter
@Entity
public class Gender {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String gender;

}
