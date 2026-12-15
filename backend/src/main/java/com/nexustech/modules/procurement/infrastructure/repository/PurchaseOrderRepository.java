package com.nexustech.modules.procurement.infrastructure.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nexustech.modules.procurement.domain.enums.PurchaseOrderStatusEnum;
import com.nexustech.modules.procurement.domain.model.PurchaseOrder;

public interface PurchaseOrderRepository extends JpaRepository<PurchaseOrder, Long> {

    List<PurchaseOrder> findBySupplierId(Long supplierId);

    List<PurchaseOrder> findByStatus(PurchaseOrderStatusEnum status);

    List<PurchaseOrder> findByCreatedByAccountId(Long createdByAccountId);
}
