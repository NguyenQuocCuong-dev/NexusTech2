package com.nexustech.modules.procurement.infrastructure.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nexustech.modules.procurement.domain.model.PurchaseOrderItem;

public interface PurchaseOrderItemRepository extends JpaRepository<PurchaseOrderItem, Long> {

    List<PurchaseOrderItem> findByPurchaseOrderId(Long purchaseOrderId);

    boolean existsByPurchaseOrderIdAndProductVariantId(Long purchaseOrderId, Long productVariantId);
}
