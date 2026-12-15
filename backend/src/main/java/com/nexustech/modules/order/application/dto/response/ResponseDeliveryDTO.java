package com.nexustech.modules.order.application.dto.response;

import java.time.LocalDateTime;

import com.nexustech.modules.order.domain.enums.DeliveryStatusEnum;

public record ResponseDeliveryDTO(
        Long id,
        Long orderId,
        Long assignedByAccountId,
        Long confirmedByAccountId,
        String carrier,
        DeliveryStatusEnum status,
        LocalDateTime confirmedAt,
        LocalDateTime createdAt) {
}
