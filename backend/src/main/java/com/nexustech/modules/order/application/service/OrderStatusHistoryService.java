package com.nexustech.modules.order.application.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nexustech.modules.order.application.dto.response.ResponseOrderStatusHistoryDTO;
import com.nexustech.shared.exception.ResourceNotFoundException;
import com.nexustech.modules.order.application.mapper.OrderStatusHistoryMapper;
import com.nexustech.modules.order.infrastructure.repository.OrderRepository;
import com.nexustech.modules.order.infrastructure.repository.OrderStatusHistoryRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderStatusHistoryService {

    private final OrderStatusHistoryRepository orderStatusHistoryRepository;
    private final OrderRepository orderRepository;
    private final OrderStatusHistoryMapper orderStatusHistoryMapper;

    @Transactional(readOnly = true)
    public List<ResponseOrderStatusHistoryDTO> getHistoryByOrderId(Long orderId) {
        if (!orderRepository.existsById(orderId)) {
            throw new ResourceNotFoundException("Order not found with id: " + orderId);
        }
        return orderStatusHistoryRepository.findByOrderIdOrderByChangedAtAsc(orderId)
                .stream()
                .map(orderStatusHistoryMapper::toResponseOrderStatusHistoryDTO)
                .toList();
    }
}
