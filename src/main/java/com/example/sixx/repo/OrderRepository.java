package com.example.sixx.repo;

import com.example.sixx.entity.OrderEntity;
import com.example.sixx.enums.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
OrderEntity findByUserIdAndOrderStatus(Long userId, OrderStatus orderStatus);

}
