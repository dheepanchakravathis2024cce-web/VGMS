package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Storefront product entity persisted via Spring Data JDBC.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("PRODUCTS")
public class Product {

    @Id
    private Long id;

    private Long categoryId;

    private String name;

    private String sku;

    private String description;

    private BigDecimal price;

    private Integer stockQuantity;

    private String imageUrl;

    private boolean active;

    private LocalDateTime createdAt;
}
