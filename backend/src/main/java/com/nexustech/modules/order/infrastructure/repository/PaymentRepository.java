package com.nexustech.modules.order.infrastructure.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nexustech.modules.order.domain.enums.PaymentStatusEnum;
import com.nexustech.modules.order.domain.model.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    List<Payment> findByOrderId(Long orderId);

    List<Payment> findByStatus(PaymentStatusEnum status);
}
