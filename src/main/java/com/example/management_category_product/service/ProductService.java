package com.example.management_category_product.service;

import com.example.management_category_product.entity.product;
import com.example.management_category_product.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<product> getAllProducts() {
        return productRepository.findAll();
    }

    public product createProduct(product product) {
        return productRepository.save(product);
    }

    public product updateProduct(Integer id, product  productDetails) {
        product product = productRepository.findById(id).orElseThrow();
        product.setName(productDetails.getName());
        product.setPrice(productDetails.getPrice());
        product.setStock(productDetails.getStock());
        product.setStatus(productDetails.isStatus());
        product.setCategory(productDetails.getCategory());
        return productRepository.save(product);
    }

    public product changeStatus(Integer id, boolean status) {
        product product = productRepository.findById(id).orElseThrow();
        product.setStatus(status);
        return productRepository.save(product);
    }
}
