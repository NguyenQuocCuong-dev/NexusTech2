package com.nexustech.modules.procurement.application.dto.response;

import java.math.BigDecimal;

public record ResponsePurchaseOrderItemDTO(
        Long id,
        Long purchaseOrderId,
        Long productVariantId,
        String productVariantSku,
        Integer quantityOrdered,
        BigDecimal unitCost) {
}
