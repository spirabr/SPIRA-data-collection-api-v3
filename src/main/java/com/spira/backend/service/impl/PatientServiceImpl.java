package com.spira.backend.service.impl;

import com.spira.backend.dto.collect.PatientDTO;
import com.spira.backend.dto.collect.PatientRequestDTO;
import com.spira.backend.dto.collect.RespiratoryInsufficiencyDTO;
import com.spira.backend.dto.collect.SmokingDTO;
import com.spira.backend.model.comorbidity.Comorbidity;
import com.spira.backend.model.gender.Gender;
import com.spira.backend.model.education.Education;
import com.spira.backend.model.patient.PatientCollection;
import com.spira.backend.model.patient.PatientAudio;
import com.spira.backend.model.respiratory.RespiratoryInsufficiencyData;
import com.spira.backend.model.smoking.SmokingData;
import com.spira.backend.model.smoker.Smoker;
import com.spira.backend.model.study.StudyType;
import com.spira.backend.model.user.User;
import com.spira.backend.repository.*;
import com.spira.backend.service.KafkaService;
import com.spira.backend.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Service
public class PatientServiceImpl implements PatientService {

    @Autowired
    private PatientCollectionRepository patientCollectionRepository;

    @Autowired
    private PatientAudioRepository patientAudioRepository;

    @Autowired
    private RespiratoryInsufficiencyDataRepository respiratoryInsufficiencyDataRepository;

    @Autowired
    private SmokingDataRepository smokingDataRepository;

    @Autowired
    private SmokerRepository smokerRepository;

    @Autowired
    private GenderRepository genderRepository;

    @Autowired
    private EducationRepository educationRepository;

    @Autowired
    private StudyTypeRepository studyTypeRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ComorbidityRepository comorbidityRepository;

    @Value("${file.upload.path:/default/path/to/uploads}")
    private String uploadPath;

    @Autowired
    private KafkaService kafkaService;

    @Override
    @Transactional
    public PatientDTO createPatient(PatientDTO patientDTO) {
        Smoker smoker = smokerRepository.findById(patientDTO.smokerId())
                .orElseThrow(() -> new RuntimeException("Smoker not found"));

        Gender gender = genderRepository.findById(patientDTO.genderId())
                .orElseThrow(() -> new RuntimeException("Gender not found"));

        Long educationIdToSearch = patientDTO.educationId() != null ? patientDTO.educationId() : 1L;

        Education education = educationRepository.findById(educationIdToSearch)
                .orElseThrow(() -> new RuntimeException("Education not found"));

        StudyType studyType = studyTypeRepository.findById(patientDTO.studyTypeId())
                .orElseThrow(() -> new RuntimeException("StudyType not found"));

        User collectorUser = userRepository.findById(patientDTO.collectorUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        PatientCollection patient = new PatientCollection();
        patient.setCollectionSite(patientDTO.collectionSite());
        patient.setIdentifier(patientDTO.identifier());
        patient.setOtherComorbidities(patientDTO.otherComorbidities());
        patient.setSmoker(smoker);
        patient.setGender(gender);
        patient.setEducation(education);
        patient.setStudyType(studyType);
        patient.setCollectorUser(collectorUser);
        patient.setWeight(patientDTO.weight());
        patient.setHeight(patientDTO.height());
        patient.setBloodPressure(patientDTO.bloodPressure());
        patient.setAge(patientDTO.age());
        patient.setHeartRate(patientDTO.heartRate());
        patient.setRespiratoryRate(patientDTO.respiratoryRate());
        patient.setSaturation(patientDTO.saturation());
        patient.setCollectionDate(patientDTO.collectionDate());

        PatientCollection savedPatient = patientCollectionRepository.save(patient);

        if (patientDTO.respiratoryInsufficiency() != null) {
            saveRespiratoryInsufficiencyData(savedPatient, patientDTO.respiratoryInsufficiency());
        }

        if (patientDTO.smokingData() != null) {
            saveSmokingData(savedPatient, patientDTO.smokingData());
        }

        if (patientDTO.comorbidityIds() != null && !patientDTO.comorbidityIds().isEmpty()) {
            saveComorbidities(savedPatient, patientDTO.comorbidityIds());
        }

        PatientRequestDTO patientRequestDTO = new PatientRequestDTO(
                patientDTO,
                patientDTO.respiratoryInsufficiency(),
                patientDTO.smokingData()
        );

        //kafkaService.sendPatientData(patientRequestDTO);

        return new PatientDTO(
                savedPatient.getId(),
                savedPatient.getCollectionSite(),
                savedPatient.getIdentifier(),
                savedPatient.getOtherComorbidities(),
                savedPatient.getSmoker().getId(),
                savedPatient.getGender().getId(),
                savedPatient.getEducation().getId(),
                savedPatient.getWeight(),
                savedPatient.getHeight(),
                savedPatient.getBloodPressure(),
                savedPatient.getAge(),
                savedPatient.getHeartRate(),
                savedPatient.getRespiratoryRate(),
                savedPatient.getSaturation(),
                savedPatient.getStudyType().getId(),
                savedPatient.getCollectorUser().getId(),
                savedPatient.getCollectionDate(),
                patientDTO.respiratoryInsufficiency(),
                patientDTO.smokingData(),
                null,
                null,
                null,
                null,
                patientDTO.comorbidityIds()
        );
    }

    private void saveComorbidities(PatientCollection patient, List<Long> comorbidityIds) {
        for (Long comorbidityId : comorbidityIds) {
            Comorbidity comorbidity = comorbidityRepository.findById(comorbidityId)
                    .orElseThrow(() -> new RuntimeException("Comorbidity not found"));

            patient.addComorbidity(comorbidity);
        }
        patientCollectionRepository.save(patient);
    }

    private void saveRespiratoryInsufficiencyData(PatientCollection patient, RespiratoryInsufficiencyDTO respiratoryDTO) {
        RespiratoryInsufficiencyData respiratoryData = new RespiratoryInsufficiencyData();
        respiratoryData.setPatientCollection(patient);
        respiratoryData.setGasometryPa02(respiratoryDTO.gasometryPaO2());
        respiratoryData.setGasometryPaco2(respiratoryDTO.gasometryPaCo2());
        respiratoryData.setGasometryPh(respiratoryDTO.gasometryPH());
        respiratoryData.setHospitalizationDays(respiratoryDTO.hospitalizationDays());
        respiratoryData.setHospitalizationSiteId(respiratoryDTO.hospitalizationSiteId());
        respiratoryData.setRespiratoryInsufficiencyTypeId(respiratoryDTO.respiratoryInsufficiencyTypeId());
        respiratoryData.setHemodynamicAssessment(respiratoryDTO.hemodynamicAssessment());
        respiratoryData.setMedicalDiagnosis(respiratoryDTO.medicalDiagnosis());

        respiratoryInsufficiencyDataRepository.save(respiratoryData);
    }

    private void saveSmokingData(PatientCollection patient, SmokingDTO smokingDTO) {
        SmokingData smokingData = new SmokingData();
        smokingData.setPatientCollection(patient);
        smokingData.setCigaretteTypeId(smokingDTO.cigaretteTypeId());
        smokingData.setCarbonMonoxide(smokingDTO.carbonMonoxide());
        smokingData.setTobaccoLoad(smokingDTO.tobaccoLoad());
        smokingData.setTobaccoLoadTraditional(smokingDTO.tobaccoLoadTraditional());
        smokingData.setTobaccoLoadVaping(smokingDTO.tobaccoLoadVaping());
        smokingData.setConsumptionDurationYears(smokingDTO.consumptionDurationYears());
        smokingData.setConsumptionDurationMonths(smokingDTO.consumptionDurationMonths());
        smokingData.setNicotineQuantityId(smokingDTO.nicotineQuantityId());
        smokingData.setConsumptionDurationTraditionalYears(smokingDTO.consumptionDurationTraditionalYears());
        smokingData.setConsumptionDurationTraditionalMonths(smokingDTO.consumptionDurationTraditionalMonths());
        smokingData.setConsumptionDurationVapingYears(smokingDTO.consumptionDurationVapingYears());
        smokingData.setConsumptionDurationVapingMonths(smokingDTO.consumptionDurationVapingMonths());
        smokingData.setParticipationWeek(smokingDTO.participationWeek());
        smokingData.setCessationTimeTraditionalYears(smokingDTO.cessationTimeTraditionalYears());
        smokingData.setCessationTimeTraditionalMonths(smokingDTO.cessationTimeTraditionalMonths());
        smokingData.setCessationTimeVapingYears(smokingDTO.cessationTimeVapingYears());
        smokingData.setCessationTimeVapingMonths(smokingDTO.cessationTimeVapingMonths());
        smokingData.setCessationTimeId(smokingDTO.cessationTimeId());
        smokingData.setHealthPerceptionId(smokingDTO.healthPerceptionId());

        smokingDataRepository.save(smokingData);
    }

    @Override
    public void uploadAudio(Long patientId, MultipartFile file, String audioType) throws IOException {
        PatientCollection patient = patientCollectionRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        Path rootLocation = Paths.get(uploadPath);

        if (!Files.exists(rootLocation)) {
            Files.createDirectories(rootLocation);
        }

        String originalFilename = file.getOriginalFilename();
        String uniqueFilename = UUID.randomUUID().toString() + "_" + originalFilename;
        Path destinationFile = rootLocation.resolve(Paths.get(uniqueFilename)).normalize().toAbsolutePath();

        try (var inputStream = file.getInputStream()) {
            Files.copy(inputStream, destinationFile);
        }

        PatientAudio patientAudio = new PatientAudio();
        patientAudio.setPatientCollection(patient);
        patientAudio.setAudioType(audioType);
        patientAudio.setFilePath(destinationFile.toString());

        patientAudioRepository.save(patientAudio);
    }
}
