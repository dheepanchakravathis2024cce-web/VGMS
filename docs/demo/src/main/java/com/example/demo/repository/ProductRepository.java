package com.example.demo.repository;

import com.example.demo.model.Product;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Spring Data JDBC repository for Product entities.
 */
@Repository
public interface ProductRepository extends ListCrudRepository<Product, Long> {

    List<Product> findByActiveTrueOrderByCreatedAtDesc();

    List<Product> findByCategoryIdAndActiveTrueOrderByNameAsc(Long categoryId);

    List<Product> findByNameContainingIgnoreCaseAndActiveTrueOrderByNameAsc(String keyword);

    Optional<Product> findBySku(String sku);
}
