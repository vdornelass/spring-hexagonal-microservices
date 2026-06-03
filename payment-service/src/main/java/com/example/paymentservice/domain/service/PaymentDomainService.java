package com.example.paymentservice.domain.service;

import com.example.paymentservice.domain.model.Payment;
import com.example.paymentservice.domain.model.PaymentStatus;
import com.example.paymentservice.domain.port.in.ProcessPaymentCommand;
import com.example.paymentservice.domain.port.in.ProcessPaymentUseCase;
import com.example.paymentservice.domain.port.out.PaymentEventPublisherPort;
import com.example.paymentservice.domain.port.out.PaymentRepositoryPort;

import java.math.BigDecimal;

public class PaymentDomainService implements ProcessPaymentUseCase {

    private final PaymentRepositoryPort paymentRepositoryPort;
    private final PaymentEventPublisherPort paymentEventPublisherPort;

    public PaymentDomainService(PaymentRepositoryPort paymentRepositoryPort, PaymentEventPublisherPort paymentEventPublisherPort) {
        this.paymentRepositoryPort = paymentRepositoryPort;
        this.paymentEventPublisherPort = paymentEventPublisherPort;
    }

    @Override
    public Payment processPayment(ProcessPaymentCommand command) {
        Payment payment = Payment.builder()
                .orderId(command.getOrderId())
                .amount(command.getAmount())
                .build();

        // Business rule to simulate success or failure
        // Amounts above 1000.00 fail to simulate an error path
        if (command.getAmount().compareTo(BigDecimal.valueOf(1000.00)) > 0) {
            payment.fail();
            System.out.println("Payment Domain: Failed transaction for order ID " + command.getOrderId() + " (Limit exceeded)");
        } else {
            payment.complete();
            System.out.println("Payment Domain: Approved transaction for order ID " + command.getOrderId());
        }

        Payment savedPayment = paymentRepositoryPort.save(payment);
        
        // Notify order service of the payment status
        paymentEventPublisherPort.publishPaymentCompletedEvent(savedPayment);

        return savedPayment;
    }
}
