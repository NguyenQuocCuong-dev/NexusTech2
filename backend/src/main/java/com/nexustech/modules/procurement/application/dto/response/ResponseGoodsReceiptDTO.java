package com.nexustech.modules.procurement.application.dto.response;

import java.time.LocalDateTime;

import com.nexustech.modules.procurement.domain.enums.GoodsReceiptStatusEnum;

public record ResponseGoodsReceiptDTO(
        Long id,
        Long purchaseOrderId,
        Long storeId,
        String storeName,
        Long createdByAccountId,
        Long confirmedByAccountId,
        GoodsReceiptStatusEnum status,
        LocalDateTime confirmedAt,
        LocalDateTime createdAt) {
}
