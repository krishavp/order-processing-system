package com.example.order_processing_system.controller;

import com.example.order_processing_system.dto.CreateOrderRequest;
import com.example.order_processing_system.dto.OrderResponse;
import com.example.order_processing_system.dto.UpdateStatusRequest;
import com.example.order_processing_system.entity.Order;
import com.example.order_processing_system.entity.OrderStatus;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.order_processing_system.service.OrderService;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@Valid @RequestBody CreateOrderRequest req) {
        Order o = orderService.createOrder(req);
        return ResponseEntity.ok(toResponse(o));
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> getOrder(@PathVariable Long id) {
        Order o = orderService.getOrder(id);
        return ResponseEntity.ok(toResponse(o));
    }

    @GetMapping
    public ResponseEntity<List<OrderResponse>> listOrders(@RequestParam(required = false) OrderStatus status) {
        List<Order> orders = orderService.listOrders(Optional.ofNullable(status));
        List<OrderResponse> resp = orders.stream().map(this::toResponse).collect(Collectors.toList());
        return ResponseEntity.ok(resp);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<OrderResponse> updateStatus(@PathVariable Long id, @RequestBody UpdateStatusRequest req) {
        Order o = orderService.updateStatus(id, req.getStatus());
        return ResponseEntity.ok(toResponse(o));
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<OrderResponse> cancelOrder(@PathVariable Long id) {
        Order o = orderService.cancelOrder(id);
        return ResponseEntity.ok(toResponse(o));
    }

    private OrderResponse toResponse(Order o) {
        OrderResponse r = new OrderResponse();
        r.setId(o.getId());
        r.setCustomerName(o.getCustomerName());
        r.setStatus(o.getStatus());
        r.setCreatedAt(o.getCreatedAt());
        r.setTotal(o.getTotal());
        List<OrderResponse.Item> items = o.getItems().stream().map(i -> {
            OrderResponse.Item it = new OrderResponse.Item();
            it.setProductId(i.getProductId());
            it.setName(i.getName());
            it.setPrice(i.getPrice());
            it.setQuantity(i.getQuantity());
            return it;
        }).collect(Collectors.toList());
        r.setItems(items);
        return r;
    }
}
