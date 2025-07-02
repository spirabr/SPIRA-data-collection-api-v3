package com.spira.backend.model.patient;

import com.spira.backend.model.patient.PatientCollection;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "patient_audio")
public class PatientAudio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "patient_collection_id", nullable = false)
    private PatientCollection patientCollection;

    @Column(nullable = false)
    private String audioType;

    @Column(nullable = false)
    private String filePath;
}
