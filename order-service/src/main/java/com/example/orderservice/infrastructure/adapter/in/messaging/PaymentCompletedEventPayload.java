package com.example.orderservice.infrastructure.adapter.in.messaging;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentCompletedEventPayload implements Serializable {
    private Long orderId;
    private String status; // "COMPLETED" or "FAILED"
}
