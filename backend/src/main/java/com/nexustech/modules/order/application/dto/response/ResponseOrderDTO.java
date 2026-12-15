package com.nexustech.modules.order.application.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.nexustech.modules.order.domain.enums.OrderChannelEnum;
import com.nexustech.modules.order.domain.enums.OrderStatusEnum;

public record ResponseOrderDTO(
        Long id,
        OrderChannelEnum channel,
        Long accountId,
        Long createdByAccountId,
        Long storeId,
        String storeName,
        OrderStatusEnum status,
        String cancelReason,
        BigDecimal totalAmount,
        LocalDateTime createdAt,
        LocalDateTime updatedAt) {
}
