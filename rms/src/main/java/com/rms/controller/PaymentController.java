package com.rms.controller;

import com.rms.dto.PaymentRequest;
import com.rms.dto.PaymentResponse;
import com.rms.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    private final PaymentService paymentService;
    public PaymentController(PaymentService paymentService) { this.paymentService = paymentService; }

    @PostMapping public ResponseEntity<PaymentResponse> process(@Valid @RequestBody PaymentRequest req) { return ResponseEntity.status(HttpStatus.CREATED).body(paymentService.process(req)); }
    @GetMapping public ResponseEntity<List<PaymentResponse>> getAll() { return ResponseEntity.ok(paymentService.getAll()); }
}
