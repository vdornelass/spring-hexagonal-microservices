package com.example.orderservice.infrastructure.adapter.out.persistence;

import com.example.orderservice.domain.model.Order;
import com.example.orderservice.domain.model.OrderItem;
import com.example.orderservice.domain.port.out.OrderRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class OrderRepositoryAdapter implements OrderRepositoryPort {

    private final JpaOrderRepository jpaOrderRepository;

    public OrderRepositoryAdapter(JpaOrderRepository jpaOrderRepository) {
        this.jpaOrderRepository = jpaOrderRepository;
    }

    @Override
    public Order save(Order order) {
        OrderEntity entity = toEntity(order);
        OrderEntity savedEntity = jpaOrderRepository.save(entity);
        return toDomain(savedEntity);
    }

    @Override
    public Optional<Order> findById(Long id) {
        return jpaOrderRepository.findById(id).map(this::toDomain);
    }

    private OrderEntity toEntity(Order order) {
        if (order == null) {
            return null;
        }
        return OrderEntity.builder()
                .id(order.getId())
                .customerName(order.getCustomerName())
                .status(order.getStatus())
                .totalAmount(order.getTotalAmount())
                .items(order.getItems().stream()
                        .map(this::toEntity)
                        .collect(Collectors.toList()))
                .build();
    }

    private Order toDomain(OrderEntity entity) {
        if (entity == null) {
            return null;
        }
        return Order.builder()
                .id(entity.getId())
                .customerName(entity.getCustomerName())
                .status(entity.getStatus())
                .totalAmount(entity.getTotalAmount())
                .items(entity.getItems().stream()
                        .map(this::toDomain)
                        .collect(Collectors.toList()))
                .build();
    }

    private OrderItemEntity toEntity(OrderItem item) {
        if (item == null) {
            return null;
        }
        return OrderItemEntity.builder()
                .productId(item.getProductId())
                .price(item.getPrice())
                .quantity(item.getQuantity())
                .build();
    }

    private OrderItem toDomain(OrderItemEntity entity) {
        if (entity == null) {
            return null;
        }
        return OrderItem.builder()
                .productId(entity.getProductId())
                .price(entity.getPrice())
                .quantity(entity.getQuantity())
                .build();
    }
}
