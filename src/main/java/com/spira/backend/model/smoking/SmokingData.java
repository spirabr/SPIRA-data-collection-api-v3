package com.spira.backend.model.smoking;

import com.spira.backend.model.patient.PatientCollection;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "smoking_data")
public class SmokingData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "patient_collection_id", nullable = false)
    private PatientCollection patientCollection;

    @Column(name = "cigarette_type_id")
    private Long cigaretteTypeId;

    @Column
    private Double carbonMonoxide;

    @Column
    private Double tobaccoLoad;

    @Column(name = "tobacco_load_traditional")
    private Double tobaccoLoadTraditional;

    @Column(name = "tobacco_load_vaping")
    private Double tobaccoLoadVaping;

    @Column(name = "consumption_duration_years")
    private Integer consumptionDurationYears;

    @Column(name = "consumption_duration_months")
    private Integer consumptionDurationMonths;

    @Column(name = "nicotine_quantity_id")
    private Long nicotineQuantityId;

    @Column(name = "consumption_duration_traditional_years")
    private Integer consumptionDurationTraditionalYears;

    @Column(name = "consumption_duration_traditional_months")
    private Integer consumptionDurationTraditionalMonths;

    @Column(name = "consumption_duration_vaping_years")
    private Integer consumptionDurationVapingYears;

    @Column(name = "consumption_duration_vaping_months")
    private Integer consumptionDurationVapingMonths;

    @Column(name = "cessation_time_traditional_years")
    private Integer cessationTimeTraditionalYears;

    @Column(name = "cessation_time_traditional_months")
    private Integer cessationTimeTraditionalMonths;

    @Column(name = "cessation_time_vaping_years")
    private Integer cessationTimeVapingYears;

    @Column(name = "cessation_time_vaping_months")
    private Integer cessationTimeVapingMonths;

    @Column(name = "participation_week")
    private Integer participationWeek;

    @Column(name = "cessation_time_id")
    private Long cessationTimeId;

    @Column(name = "health_perception_id")
    private Long healthPerceptionId;
}
