package com.example.order_processing_system.service;

import com.example.order_processing_system.dto.CreateOrderRequest;
import com.example.order_processing_system.entity.Order;
import com.example.order_processing_system.entity.OrderStatus;
import com.example.order_processing_system.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest
public class OrderServiceTest {

    private OrderService orderService;

    @Autowired
    private OrderRepository orderRepository;

    @BeforeEach
    void setup() {
        orderService = new OrderService(orderRepository);
    }

    @Test
    void createAndGetOrder() {
        CreateOrderRequest r = new CreateOrderRequest();
        r.setCustomerName("Rishav");
        CreateOrderRequest.OrderItemDto item = new CreateOrderRequest.OrderItemDto();
        item.setName("Item1");
        item.setPrice(new BigDecimal("10.50"));
        item.setQuantity(2);
        item.setProductId("W1");
        r.setItems(List.of(item));

        Order o = orderService.createOrder(r);
        assertNotNull(o.getId());
        assertEquals(OrderStatus.PENDING, o.getStatus());
        assertEquals(new BigDecimal("21.00"), o.getTotal());
    }
}