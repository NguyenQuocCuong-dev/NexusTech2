package com.nexustech.modules.promotion.infrastructure.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nexustech.modules.promotion.domain.model.PromotionUsage;

public interface PromotionUsageRepository extends JpaRepository<PromotionUsage, Long> {

    List<PromotionUsage> findByPromotionId(Long promotionId);

    List<PromotionUsage> findByOrderId(Long orderId);

    List<PromotionUsage> findByCustomerId(Long customerId);

    long countByPromotionId(Long promotionId);
}
