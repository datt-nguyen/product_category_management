package com.example.management_category_product.controller;

import com.example.management_category_product.repository.CategoryRepository;
import com.example.management_category_product.entity.category;
import com.example.management_category_product.service.CategoryService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    private final CategoryService categoryService;


    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public List<category> getAll() {
        return categoryService.getAllCategory();
    }

    @PutMapping("/{id}")
    public category update(@PathVariable Integer id, @RequestBody category category) {
        return categoryService.updateStatus(id , category);
    }

    @PostMapping
    public category create (@RequestBody category category){
        return categoryService.createCategory(category);
    }

    @PatchMapping("/{id}/status")
    public category changeStatus(@PathVariable Integer id,@RequestParam boolean status){
        return categoryService.changeStatus(id, status);
    }
}
