package com.example.orderservice.domain.port.out;

import com.example.orderservice.domain.model.Order;

import java.util.Optional;

public interface OrderRepositoryPort {
    Order save(Order order);
    Optional<Order> findById(Long id);
}
