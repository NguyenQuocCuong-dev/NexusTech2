package com.nexustech.modules.aftersales.infrastructure.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nexustech.modules.aftersales.domain.enums.WarrantyRequestStatusEnum;
import com.nexustech.modules.aftersales.domain.model.WarrantyRequest;

public interface WarrantyRequestRepository extends JpaRepository<WarrantyRequest, Long> {

    List<WarrantyRequest> findByCustomerId(Long customerId);

    List<WarrantyRequest> findByStatus(WarrantyRequestStatusEnum status);

    List<WarrantyRequest> findByAssignedToAccountId(Long assignedToAccountId);
}
