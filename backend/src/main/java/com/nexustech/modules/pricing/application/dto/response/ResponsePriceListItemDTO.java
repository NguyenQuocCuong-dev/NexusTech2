package com.nexustech.modules.pricing.application.dto.response;

import java.math.BigDecimal;

public record ResponsePriceListItemDTO(
        Long id,
        Long priceListId,
        Long productVariantId,
        String productVariantSku,
        BigDecimal price) {
}
