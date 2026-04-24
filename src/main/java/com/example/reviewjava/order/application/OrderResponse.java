package com.example.reviewjava.order.application;

import com.example.reviewjava.order.domain.Order;
import java.time.Instant;
import java.util.UUID;

public record OrderResponse(UUID id, UUID userId, String description, int quantity, Instant createdAt) {

    public static OrderResponse from(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getUserId(),
                order.getDescription(),
                order.getQuantity(),
                order.getCreatedAt()
        );
    }
}
