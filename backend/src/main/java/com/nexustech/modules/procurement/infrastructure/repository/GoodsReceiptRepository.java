package com.nexustech.modules.procurement.infrastructure.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nexustech.modules.procurement.domain.enums.GoodsReceiptStatusEnum;
import com.nexustech.modules.procurement.domain.model.GoodsReceipt;

public interface GoodsReceiptRepository extends JpaRepository<GoodsReceipt, Long> {

    List<GoodsReceipt> findByPurchaseOrderId(Long purchaseOrderId);

    List<GoodsReceipt> findByStoreId(Long storeId);

    List<GoodsReceipt> findByStatus(GoodsReceiptStatusEnum status);
}
