package com.example.orderservice.infrastructure.adapter.out.messaging;

import com.example.orderservice.domain.model.Order;
import com.example.orderservice.domain.port.out.OrderEventPublisherPort;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class OrderEventPublisherAdapter implements OrderEventPublisherPort {

    private final RabbitTemplate rabbitTemplate;

    public OrderEventPublisherAdapter(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Override
    public void publishOrderCreatedEvent(Order order) {
        OrderCreatedEventPayload event = OrderCreatedEventPayload.builder()
                .orderId(order.getId())
                .totalAmount(order.getTotalAmount())
                .build();
        
        rabbitTemplate.convertAndSend("order.exchange", "order.created", event);
        System.out.println("Order Service: Published Order Created Event for Order ID: " + order.getId());
    }
}
