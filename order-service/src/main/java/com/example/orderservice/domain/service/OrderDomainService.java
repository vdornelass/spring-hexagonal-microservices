package com.example.orderservice.domain.service;

import com.example.orderservice.domain.model.Order;
import com.example.orderservice.domain.model.OrderItem;
import com.example.orderservice.domain.model.OrderStatus;
import com.example.orderservice.domain.port.in.CreateOrderCommand;
import com.example.orderservice.domain.port.in.CreateOrderUseCase;
import com.example.orderservice.domain.port.in.GetOrderUseCase;
import com.example.orderservice.domain.port.in.UpdateOrderStatusUseCase;
import com.example.orderservice.domain.port.out.OrderEventPublisherPort;
import com.example.orderservice.domain.port.out.OrderRepositoryPort;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class OrderDomainService implements CreateOrderUseCase, UpdateOrderStatusUseCase, GetOrderUseCase {

    private final OrderRepositoryPort orderRepositoryPort;
    private final OrderEventPublisherPort orderEventPublisherPort;

    public OrderDomainService(OrderRepositoryPort orderRepositoryPort, OrderEventPublisherPort orderEventPublisherPort) {
        this.orderRepositoryPort = orderRepositoryPort;
        this.orderEventPublisherPort = orderEventPublisherPort;
    }

    @Override
    public Order createOrder(CreateOrderCommand command) {
        List<OrderItem> items = command.getItems().stream()
                .map(item -> OrderItem.builder()
                        .productId(item.getProductId())
                        .price(item.getPrice())
                        .quantity(item.getQuantity())
                        .build())
                .collect(Collectors.toList());

        Order order = Order.builder()
                .customerName(command.getCustomerName())
                .status(OrderStatus.PENDING)
                .items(items)
                .build();

        order.calculateTotalAmount();
        
        Order savedOrder = orderRepositoryPort.save(order);
        
        // Publish order-created event to process payment
        orderEventPublisherPort.publishOrderCreatedEvent(savedOrder);
        
        return savedOrder;
    }

    @Override
    public void updateStatus(Long orderId, OrderStatus status) {
        orderRepositoryPort.findById(orderId).ifPresent(order -> {
            if (status == OrderStatus.PAID) {
                order.markAsPaid();
            } else if (status == OrderStatus.FAILED) {
                order.markAsFailed();
            } else {
                order.setStatus(status);
            }
            orderRepositoryPort.save(order);
        });
    }

    @Override
    public Optional<Order> getOrder(Long id) {
        return orderRepositoryPort.findById(id);
    }
}
