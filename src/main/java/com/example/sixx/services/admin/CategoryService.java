package com.example.sixx.services.admin;

import com.example.sixx.dto.CategoryDTO;
import com.example.sixx.entity.CategoryEntity;
import com.example.sixx.repo.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;
    public CategoryEntity addCategory(CategoryDTO dto){

        CategoryEntity category=new CategoryEntity();

        category.setName(dto.getName());
        category.setDescription(dto.getDescription());

        return categoryRepository.save(category);
    }
    public List<CategoryEntity> allCategory(){
        return categoryRepository.findAll();
    }


}

