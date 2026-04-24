package com.example.reviewjava.order.application;

import com.example.reviewjava.common.domain.NotFoundException;
import com.example.reviewjava.order.domain.OrderRepository;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OrderQueryService {

    private final OrderRepository orderRepository;

    public OrderResponse getById(UUID orderId) {
        return orderRepository.findById(orderId)
                .map(OrderResponse::from)
                .orElseThrow(() -> new NotFoundException("Order not found: " + orderId));
    }
}
