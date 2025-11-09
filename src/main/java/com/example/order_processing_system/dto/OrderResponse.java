package com.example.order_processing_system.dto;

import com.example.order_processing_system.entity.OrderStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponse {

    private Long id;
    private String customerName;
    private OrderStatus status;
    private OffsetDateTime createdAt;
    private BigDecimal total;
    private List<Item> items;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Item {
        private String productId;
        private String name;
        private int quantity;
        private BigDecimal price;
    }
}
