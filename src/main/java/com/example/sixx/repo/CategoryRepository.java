package com.example.sixx.repo;

import com.example.sixx.entity.CartItemsEntity;
import com.example.sixx.entity.CategoryEntity;
import com.example.sixx.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<CategoryEntity, Long> {

}
