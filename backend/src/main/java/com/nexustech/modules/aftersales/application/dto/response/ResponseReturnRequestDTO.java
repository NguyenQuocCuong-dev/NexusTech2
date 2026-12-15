package com.nexustech.modules.aftersales.application.dto.response;

import java.time.LocalDateTime;

import com.nexustech.modules.aftersales.domain.enums.ReturnRequestStatusEnum;

public record ResponseReturnRequestDTO(
        Long id,
        Long orderItemId,
        Long customerId,
        Long approvedByAccountId,
        Long processedByAccountId,
        String reason,
        ReturnRequestStatusEnum status,
        LocalDateTime approvedAt,
        LocalDateTime processedAt,
        LocalDateTime createdAt) {
}
