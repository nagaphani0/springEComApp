package com.example.sixx.controller.customer;

import com.example.sixx.entity.ProductEntity;
import com.example.sixx.services.customer.CustomerProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CustomerProductController {

    @Autowired
    private CustomerProductService service;

    @GetMapping("/allCusProducts")
    public ResponseEntity<List<ProductEntity>> allProduct() {
        List<ProductEntity> products = service.allProduct();
        return ResponseEntity.ok(products);
    }
    @GetMapping("/search/{names}")
    public ResponseEntity<List<ProductEntity>> getProductNames(@PathVariable String names) {
        List<ProductEntity> products = service.getProductNames(names);
        return ResponseEntity.ok(products);

}
}
