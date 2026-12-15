package com.nexustech.modules.order.infrastructure.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nexustech.modules.order.domain.enums.DeliveryStatusEnum;
import com.nexustech.modules.order.domain.model.Delivery;

public interface DeliveryRepository extends JpaRepository<Delivery, Long> {

    List<Delivery> findByOrderId(Long orderId);

    List<Delivery> findByStatus(DeliveryStatusEnum status);
}
