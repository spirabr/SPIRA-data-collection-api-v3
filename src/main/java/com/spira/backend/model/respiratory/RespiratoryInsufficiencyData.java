package com.spira.backend.model.respiratory;

import com.spira.backend.model.patient.PatientCollection;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "respiratory_insufficiency_data")
public class RespiratoryInsufficiencyData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "patient_collection_id", nullable = false)
    private PatientCollection patientCollection;

    @Column(name = "gasometry_pa02")
    private Double gasometryPa02;

    @Column(name = "gasometry_paco2")
    private Double gasometryPaco2;

    @Column(name = "gasometry_ph")
    private Double gasometryPh;

    @Column(name = "hospitalization_days")
    private Integer hospitalizationDays;

    @Column(name = "hospitalization_site_id")
    private Long hospitalizationSiteId;

    @Column(name = "respiratory_insufficiency_type_id")
    private Long respiratoryInsufficiencyTypeId;

    @Column(name = "hemodynamic_assessment")
    private String hemodynamicAssessment;

    @Column(name = "medical_diagnosis")
    private String medicalDiagnosis;
}
