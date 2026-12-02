package com.example.demo.controller.web;

import com.example.demo.service.CartService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

/**
 * Exposes shared navigation attributes (such as cart item count) to all Thymeleaf views.
 */
@ControllerAdvice(basePackages = "com.example.demo.controller.web")
@RequiredArgsConstructor
public class WebModelAttributes {

    private final CartService cartService;

    @ModelAttribute("cartCount")
    public int cartCount(HttpSession session) {
        return cartService.getCart(session).getTotalQuantity();
    }
}
