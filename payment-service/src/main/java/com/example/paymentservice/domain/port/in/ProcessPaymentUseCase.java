package com.example.paymentservice.domain.port.in;

import com.example.paymentservice.domain.model.Payment;

public interface ProcessPaymentUseCase {
    Payment processPayment(ProcessPaymentCommand command);
}
