package com.training.microservices.order.service;

import com.training.microservices.order.client.ProductClient;
import com.training.microservices.order.dto.OrderResponse;
import com.training.microservices.order.dto.ProductResponse;
import com.training.microservices.order.event.OrderPlacedEvent;
import com.training.microservices.order.exception.CartNotFoundException;
import com.training.microservices.order.model.Cart;
import com.training.microservices.order.model.CartItem;
import com.training.microservices.order.model.Order;
import com.training.microservices.order.model.OrderItem;
import com.training.microservices.order.repository.CartRepository;
import com.training.microservices.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class OrderService {

    private final CartRepository cartRepository;
    private final OrderRepository orderRepository;
    private final ProductClient productClient;
    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public OrderResponse placeOrder(Long userId) {

        Cart cart = cartRepository.findByUserId(userId);

        if (cart == null || cart.getItems().isEmpty()) {
            throw new CartNotFoundException("Cart is empty for userId: " + userId);
        }

        List<CartItem> items = cart.getItems();

        double totalAmount = 0.0;
        List<OrderItem> orderItems = new ArrayList<>();

        for (CartItem item : items) {

            ProductResponse product;
            try {
                log.info("calling productClient from product service: {}", item.getProductId());
                product = productClient.getProduct(item.getProductId());
            } catch (Exception ex) {
                log.error("Failed to fetch product details for productId: {}", item.getProductId());
                throw new RuntimeException(
                        "Failed to fetch product details for productId: " + item.getProductId()
                );
            }

            double price = product.price() != null ? product.price() : 1.0;
            double itemTotal = price * item.getQuantity();

            totalAmount += itemTotal;

            orderItems.add(new OrderItem(
                    product.id(),
                    product.name(),
                    item.getQuantity(),
                    price,
                    itemTotal
            ));
        }

        Order order = Order.builder()
                .userId(userId)
                .totalAmount(totalAmount)
                .userDetails(cart.getUserDetails())
                .items(orderItems)
                .build();
        Order savedOrder = orderRepository.save(order);
        OrderPlacedEvent event =
                new OrderPlacedEvent(savedOrder.getId(), savedOrder.getUserDetails().getEmail());

        log.info("Sending OrderPlacedEvent {} to kafka topic order-placed", event);
        try{
            kafkaTemplate.send("order-placed", savedOrder.getId()+"-"+ savedOrder.getUserDetails().getEmail());
        }catch(Exception ex){
            ex.printStackTrace();
            log.error("Exception while sending order placed notification {}", ex.getMessage() );
        }
        log.info("Sent OrderPlacedEvent {} to kafka topic order-placed", event);
        cartRepository.clearCart(userId);
        log.info("User {} cart removed", userId);
        return new OrderResponse(
                savedOrder.getUserId(),
                savedOrder.getId(),
                savedOrder.getItems(),
                savedOrder.getUserDetails(),
                savedOrder.getTotalAmount()
        );
    }

}
