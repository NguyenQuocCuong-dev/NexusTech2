package com.nexustech.modules.catalog.infrastructure.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nexustech.modules.catalog.domain.enums.ProductVariantStatusEnum;
import com.nexustech.modules.catalog.domain.model.ProductVariant;

public interface ProductVariantRepository extends JpaRepository<ProductVariant, Long> {

    List<ProductVariant> findByProductId(Long productId);

    Optional<ProductVariant> findBySku(String sku);

    boolean existsBySku(String sku);

    List<ProductVariant> findByStatus(ProductVariantStatusEnum status);
}
