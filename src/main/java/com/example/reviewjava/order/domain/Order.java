package com.example.reviewjava.order.domain;

import com.example.reviewjava.common.domain.BusinessRuleViolationException;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.UUID;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "orders")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Order {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Column(name = "user_id", nullable = false, updatable = false)
    private UUID userId;

    @Column(nullable = false, length = 255)
    private String description;

    @Column(nullable = false)
    private int quantity;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    private Order(UUID id, UUID userId, String description, int quantity, Instant createdAt) {
        this.id = id;
        this.userId = userId;
        this.description = description;
        this.quantity = quantity;
        this.createdAt = createdAt;
    }

    public static Order create(UUID userId, String description, int quantity) {
        if (quantity <= 0) {
            throw new BusinessRuleViolationException("Order quantity must be greater than zero.");
        }
        return new Order(UUID.randomUUID(), userId, description.trim(), quantity, Instant.now());
    }
}
