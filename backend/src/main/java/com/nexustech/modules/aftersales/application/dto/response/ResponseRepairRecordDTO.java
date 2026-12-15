package com.nexustech.modules.aftersales.application.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.nexustech.modules.aftersales.domain.enums.RepairRecordStatusEnum;

public record ResponseRepairRecordDTO(
        Long id,
        Long warrantyRequestId,
        Long technicianAccountId,
        Long closedByAccountId,
        String diagnosis,
        String workPerformed,
        BigDecimal cost,
        RepairRecordStatusEnum status,
        LocalDateTime closedAt,
        LocalDateTime createdAt) {
}
