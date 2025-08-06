package com.example.sixx.controller.admin;

import com.example.sixx.dto.ProductDTO;
import com.example.sixx.entity.ProductEntity;
import com.example.sixx.repo.CategoryRepository;
import com.example.sixx.services.admin.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    private ProductService service;
    @Autowired
    CategoryRepository categoryRepository;

    @PostMapping("/addProducts")
    public ProductEntity addProduct(@RequestBody ProductDTO dto) {
        return service.addProduct(dto);
    }
    @GetMapping("/allProducts")
    public ResponseEntity<List<ProductEntity>> allProduct() {
        List<ProductEntity> products = service.allProduct();
        return ResponseEntity.ok(products);
    }
    @GetMapping("/search/{name}")
    public ResponseEntity<List<ProductEntity>> getProductName(@PathVariable String name) {
        List<ProductEntity> products = service.getProductName(name);
        return ResponseEntity.ok(products);
    }
    @GetMapping("/getCatDataById/{id}")
    public ResponseEntity<List<ProductEntity>> getCatDataById(@PathVariable Long id) {
        List<ProductEntity> products = service.getCatId(id);
        return ResponseEntity.ok(products);
    }
//    @GetMapping("/product/{id}")
//    public ResponseEntity<Void> deletePro(@PathVariable Long id) {
//        return ResponseEntity.ok(service.deletePro(id));
//
//}
}

