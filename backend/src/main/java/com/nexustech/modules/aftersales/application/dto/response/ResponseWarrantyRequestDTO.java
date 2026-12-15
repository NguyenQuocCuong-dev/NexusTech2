package com.nexustech.modules.aftersales.application.dto.response;

import java.time.LocalDateTime;

import com.nexustech.modules.aftersales.domain.enums.WarrantyRequestStatusEnum;

public record ResponseWarrantyRequestDTO(
        Long id,
        Long customerId,
        Long orderItemId,
        Long productVariantId,
        String productVariantSku,
        Long intakeByAccountId,
        Long assignedToAccountId,
        String description,
        WarrantyRequestStatusEnum status,
        LocalDateTime createdAt) {
}
