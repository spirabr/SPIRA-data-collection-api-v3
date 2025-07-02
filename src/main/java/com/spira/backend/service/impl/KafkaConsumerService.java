package com.spira.backend.service.impl;

import com.spira.backend.dto.collect.PatientRequestDTO;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    private static final Logger logger = LoggerFactory.getLogger(KafkaConsumerService.class);

    public KafkaConsumerService() {
        logger.info("KafkaConsumerService bean created");
    }

    @KafkaListener(topics = "patient-topic", groupId = "my-consumer-group")
    public void listen(PatientRequestDTO patientRequestDTO) {
        System.out.println("Received Patient Request: " + patientRequestDTO);
    }

    @PostConstruct
    public void init() {
        logger.info("KafkaConsumerService initialized");
    }
}
