package com.example.management_category_product.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String name;

    private double price;

    private int stock;

    private boolean status;

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private category category;
}
