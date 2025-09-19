package com.example.management_category_product.service;

import com.example.management_category_product.repository.CategoryRepository;
import com.example.management_category_product.entity.category;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;


    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<category> getAllCategory(){
        return categoryRepository.findAll();
    }

    public category createCategory(category category){
        return categoryRepository.save(category);
    }

    public category updateStatus(Integer id, category categoryDetails){
        category category = categoryRepository.findById(id).orElseThrow();
        category.setStatus(categoryDetails.isStatus());
        category.setName(categoryDetails.getName());
        return categoryRepository.save(category);
    }
    public category changeStatus(Integer id, boolean status) {
        category category = categoryRepository.findById(id).orElseThrow();
        category.setStatus(status);
        return categoryRepository.save(category);
    }
}
