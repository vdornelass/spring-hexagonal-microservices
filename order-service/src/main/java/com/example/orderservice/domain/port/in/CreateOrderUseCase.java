package com.example.orderservice.domain.port.in;

import com.example.orderservice.domain.model.Order;

public interface CreateOrderUseCase {
    Order createOrder(CreateOrderCommand command);
}
