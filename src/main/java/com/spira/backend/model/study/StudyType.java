package com.spira.backend.model.study;

import jakarta.persistence.*;
import lombok.*;

@Setter
@Getter
@Entity
public class StudyType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

}
