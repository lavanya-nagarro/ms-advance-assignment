package com.training.microservices.order.service;

import com.training.microservices.order.client.ProductClient;
import com.training.microservices.order.dto.CartResponse;
import com.training.microservices.order.dto.ProductResponse;
import com.training.microservices.order.dto.OrderResponse;
import com.training.microservices.order.event.OrderPlacedEvent;
import com.training.microservices.order.exception.CartNotFoundException;
import com.training.microservices.order.model.*;
import com.training.microservices.order.repository.CartRepository;
import com.training.microservices.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;
    private final ProductClient productClient;

    public void addToCart(Long userId, Long productId, int qty, String email, String userName) {

        if (qty <= 0) {
            log.error("Quantity must be greater than 0");
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }
        // Get existing cart OR create new
        Cart cart = cartRepository.findByUserId(userId);
        if (cart == null) {
            cart = new Cart(userId, new UserDetails(email, userName), new ArrayList<>());
        }

        List<CartItem> items = cart.getItems();
        Optional<CartItem> existing = items.stream()
                .filter(i -> i.getProductId().equals(productId))
                .findFirst();

        if (existing.isPresent()) {
            existing.get().setQuantity(existing.get().getQuantity() + qty);
        } else {
            items.add(new CartItem(productId, qty));
        }
        cart.setItems(items);
        cartRepository.save(cart);
    }

    public List<CartResponse> viewCart(Long userId) {

        Cart cart = cartRepository.findByUserId(userId);

        if (cart == null || cart.getItems().isEmpty()) {
            throw new RuntimeException("Cart is empty for userId: " + userId);
        }

        List<CartItem> items = cart.getItems();

        return items.stream().map(item -> {
            log.info("Fetch the product {} details from product-service", item.getProductId());

            ProductResponse product = productClient.getProduct(item.getProductId());

            double price = product.price();
            double total = price * item.getQuantity();

            return new CartResponse(
                    product.id(),
                    userId,
                    product.name(),
                    cart.getUserDetails(),
                    price,
                    item.getQuantity(),
                    total
            );
        }).toList();
    }

    public void removeFromCart(Long userId, Long productId) {

        Cart cart = cartRepository.findByUserId(userId);

        if (cart == null || cart.getItems().isEmpty()) {
            log.error("Cart is empty for userId: {}", userId);
            throw new CartNotFoundException("Cart is empty for userId: " + userId);
        }

        List<CartItem> items = cart.getItems();

        boolean removed = items.removeIf(item -> item.getProductId().equals(productId));

        if (!removed) {
            throw new RuntimeException(
                    "Product not found in cart for productId: " + productId
            );
        }

        if (items.isEmpty()) {
            cartRepository.clearCart(userId);
        } else {
            cartRepository.save(cart);
        }
    }

    public void clearCart(Long userId) {
        cartRepository.clearCart(userId);
    }

}
