package com.example.management_category_product.controller;

import com.example.management_category_product.entity.product;
import com .example.management_category_product.service.ProductService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<product> getAll(){
        return productService.getAllProducts();
    }

    @PostMapping
    public product create(@RequestBody product product){
        return productService.createProduct(product);
    }

    @PutMapping("/{id}")
    public product update(@PathVariable Integer id,@RequestBody product product){
        return productService.updateProduct(id , product);
    }

    @PatchMapping("/{id}/status")
    public product changeStatus(@PathVariable Integer id,@RequestParam boolean status){
        return productService.changeStatus(id, status);
    }
}
