package com.spira.backend.service.impl;

import com.spira.backend.dto.collect.PatientRequestDTO;
import com.spira.backend.service.KafkaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaServiceImpl implements KafkaService {

    private static final String PATIENT_TOPIC = "patient-topic";

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    @Override
    public void sendPatientData(PatientRequestDTO patientRequestDTO) {
        if (kafkaTemplate != null) {
            kafkaTemplate.send(PATIENT_TOPIC, patientRequestDTO);
            System.out.println("Message sent to Kafka topic: " + PATIENT_TOPIC);
        } else {
            System.out.println("KafkaTemplate is null. Unable to send message.");
        }
    }
}
