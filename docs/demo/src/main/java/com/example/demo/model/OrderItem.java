package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;

/**
 * Line item belonging to an Order aggregate.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("ORDER_ITEMS")
public class OrderItem {

    @Id
    private Long id;

    private Long productId;

    private String productName;

    private BigDecimal unitPrice;

    private Integer quantity;

    private BigDecimal lineTotal;
}
