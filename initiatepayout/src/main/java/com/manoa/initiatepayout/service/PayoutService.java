package com.manoa.initiatepayout.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.manoa.initiatepayout.dto.PayoutInitialRequestDTO;
import com.manoa.initiatepayout.dto.PayoutInitiateResponseDTO;
import java.time.Instant;
import java.util.UUID;


@Service
public class PayoutService {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final String topic;

    public PayoutService(KafkaTemplate<String, String> kafkaTemplate,
        @org.springframework.beans.factory.annotation.Value("${initiatepayout.topic}") String topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public PayoutInitiateResponseDTO initiateExternalPayout(PayoutInitialRequestDTO payload) {
        String requestID = UUID.randomUUID().toString();
        String value;

        try {
            value = new ObjectMapper().writeValueAsString(payload);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize payload", e);
        }

        kafkaTemplate.send(topic, requestID, value);

        return new PayoutInitiateResponseDTO(requestID, "PENDING", Instant.now().toString());
    }
}
