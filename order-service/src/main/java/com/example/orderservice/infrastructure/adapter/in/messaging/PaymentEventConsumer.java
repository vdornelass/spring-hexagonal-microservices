package com.example.orderservice.infrastructure.adapter.in.messaging;

import com.example.orderservice.domain.model.OrderStatus;
import com.example.orderservice.domain.port.in.UpdateOrderStatusUseCase;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class PaymentEventConsumer {

    private final UpdateOrderStatusUseCase updateOrderStatusUseCase;

    public PaymentEventConsumer(UpdateOrderStatusUseCase updateOrderStatusUseCase) {
        this.updateOrderStatusUseCase = updateOrderStatusUseCase;
    }

    @RabbitListener(queues = "payment-completed-queue")
    public void consumePaymentCompletedEvent(PaymentCompletedEventPayload event) {
        System.out.println("Order Service: Received Payment Event for Order ID: " + event.getOrderId() + " with status: " + event.getStatus());
        
        OrderStatus status = "COMPLETED".equalsIgnoreCase(event.getStatus()) 
                ? OrderStatus.PAID 
                : OrderStatus.FAILED;

        updateOrderStatusUseCase.updateStatus(event.getOrderId(), status);
        System.out.println("Order Service: Order status updated to " + status + " for Order ID: " + event.getOrderId());
    }
}
