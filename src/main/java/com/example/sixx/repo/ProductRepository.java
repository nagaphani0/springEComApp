package com.example.sixx.repo;

import com.example.sixx.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<ProductEntity,Long> {
    List<ProductEntity> findAllByNameContaining(String title);
    List<ProductEntity> findByCategoryId(Long categoryId);

}
