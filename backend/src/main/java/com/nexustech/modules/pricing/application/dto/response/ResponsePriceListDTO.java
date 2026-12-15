package com.nexustech.modules.pricing.application.dto.response;

import java.time.LocalDateTime;

import com.nexustech.modules.pricing.domain.enums.PriceListStatusEnum;

public record ResponsePriceListDTO(
        Long id,
        String name,
        Long proposedByAccountId,
        Long approvedByAccountId,
        PriceListStatusEnum status,
        LocalDateTime effectiveFrom,
        LocalDateTime approvedAt,
        LocalDateTime createdAt) {
}
