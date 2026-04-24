package com.example.reviewjava.order.application;

import com.example.reviewjava.order.domain.Order;
import com.example.reviewjava.order.domain.OrderRepository;
import com.example.reviewjava.user.api.UserLookup;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderCommandService {

    private final OrderRepository orderRepository;
    private final UserLookup userLookup;

    public OrderResponse create(CreateOrderRequest request) {
        userLookup.getRequiredUser(request.userId());
        var order = Order.create(request.userId(), request.description(), request.quantity());
        return OrderResponse.from(orderRepository.save(order));
    }
}
