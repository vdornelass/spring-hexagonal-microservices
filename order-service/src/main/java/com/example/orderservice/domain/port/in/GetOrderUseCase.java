package com.example.orderservice.domain.port.in;

import com.example.orderservice.domain.model.Order;

import java.util.Optional;

public interface GetOrderUseCase {
    Optional<Order> getOrder(Long id);
}
