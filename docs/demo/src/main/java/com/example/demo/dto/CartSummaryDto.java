package com.example.demo.dto;

import com.example.demo.model.CartItem;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Summary DTO representing the current shopping cart state.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CartSummaryDto {

    @Builder.Default
    private List<CartItem> items = new ArrayList<>();

    private int totalQuantity;

    private BigDecimal subtotal;

    public boolean isEmpty() {
        return items == null || items.isEmpty();
    }
}
