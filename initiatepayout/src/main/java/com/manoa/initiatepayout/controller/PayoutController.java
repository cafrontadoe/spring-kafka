package com.manoa.initiatepayout.controller;

import com.manoa.initiatepayout.dto.PayoutInitialRequestDTO;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.manoa.initiatepayout.dto.PayoutInitiateResponseDTO;
import com.manoa.initiatepayout.service.PayoutService;

@RestController
@RequestMapping("/payout")
public class PayoutController {

    private final PayoutService payoutService;

    public PayoutController(PayoutService payoutService) {
        this.payoutService = payoutService;
    }

    @PostMapping(value="/initiate", consumes = MediaType.APPLICATION_JSON_VALUE,
    produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<PayoutInitiateResponseDTO> initiatePayout(@Valid @RequestBody PayoutInitialRequestDTO payload) {
        PayoutInitiateResponseDTO payoutResponse = payoutService.initiateExternalPayout(payload);
        return ResponseEntity.ok(payoutResponse);
    }
    
}
