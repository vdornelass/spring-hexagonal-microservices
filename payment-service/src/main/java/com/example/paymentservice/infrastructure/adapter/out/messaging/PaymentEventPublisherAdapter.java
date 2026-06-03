package com.example.paymentservice.infrastructure.adapter.out.messaging;

import com.example.paymentservice.domain.model.Payment;
import com.example.paymentservice.domain.port.out.PaymentEventPublisherPort;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class PaymentEventPublisherAdapter implements PaymentEventPublisherPort {

    private final RabbitTemplate rabbitTemplate;

    public PaymentEventPublisherAdapter(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Override
    public void publishPaymentCompletedEvent(Payment payment) {
        PaymentCompletedEventPayload event = PaymentCompletedEventPayload.builder()
                .orderId(payment.getOrderId())
                .status(payment.getStatus().name())
                .build();

        rabbitTemplate.convertAndSend("payment.exchange", "payment.completed", event);
        System.out.println("Payment Service: Published Payment Completed Event for Order ID: " + payment.getOrderId() + " with status: " + payment.getStatus());
    }
}
