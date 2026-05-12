package com.spira.backend.model.patient;

import com.spira.backend.model.comorbidity.Comorbidity;
import com.spira.backend.model.education.Education;
import com.spira.backend.model.gender.Gender;
import com.spira.backend.model.smoker.Smoker;
import com.spira.backend.model.study.StudyType;
import com.spira.backend.model.user.User;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Data
@NoArgsConstructor
@Entity
@Table(name = "patient_collection")
public class PatientCollection {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String collectionSite;

    @Column(nullable = false, unique = true)
    private String identifier;

    @Column(length = 400)
    private String otherComorbidities;

    @ManyToOne
    @JoinColumn(name = "smoker_id", nullable = false)
    private Smoker smoker;

    @ManyToOne
    @JoinColumn(name = "gender_id", nullable = false)
    private Gender gender;

    @ManyToOne
    @JoinColumn(name="education_id", nullable = false)
    private Education education;

    @Column
    private Double weight;

    @Column
    private Double height;

    @Column(length = 7)
    private String bloodPressure;

    private Integer age;
    private Integer heartRate;
    private Integer respiratoryRate;

    @Column
    private Double saturation;

    @ManyToOne
    @JoinColumn(name = "study_type_id", nullable = false)
    private StudyType studyType;

    @ManyToOne
    @JoinColumn(name = "collector_user_id", nullable = false)
    private User collectorUser;

    @Column(nullable = false)
    private LocalDateTime collectionDate;

    @ManyToMany
    @JoinTable(
            name = "patient_comorbidity",
            joinColumns = @JoinColumn(name = "patient_collection_id"),
            inverseJoinColumns = @JoinColumn(name = "comorbidity_id")
    )
    private Set<Comorbidity> comorbidities = new HashSet<>();

    public void addComorbidity(Comorbidity comorbidity) {
        this.comorbidities.add(comorbidity);
    }

}
