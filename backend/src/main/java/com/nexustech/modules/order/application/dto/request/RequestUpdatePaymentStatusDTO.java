package com.nexustech.modules.order.application.dto.request;

import com.nexustech.modules.order.domain.enums.PaymentStatusEnum;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RequestUpdatePaymentStatusDTO(
        @NotNull(message = "Payment status is required")
        PaymentStatusEnum status,

        Long recordedByAccountId,

        @Size(max = 255, message = "Transaction reference must not exceed 255 characters")
        String transactionRef) {
}
