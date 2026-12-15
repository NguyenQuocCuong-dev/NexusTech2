package com.nexustech.modules.procurement.infrastructure.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nexustech.modules.procurement.domain.model.GoodsReceiptItem;

public interface GoodsReceiptItemRepository extends JpaRepository<GoodsReceiptItem, Long> {

    List<GoodsReceiptItem> findByGoodsReceiptId(Long goodsReceiptId);

    boolean existsByGoodsReceiptIdAndProductVariantId(Long goodsReceiptId, Long productVariantId);
}
