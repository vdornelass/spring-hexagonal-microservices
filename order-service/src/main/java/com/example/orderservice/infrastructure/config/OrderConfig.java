package com.example.orderservice.infrastructure.config;

import com.example.orderservice.domain.port.out.OrderEventPublisherPort;
import com.example.orderservice.domain.port.out.OrderRepositoryPort;
import com.example.orderservice.domain.service.OrderDomainService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OrderConfig {

    @Bean
    public OrderDomainService orderDomainService(
            OrderRepositoryPort orderRepositoryPort,
            OrderEventPublisherPort orderEventPublisherPort) {
        return new OrderDomainService(orderRepositoryPort, orderEventPublisherPort);
    }
}
