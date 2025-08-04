package com.example.sixx.services.admin;

import com.example.sixx.dto.ProductDTO;
import com.example.sixx.entity.CategoryEntity;
import com.example.sixx.entity.ProductEntity;
import com.example.sixx.repo.CategoryRepository;
import com.example.sixx.repo.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CategoryRepository categoryRepository;

    public ProductEntity addProduct(ProductDTO dto)
    {
        ProductEntity newPro=new ProductEntity();

        newPro.setName(dto.getName());
        newPro.setDescription(dto.getDescription());
        newPro.setPrice(dto.getPrice());
        CategoryEntity category =categoryRepository.findById(dto.getCategoryId()).orElseThrow();
        newPro.setCategory(category);

        return productRepository.save(newPro);
}
    public List<ProductEntity> allProduct(){
        return productRepository.findAll();
    }
    public List<ProductEntity> getProductName(String name){
        return productRepository.findAllByNameContaining(name);
    }
    public List<ProductEntity> getCatId(Long id){
        return productRepository.findByCategoryId(id);
    }
//    public Boolean deletePro(Long id){
//        return productRepository.deleteById(id) ? true:false;
//    }

}
