package com.example.orderservice.domain.port.in;

import com.example.orderservice.domain.model.OrderStatus;

public interface UpdateOrderStatusUseCase {
    void updateStatus(Long orderId, OrderStatus status);
}
