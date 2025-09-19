package com.example.management_category_product.repository;

import com.example.management_category_product.entity.category;
import  org.springframework.data.jpa.repository.JpaRepository;
public interface CategoryRepository extends JpaRepository<category, Integer> {

}
