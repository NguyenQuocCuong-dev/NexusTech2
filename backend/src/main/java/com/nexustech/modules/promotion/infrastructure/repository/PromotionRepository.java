package com.nexustech.modules.promotion.infrastructure.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nexustech.modules.promotion.domain.enums.PromotionStatusEnum;
import com.nexustech.modules.promotion.domain.model.Promotion;

public interface PromotionRepository extends JpaRepository<Promotion, Long> {

    Optional<Promotion> findByCodeIgnoreCase(String code);

    boolean existsByCodeIgnoreCase(String code);

    List<Promotion> findByStatus(PromotionStatusEnum status);
}
