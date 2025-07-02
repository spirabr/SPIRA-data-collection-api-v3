package com.spira.backend.model.comorbidity;

import com.spira.backend.model.patient.PatientCollection;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;

@Data
@NoArgsConstructor
@Entity
@Table(name = "patient_comorbidity")
@IdClass(PatientComorbidityId.class)
public class PatientComorbidity {

    @Id
    @ManyToOne
    @JoinColumn(name = "patient_id", nullable = false)
    private PatientCollection patient;

    @Id
    @ManyToOne
    @JoinColumn(name = "comorbidity_id", nullable = false)
    private Comorbidity comorbidity;
}
