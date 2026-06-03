package com.example.paymentservice.infrastructure.adapter.in.messaging;

import com.example.paymentservice.domain.port.in.ProcessPaymentCommand;
import com.example.paymentservice.domain.port.in.ProcessPaymentUseCase;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class OrderEventConsumer {

    private final ProcessPaymentUseCase processPaymentUseCase;

    public OrderEventConsumer(ProcessPaymentUseCase processPaymentUseCase) {
        this.processPaymentUseCase = processPaymentUseCase;
    }

    @RabbitListener(queues = "order-created-queue")
    public void consumeOrderCreatedEvent(OrderCreatedEventPayload event) {
        System.out.println("Payment Service: Received Order Created Event for Order ID: " + event.getOrderId() + " with amount: " + event.getTotalAmount());
        
        ProcessPaymentCommand command = ProcessPaymentCommand.builder()
                .orderId(event.getOrderId())
                .amount(event.getTotalAmount())
                .build();

        processPaymentUseCase.processPayment(command);
    }
}
