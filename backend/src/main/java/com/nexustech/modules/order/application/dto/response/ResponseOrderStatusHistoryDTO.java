package com.nexustech.modules.order.application.dto.response;

import java.time.LocalDateTime;

import com.nexustech.modules.order.domain.enums.OrderStatusEnum;

public record ResponseOrderStatusHistoryDTO(
        Long id,
        Long orderId,
        OrderStatusEnum status,
        Long changedByAccountId,
        LocalDateTime changedAt) {
}
