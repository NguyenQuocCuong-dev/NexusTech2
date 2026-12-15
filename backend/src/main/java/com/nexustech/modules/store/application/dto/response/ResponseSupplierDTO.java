package com.nexustech.modules.store.application.dto.response;

import java.time.LocalDateTime;

import com.nexustech.modules.store.domain.enums.SupplierStatusEnum;

public record ResponseSupplierDTO(
        Long id,
        String name,
        String contactInfo,
        SupplierStatusEnum status,
        LocalDateTime createdAt) {
}
