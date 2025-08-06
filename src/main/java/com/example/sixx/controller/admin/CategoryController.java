package com.example.sixx.controller.admin;

import com.example.sixx.dto.CategoryDTO;
import com.example.sixx.entity.CategoryEntity;
import com.example.sixx.services.admin.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class CategoryController {

    @Autowired
    private CategoryService service;

    @PostMapping("/addCategory")
    public CategoryEntity addCategory(@RequestBody CategoryDTO dto) {
        return service.addCategory(dto);
    }
    @GetMapping("/allCategory")
        public List<CategoryEntity> allCategory() {
        return service.allCategory();
    }

}
