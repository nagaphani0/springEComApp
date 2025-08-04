package com.example.sixx.repo;

import com.example.sixx.entity.OrderEntity;
import com.example.sixx.enums.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
OrderEntity findByUserIdStatus(Long productId, OrderStatus orderStatus);
}
