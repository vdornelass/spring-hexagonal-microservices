package com.example.paymentservice.domain.port.in;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProcessPaymentCommand {
    private Long orderId;
    private BigDecimal amount;
}
