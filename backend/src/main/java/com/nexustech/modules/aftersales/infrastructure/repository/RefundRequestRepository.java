package com.nexustech.modules.aftersales.infrastructure.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nexustech.modules.aftersales.domain.enums.RefundRequestStatusEnum;
import com.nexustech.modules.aftersales.domain.model.RefundRequest;

public interface RefundRequestRepository extends JpaRepository<RefundRequest, Long> {

    List<RefundRequest> findByPaymentId(Long paymentId);

    List<RefundRequest> findByStatus(RefundRequestStatusEnum status);
}
