package com.nexustech.modules.order.presentation.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nexustech.modules.order.application.dto.response.ResponseOrderStatusHistoryDTO;
import com.nexustech.modules.order.application.service.OrderStatusHistoryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/order-status-history")
@RequiredArgsConstructor
public class OrderStatusHistoryController {

    private final OrderStatusHistoryService orderStatusHistoryService;

    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<ResponseOrderStatusHistoryDTO>> getHistoryByOrderId(@PathVariable Long orderId) {
        return ResponseEntity.ok(orderStatusHistoryService.getHistoryByOrderId(orderId));
    }
}
