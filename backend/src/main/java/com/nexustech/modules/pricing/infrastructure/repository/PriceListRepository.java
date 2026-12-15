package com.nexustech.modules.pricing.infrastructure.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nexustech.modules.pricing.domain.enums.PriceListStatusEnum;
import com.nexustech.modules.pricing.domain.model.PriceList;

public interface PriceListRepository extends JpaRepository<PriceList, Long> {

    List<PriceList> findByStatus(PriceListStatusEnum status);

    List<PriceList> findByProposedByAccountId(Long proposedByAccountId);
}
