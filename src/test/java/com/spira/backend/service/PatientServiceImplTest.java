package com.spira.backend.service;

import com.spira.backend.dto.collect.PatientDTO;
import com.spira.backend.model.education.Education;
import com.spira.backend.model.gender.Gender;
import com.spira.backend.model.patient.PatientCollection;
import com.spira.backend.model.smoker.Smoker;
import com.spira.backend.model.study.StudyType;
import com.spira.backend.model.user.User;
import com.spira.backend.repository.*;
import com.spira.backend.service.impl.PatientServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
public class PatientServiceImplTest {

    @Mock
    private PatientCollectionRepository patientCollectionRepository;

    @Mock
    private SmokerRepository smokerRepository;

    @Mock
    private GenderRepository genderRepository;

    @Mock
    private StudyTypeRepository studyTypeRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private EducationRepository educationRepository;

    @Mock
    private KafkaService kafkaService;

    @InjectMocks
    private PatientServiceImpl patientService;

    @Test
    public void testCreatePatient_DeveVincularEscolaridade(){
        Long educationIdEsperado = 3L;

        Smoker smoker = new Smoker();
        smoker.setId(1L);

        Gender gender = new Gender();
        gender.setId(1L);

        StudyType studyType = new StudyType();
        studyType.setId(1L);

        User user = new User();
        user.setId(1L);

        Education education = new Education();
        education.setId(educationIdEsperado);
        education.setLevel("Ensino Superior Completo");

        when(smokerRepository.findById(1L)).thenReturn(Optional.of(smoker));
        when(genderRepository.findById(1L)).thenReturn(Optional.of(gender));
        when(studyTypeRepository.findById(1L)).thenReturn(Optional.of(studyType));
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        when(educationRepository.findById(educationIdEsperado)).thenReturn(Optional.of(education));

        PatientCollection savedPatient = new PatientCollection();
        savedPatient.setId(100L);
        savedPatient.setIdentifier("PAT-TESTE");
        savedPatient.setCollectionSite("Site A");
        savedPatient.setSmoker(smoker);
        savedPatient.setGender(gender);
        savedPatient.setStudyType(studyType);
        savedPatient.setCollectorUser(user);
        savedPatient.setEducation(education);
        savedPatient.setCollectionDate(LocalDateTime.now());

        when(patientCollectionRepository.save(any(PatientCollection.class))).thenReturn(savedPatient);

        PatientDTO inputDto = new PatientDTO(
                null,
                "Site A",
                "PAT-TESTE",
                null,
                1L,
                1L,
                educationIdEsperado,
                70.0,
                1.75,
                "120/80",
                30,
                80,
                16,
                98.0,
                1L,
                1L,
                LocalDateTime.now(),
                null,
                null,
                null,
                null,
                null,
                null,
                null
        );

        PatientDTO savedPatientDTO = patientService.createPatient(inputDto);

        assertNotNull(savedPatientDTO);
        assertEquals(educationIdEsperado, savedPatientDTO.educationId());

        verify(kafkaService, times(1)).sendPatientData(any());
    }

    @Test
    public void testCreatePatient_QuandoNaoEnviadoEscolaridade_DeveSalvarComoNaoInformado(){
        Long educationIdPadrao = 1L;

        Smoker smoker = new Smoker();
        smoker.setId(1L);

        Gender gender = new Gender();
        gender.setId(1L);

        StudyType studyType = new StudyType();
        studyType.setId(1L);

        User user = new User();
        user.setId(1L);

        Education defaultEducation = new Education();
        defaultEducation.setId(educationIdPadrao);
        defaultEducation.setLevel("Não Informado");

        when(smokerRepository.findById(1L)).thenReturn(Optional.of(smoker));
        when(genderRepository.findById(1L)).thenReturn(Optional.of(gender));
        when(studyTypeRepository.findById(1L)).thenReturn(Optional.of(studyType));
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        when(educationRepository.findById(educationIdPadrao)).thenReturn(Optional.of(defaultEducation));

        PatientCollection savedPatient = new PatientCollection();
        savedPatient.setId(101L);
        savedPatient.setIdentifier("PAT-APP-ANTIGO");
        savedPatient.setCollectionSite("Site B");
        savedPatient.setSmoker(smoker);
        savedPatient.setGender(gender);
        savedPatient.setStudyType(studyType);
        savedPatient.setCollectorUser(user);
        savedPatient.setEducation(defaultEducation);
        savedPatient.setCollectionDate(LocalDateTime.now());

        when(patientCollectionRepository.save(any(PatientCollection.class))).thenReturn(savedPatient);

        PatientDTO inputDto = new PatientDTO(
                null,
                "Site B",
                "PAT-APP-ANTIGO",
                null,
                1L,
                1L,
                null,
                70.0,
                1.75,
                "120/80",
                30,
                80,
                16,
                98.0,
                1L,
                1L,
                LocalDateTime.now(),
                null,
                null,
                null,
                null,
                null,
                null,
                null
        );

        PatientDTO resultDTO = patientService.createPatient(inputDto);

        assertNotNull(resultDTO);
        assertEquals(educationIdPadrao, resultDTO.educationId());
        verify(educationRepository, times(1)).findById(educationIdPadrao);


    }
}
