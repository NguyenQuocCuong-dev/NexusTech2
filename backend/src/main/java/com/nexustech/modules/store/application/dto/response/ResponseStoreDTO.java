package com.nexustech.modules.store.application.dto.response;

import java.time.LocalDateTime;

import com.nexustech.modules.store.domain.enums.StoreTypeEnum;

public record ResponseStoreDTO(
        Long id,
        String name,
        StoreTypeEnum type,
        String address,
        LocalDateTime createdAt) {
}
