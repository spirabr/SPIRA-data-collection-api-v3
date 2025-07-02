package com.spira.backend.model.nicotine;

import jakarta.persistence.*;
import lombok.*;

@Setter
@Getter
@Entity
public class NicotineQuantity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String amount;

}
