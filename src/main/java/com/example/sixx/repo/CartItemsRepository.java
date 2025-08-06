package com.example.sixx.repo;

import com.example.sixx.entity.CartItemsEntity;
import com.example.sixx.entity.OrderEntity;
import com.example.sixx.enums.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemsRepository extends JpaRepository<CartItemsEntity, Long> {
//    CartItemsEntity findByProductIdAndOrderIdAndId();

}
