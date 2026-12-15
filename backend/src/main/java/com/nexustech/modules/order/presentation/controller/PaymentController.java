package com.nexustech.modules.order.presentation.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nexustech.modules.order.application.dto.request.RequestCreatePaymentDTO;
import com.nexustech.modules.order.application.dto.request.RequestUpdatePaymentStatusDTO;
import com.nexustech.modules.order.application.dto.response.ResponsePaymentDTO;
import com.nexustech.modules.order.domain.enums.PaymentStatusEnum;
import com.nexustech.modules.order.application.service.PaymentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<ResponsePaymentDTO> createPayment(@Valid @RequestBody RequestCreatePaymentDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(paymentService.createPayment(request));
    }

    @GetMapping
    public ResponseEntity<List<ResponsePaymentDTO>> getAllPayments() {
        return ResponseEntity.ok(paymentService.getAllPayments());
    }

    @GetMapping(params = "status")
    public ResponseEntity<List<ResponsePaymentDTO>> getPaymentsByStatus(@RequestParam PaymentStatusEnum status) {
        return ResponseEntity.ok(paymentService.getPaymentsByStatus(status));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponsePaymentDTO> getPaymentById(@PathVariable Long id) {
        return ResponseEntity.ok(paymentService.getPaymentById(id));
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<ResponsePaymentDTO>> getPaymentsByOrderId(@PathVariable Long orderId) {
        return ResponseEntity.ok(paymentService.getPaymentsByOrderId(orderId));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ResponsePaymentDTO> updatePaymentStatus(
            @PathVariable Long id,
            @Valid @RequestBody RequestUpdatePaymentStatusDTO request) {
        return ResponseEntity.ok(paymentService.updatePaymentStatus(id, request));
    }
}
