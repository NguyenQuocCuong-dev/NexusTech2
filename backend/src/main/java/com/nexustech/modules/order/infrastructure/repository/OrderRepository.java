package com.nexustech.modules.order.infrastructure.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nexustech.modules.order.domain.enums.OrderChannelEnum;
import com.nexustech.modules.order.domain.enums.OrderStatusEnum;
import com.nexustech.modules.order.domain.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByAccountId(Long accountId);

    List<Order> findByStoreId(Long storeId);

    List<Order> findByStatus(OrderStatusEnum status);

    List<Order> findByChannel(OrderChannelEnum channel);
}
