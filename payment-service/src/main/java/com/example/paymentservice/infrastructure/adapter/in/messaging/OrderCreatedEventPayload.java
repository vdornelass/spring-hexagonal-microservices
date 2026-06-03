package com.example.paymentservice.infrastructure.adapter.in.messaging;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderCreatedEventPayload implements Serializable {
    private Long orderId;
    private BigDecimal totalAmount;
}
