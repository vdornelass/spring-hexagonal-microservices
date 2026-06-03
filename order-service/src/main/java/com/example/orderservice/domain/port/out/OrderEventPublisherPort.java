package com.example.orderservice.domain.port.out;

import com.example.orderservice.domain.model.Order;

public interface OrderEventPublisherPort {
    void publishOrderCreatedEvent(Order order);
}
