package com.example.orderservice.domain.port.in;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateOrderCommand {
    private String customerName;
    private List<CommandItem> items;

    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class CommandItem {
        private String productId;
        private BigDecimal price;
        private Integer quantity;
    }
}
