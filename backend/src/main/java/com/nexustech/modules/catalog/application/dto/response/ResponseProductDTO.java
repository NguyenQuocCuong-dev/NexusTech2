package com.nexustech.modules.catalog.application.dto.response;

import java.time.LocalDateTime;
import java.util.List;

import com.nexustech.modules.catalog.domain.enums.ProductStatusEnum;

public record ResponseProductDTO(
        Long id,
        String name,
        Long categoryId,
        String categoryName,
        Long brandId,
        String brandName,
        String description,
        ProductStatusEnum status,
        Long createdByAccountId,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        List<ResponseProductImageDTO> images) {
}
