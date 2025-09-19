package com.example.management_category_product.repository;

import com.example.management_category_product.entity.product;
import  org.springframework.data.jpa.repository.JpaRepository;
public interface ProductRepository extends JpaRepository <product, Integer>{
}
