package com.example.demo.service;

import com.example.demo.dto.CartSummaryDto;
import jakarta.servlet.http.HttpSession;

/**
 * Session-backed shopping cart service contract.
 */
public interface CartService {

    CartSummaryDto getCart(HttpSession session);

    CartSummaryDto addItem(HttpSession session, Long productId, int quantity);

    CartSummaryDto updateQuantity(HttpSession session, Long productId, int quantity);

    CartSummaryDto removeItem(HttpSession session, Long productId);

    void clear(HttpSession session);
}
