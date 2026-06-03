package com.example.paymentservice.domain.port.out;

import com.example.paymentservice.domain.model.Payment;

public interface PaymentEventPublisherPort {
    void publishPaymentCompletedEvent(Payment payment);
}
