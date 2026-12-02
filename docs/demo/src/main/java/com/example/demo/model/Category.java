package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

/**
 * Product catalog category entity.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("CATEGORIES")
public class Category {

    @Id
    private Long id;

    private String name;

    private String slug;

    private String description;
}
