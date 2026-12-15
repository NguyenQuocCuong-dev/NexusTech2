package com.nexustech.modules.order.application.dto.request;

import com.nexustech.modules.order.domain.enums.OrderStatusEnum;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RequestUpdateOrderStatusDTO(
        @NotNull(message = "Order status is required")
        OrderStatusEnum status,

        Long changedByAccountId,

        @Size(max = 500, message = "Cancel reason must not exceed 500 characters")
        String cancelReason) {
}
