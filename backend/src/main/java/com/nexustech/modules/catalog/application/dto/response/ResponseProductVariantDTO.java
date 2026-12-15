package com.nexustech.modules.catalog.application.dto.response;

import java.math.BigDecimal;

import com.nexustech.modules.catalog.domain.enums.ProductVariantStatusEnum;

public record ResponseProductVariantDTO(
        Long id,
        Long productId,
        String productName,
        String sku,
        String attributes,
        BigDecimal basePrice,
        ProductVariantStatusEnum status) {
}
