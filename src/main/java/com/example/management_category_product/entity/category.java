package com.example.management_category_product.entity;

import jakarta.persistence.*;
import lombok.*;

    @Entity
    @Table(name = "categories")
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
public class category {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Integer id;

        @Column(nullable = false, length = 100)
        private String name;

        private boolean status;
}
