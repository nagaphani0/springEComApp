package com.example.sixx.services.customer;

import com.example.sixx.entity.ProductEntity;
//import com.example.sixx.repo.CategoryRepository;
import com.example.sixx.repo.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<ProductEntity> allProduct(){
        return productRepository.findAll();

    }
    public List<ProductEntity> getProductNames(String name){

        return productRepository.findAllByNameContaining(name);
    }
}
