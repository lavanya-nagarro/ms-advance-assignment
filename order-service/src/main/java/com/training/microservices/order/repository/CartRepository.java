package com.training.microservices.order.repository;

import com.training.microservices.order.model.Cart;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Repository
public class CartRepository {

    private final Map<Long, Cart> store = new ConcurrentHashMap<>();

    public Cart findByUserId(Long userId) {
        return store.get(userId);
    }

    public void save(Cart cart) {
        store.put(cart.getUserId(), cart);
    }

    public void deleteByUserId(Long userId) {
        store.remove(userId);
    }

    public void clearCart(Long userId) {
        Cart cart = store.get(userId);
        if (cart != null) {
            log.info("Removed cart items from {} user", userId);
            cart.getItems().clear(); // clear only items, keep user details
        }
    }
}
