package com.example.demo.service;

import com.example.demo.dto.ProductRequest;
import com.example.demo.dto.ProductResponse;

import java.util.List;

/**
 * Business service contract for catalog products.
 */
public interface ProductService {

    List<ProductResponse> findCatalog(Long categoryId, String keyword);

    List<ProductResponse> findAllAdmin();

    ProductResponse findById(Long id);

    ProductResponse create(ProductRequest request);

    ProductResponse update(Long id, ProductRequest request);

    void delete(Long id);
}
