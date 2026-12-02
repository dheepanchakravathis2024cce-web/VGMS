package com.example.demo.service.impl;

import com.example.demo.dto.CartSummaryDto;
import com.example.demo.exception.BadRequestException;
import com.example.demo.exception.InsufficientStockException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.CartItem;
import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;
import com.example.demo.service.CartService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * HTTP session-backed implementation of {@link CartService}.
 */
@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private static final String CART_SESSION_KEY = "SHOPPING_CART";

    private final ProductRepository productRepository;

    @Override
    public CartSummaryDto getCart(HttpSession session) {
        return toSummary(getOrCreateCartMap(session));
    }

    @Override
    public CartSummaryDto addItem(HttpSession session, Long productId, int quantity) {
        if (quantity <= 0) {
            throw new BadRequestException("Quantity must be at least 1");
        }
        Product product = requireActiveProduct(productId);
        Map<Long, CartItem> cart = getOrCreateCartMap(session);

        CartItem existing = cart.get(productId);
        int targetQuantity = (existing == null ? 0 : existing.getQuantity()) + quantity;
        validateStock(product, targetQuantity);

        CartItem item = CartItem.builder()
                .productId(product.getId())
                .productName(product.getName())
                .sku(product.getSku())
                .imageUrl(product.getImageUrl())
                .unitPrice(product.getPrice())
                .quantity(targetQuantity)
                .build();

        cart.put(productId, item);
        session.setAttribute(CART_SESSION_KEY, cart);
        return toSummary(cart);
    }

    @Override
    public CartSummaryDto updateQuantity(HttpSession session, Long productId, int quantity) {
        Map<Long, CartItem> cart = getOrCreateCartMap(session);
        if (quantity <= 0) {
            cart.remove(productId);
            session.setAttribute(CART_SESSION_KEY, cart);
            return toSummary(cart);
        }

        Product product = requireActiveProduct(productId);
        validateStock(product, quantity);

        CartItem item = cart.get(productId);
        if (item == null) {
            item = CartItem.builder()
                    .productId(product.getId())
                    .productName(product.getName())
                    .sku(product.getSku())
                    .imageUrl(product.getImageUrl())
                    .unitPrice(product.getPrice())
                    .quantity(quantity)
                    .build();
        } else {
            item.setQuantity(quantity);
            item.setUnitPrice(product.getPrice());
        }

        cart.put(productId, item);
        session.setAttribute(CART_SESSION_KEY, cart);
        return toSummary(cart);
    }

    @Override
    public CartSummaryDto removeItem(HttpSession session, Long productId) {
        Map<Long, CartItem> cart = getOrCreateCartMap(session);
        cart.remove(productId);
        session.setAttribute(CART_SESSION_KEY, cart);
        return toSummary(cart);
    }

    @Override
    public void clear(HttpSession session) {
        session.removeAttribute(CART_SESSION_KEY);
    }

    @SuppressWarnings("unchecked")
    private Map<Long, CartItem> getOrCreateCartMap(HttpSession session) {
        Object stored = session.getAttribute(CART_SESSION_KEY);
        if (stored instanceof Map<?, ?> existing) {
            return (Map<Long, CartItem>) existing;
        }
        Map<Long, CartItem> created = new LinkedHashMap<>();
        session.setAttribute(CART_SESSION_KEY, created);
        return created;
    }

    private Product requireActiveProduct(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + productId));
        if (!product.isActive()) {
            throw new BadRequestException("Product is no longer available: " + product.getName());
        }
        return product;
    }

    private void validateStock(Product product, int requestedQuantity) {
        int available = product.getStockQuantity() == null ? 0 : product.getStockQuantity();
        if (requestedQuantity > available) {
            throw new InsufficientStockException(
                    "Only " + available + " unit(s) available for " + product.getName());
        }
    }

    private CartSummaryDto toSummary(Map<Long, CartItem> cart) {
        List<CartItem> items = new ArrayList<>(cart.values());
        int totalQty = items.stream().mapToInt(CartItem::getQuantity).sum();
        BigDecimal subtotal = items.stream()
                .map(CartItem::getLineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return CartSummaryDto.builder()
                .items(items)
                .totalQuantity(totalQty)
                .subtotal(subtotal)
                .build();
    }
}
