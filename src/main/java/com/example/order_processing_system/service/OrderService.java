package com.example.order_processing_system.service;

import com.example.order_processing_system.dto.CreateOrderRequest;
import com.example.order_processing_system.entity.Order;
import com.example.order_processing_system.entity.OrderItem;
import com.example.order_processing_system.entity.OrderStatus;
import com.example.order_processing_system.exception.BadRequestException;
import com.example.order_processing_system.exception.NotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.example.order_processing_system.repository.OrderRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    private final OrderRepository orderRepository;


    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Transactional
    public Order createOrder(CreateOrderRequest orderRequest) {
        if(orderRequest.getCustomerName() == null || orderRequest.getCustomerName().isBlank()) {
            throw new BadRequestException("Customer name is required");
        }

        if(orderRequest.getItems() == null || orderRequest.getItems().isEmpty()) {
            throw new BadRequestException("Order must have at least one item");
        }

        Order order = new Order();
        order.setCustomerName(orderRequest.getCustomerName());
        order.setStatus(OrderStatus.PENDING);
        order.setCreatedAt(OffsetDateTime.now());

        orderRequest.getItems().forEach(i -> {
            OrderItem oi = OrderItem.builder()
                    .productId(i.getProductId())
                    .name(i.getName())
                    .quantity(i.getQuantity())
                    .price(i.getPrice())
                    .build();
            order.addItem(oi);
        });

        order.reCalculateTotal();
        return orderRepository.save(order);
    }

    public Order getOrder(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("order not found: " + id));
    }

    @Transactional
    public Order updateStatus(Long id, OrderStatus newStatus) {
        Order order = getOrder(id);
        order.setStatus(newStatus);
        return orderRepository.save(order);
    }

    public List<Order> listOrders(Optional<OrderStatus> status) {
        return status.map(orderRepository :: findByStatus)
                .orElseGet(orderRepository :: findAll);
    }

    @Transactional
    public Order cancelOrder(Long id) {
        Order order = getOrder(id);
        if (order.getStatus() != OrderStatus.PENDING) {
            throw new BadRequestException("only pending orders can be cancelled");
        }
        order.setStatus(OrderStatus.CANCELLED);
        return orderRepository.save(order);
    }

    @Transactional
    public int promotePendingToProcessing() {
        List<Order> pending = orderRepository.findByStatus(OrderStatus.PENDING);
        for (Order o : pending) {
            o.setStatus(OrderStatus.PROCESSING);
        }
        orderRepository.saveAll(pending);
        return pending.size();
    }
}
