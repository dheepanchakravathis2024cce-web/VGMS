package com.example.demo.service;

import com.example.demo.dto.CheckoutRequest;
import com.example.demo.dto.OrderResponse;
import com.example.demo.model.OrderStatus;
import jakarta.servlet.http.HttpSession;

import java.util.List;

/**
 * Business service contract for order placement, lookup, and status transitions.
 */
public interface OrderService {

    OrderResponse placeOrder(CheckoutRequest request);

    OrderResponse placeOrderFromCart(CheckoutRequest request, HttpSession session);

    OrderResponse findByOrderNumber(String orderNumber);

    List<OrderResponse> findOrders(String email);

    OrderResponse updateStatus(Long orderId, OrderStatus status);
}
