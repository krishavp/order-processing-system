package com.example.order_processing_system.dto;

import com.example.order_processing_system.entity.OrderStatus;

public class UpdateStatusRequest {

    private OrderStatus status;

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}
