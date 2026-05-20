package com.manoa.initiatepayout.service;

import com.manoa.initiatepayout.avro.PayoutInitialRequestAvro;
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

    private final KafkaTemplate<String, PayoutInitialRequestAvro> kafkaTemplate;
    private final String topic;

    public PayoutService(KafkaTemplate<String, PayoutInitialRequestAvro> kafkaTemplate,
        @org.springframework.beans.factory.annotation.Value("${initiatepayout.topic}") String topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public PayoutInitiateResponseDTO initiateExternalPayout(PayoutInitialRequestDTO payload) {
        String requestID = UUID.randomUUID().toString();
        PayoutInitialRequestAvro event;

        try {
             event = PayoutInitialRequestAvro.newBuilder()
                    .setAmount(Double.valueOf(payload.getAmount().toString()))
                    .setCurrency(payload.getCurrency())
                    .setPurpose(payload.getPurpose())
                    .build();
        } catch (RuntimeException e) {
            throw new RuntimeException("Failed to serialize payload", e);
        }
        kafkaTemplate.send(topic, requestID, event);
        return new PayoutInitiateResponseDTO(requestID, "PENDING", Instant.now().toString());
    }
}
