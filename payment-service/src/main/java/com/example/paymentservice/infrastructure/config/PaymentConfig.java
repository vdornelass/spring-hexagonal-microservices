package com.example.paymentservice.infrastructure.config;

import com.example.paymentservice.domain.port.out.PaymentEventPublisherPort;
import com.example.paymentservice.domain.port.out.PaymentRepositoryPort;
import com.example.paymentservice.domain.service.PaymentDomainService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PaymentConfig {

    @Bean
    public PaymentDomainService paymentDomainService(
            PaymentRepositoryPort paymentRepositoryPort,
            PaymentEventPublisherPort paymentEventPublisherPort) {
        return new PaymentDomainService(paymentRepositoryPort, paymentEventPublisherPort);
    }
}
