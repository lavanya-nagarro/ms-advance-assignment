package com.training.microservices.order.repository;

import com.training.microservices.order.dto.OrderResponse;
import com.training.microservices.order.model.Order;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class OrderRepository {

    private final Map<Long, Order> store = new ConcurrentHashMap<>();

    private final AtomicLong orderIdGenerator = new AtomicLong(1);


    public Order save(Order order) {

        long orderId = orderIdGenerator.getAndIncrement();
        order.setId(orderId);

        store.put(orderId, order);
        return order;
    }


    public List<Order> findByUserId(Long userId) {
        return store.values().stream()
                .filter(order -> order.getUserId().equals(userId))
                .toList();
    }


    public List<Order> findAll() {
        return new ArrayList<>(store.values());
    }

}
