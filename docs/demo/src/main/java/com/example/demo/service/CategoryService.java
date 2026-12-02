package com.example.demo.service;

import com.example.demo.dto.CategoryDto;

import java.util.List;

/**
 * Business service contract for catalog categories.
 */
public interface CategoryService {

    List<CategoryDto> findAll();

    CategoryDto findById(Long id);

    CategoryDto create(CategoryDto dto);

    void delete(Long id);
}
