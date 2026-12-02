package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.MappedCollection;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Customer order aggregate root persisted via Spring Data JDBC.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("ORDERS")
public class Order {

    @Id
    private Long id;

    private String orderNumber;

    private String customerName;

    private String customerEmail;

    private String shippingAddress;

    private OrderStatus status;

    private BigDecimal totalAmount;

    private LocalDateTime createdAt;

    @Builder.Default
    @MappedCollection(idColumn = "ORDER_ID", keyColumn = "LINE_INDEX")
    private List<OrderItem> items = new ArrayList<>();
}
