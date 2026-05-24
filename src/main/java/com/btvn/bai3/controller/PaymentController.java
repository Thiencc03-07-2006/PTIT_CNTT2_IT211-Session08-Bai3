package com.btvn.bai3.controller;
import com.btvn.bai3.model.dto.RefundRequest;
import com.btvn.bai3.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/domestic")
    public ResponseEntity<String> domestic(@RequestBody Map<String, Object> body) {
        Double amount = Double.valueOf(body.get("amount").toString());
        String currency = body.get("currency").toString();
        return ResponseEntity.ok(paymentService.processDomesticPayment(amount, currency));
    }

    @PostMapping("/international")
    public ResponseEntity<String> international(@RequestBody Map<String, Object> body) {
        Double amount = Double.valueOf(body.get("amount").toString());
        String currency = body.get("currency").toString();
        return ResponseEntity.ok(paymentService.processInternationalPayment(amount, currency));
    }

    @PostMapping("/refund")
    public ResponseEntity<String> refund(@Valid @RequestBody RefundRequest request) {
        return ResponseEntity.ok(paymentService.processRefund(request));
    }
}
