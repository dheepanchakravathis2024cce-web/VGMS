package com.example.demo.service.impl;

import com.example.demo.dto.ProductRequest;
import com.example.demo.dto.ProductResponse;
import com.example.demo.exception.BadRequestException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Category;
import com.example.demo.model.Product;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.ProductRepository;
import com.example.demo.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Default implementation of {@link ProductService}.
 */
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> findCatalog(Long categoryId, String keyword) {
        List<Product> products;
        if (StringUtils.hasText(keyword)) {
            String trimmed = keyword.trim();
            products = productRepository.findByNameContainingIgnoreCaseAndActiveTrueOrderByNameAsc(trimmed);
            if (categoryId != null) {
                products = products.stream()
                        .filter(product -> categoryId.equals(product.getCategoryId()))
                        .toList();
            }
        } else if (categoryId != null) {
            products = productRepository.findByCategoryIdAndActiveTrueOrderByNameAsc(categoryId);
        } else {
            products = productRepository.findByActiveTrueOrderByCreatedAtDesc();
        }
        return mapResponses(products);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> findAllAdmin() {
        return mapResponses(productRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse findById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        String categoryName = categoryRepository.findById(product.getCategoryId())
                .map(Category::getName)
                .orElse("Uncategorized");
        return toResponse(product, categoryName);
    }

    @Override
    @Transactional
    public ProductResponse create(ProductRequest request) {
        Category category = requireCategory(request.getCategoryId());
        String sku = request.getSku().trim();
        productRepository.findBySku(sku).ifPresent(existing -> {
            throw new BadRequestException("Product SKU already exists: " + sku);
        });

        Product product = Product.builder()
                .categoryId(category.getId())
                .name(request.getName().trim())
                .sku(sku)
                .description(request.getDescription())
                .price(request.getPrice())
                .stockQuantity(request.getStockQuantity())
                .imageUrl(StringUtils.hasText(request.getImageUrl()) ? request.getImageUrl().trim() : null)
                .active(request.isActive())
                .createdAt(LocalDateTime.now())
                .build();

        return toResponse(productRepository.save(product), category.getName());
    }

    @Override
    @Transactional
    public ProductResponse update(Long id, ProductRequest request) {
        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        Category category = requireCategory(request.getCategoryId());

        String sku = request.getSku().trim();
        productRepository.findBySku(sku)
                .filter(other -> !other.getId().equals(id))
                .ifPresent(other -> {
                    throw new BadRequestException("Product SKU already exists: " + sku);
                });

        existing.setCategoryId(category.getId());
        existing.setName(request.getName().trim());
        existing.setSku(sku);
        existing.setDescription(request.getDescription());
        existing.setPrice(request.getPrice());
        existing.setStockQuantity(request.getStockQuantity());
        existing.setImageUrl(StringUtils.hasText(request.getImageUrl()) ? request.getImageUrl().trim() : null);
        existing.setActive(request.isActive());

        return toResponse(productRepository.save(existing), category.getName());
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product not found with id: " + id);
        }
        productRepository.deleteById(id);
    }

    private Category requireCategory(Long categoryId) {
        return categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + categoryId));
    }

    private List<ProductResponse> mapResponses(List<Product> products) {
        Map<Long, String> categoryNames = categoryRepository.findAll().stream()
                .collect(Collectors.toMap(Category::getId, Category::getName));

        return products.stream()
                .map(product -> toResponse(product, categoryNames.getOrDefault(product.getCategoryId(), "Uncategorized")))
                .toList();
    }

    private ProductResponse toResponse(Product product, String categoryName) {
        return ProductResponse.builder()
                .id(product.getId())
                .categoryId(product.getCategoryId())
                .categoryName(categoryName)
                .name(product.getName())
                .sku(product.getSku())
                .description(product.getDescription())
                .price(product.getPrice())
                .stockQuantity(product.getStockQuantity())
                .imageUrl(product.getImageUrl())
                .active(product.isActive())
                .createdAt(product.getCreatedAt())
                .build();
    }
}
