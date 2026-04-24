package com.example.reviewjava.order.infrastructure;

import com.example.reviewjava.order.domain.Order;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

interface OrderJpaRepository extends JpaRepository<Order, UUID> {
}
