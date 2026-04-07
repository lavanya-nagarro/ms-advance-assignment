package com.training.microservices.order.controller;

import com.training.microservices.order.dto.CartRequest;
import com.training.microservices.order.dto.CartResponse;
import com.training.microservices.order.dto.OrderResponse;
import com.training.microservices.order.service.CartService;
import com.training.microservices.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RequiredArgsConstructor
@RestController
@RequestMapping("/api/cart")
@Slf4j
public class CartController {

    private final CartService cartService;
    private final OrderService orderService;

    @PostMapping("/add")
    public ResponseEntity<String> addToCart(@RequestBody CartRequest cartRequest) {
        log.debug("Addtocart method is started");
        cartService.addToCart(cartRequest.userId(), cartRequest.productId()
                , cartRequest.quantity(), cartRequest.email(), cartRequest.userName());
        log.debug("Addtocart method is end");
        return ResponseEntity.ok("Item added to cart");
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<CartResponse>> viewCart(@PathVariable Long userId) {
        log.debug("Viewcart method is started");
        List<CartResponse> cart = cartService.viewCart(userId);
        log.debug("Viewcart method is end");
        return ResponseEntity.ok(cart);
    }

    @DeleteMapping("/remove")
    public ResponseEntity<String> removeFromCart(
            @RequestParam Long userId,
            @RequestParam Long productId) {

        cartService.removeFromCart(userId, productId);
        log.debug("Item removed from cart");
        return ResponseEntity.ok("Item removed from cart");
    }

    @DeleteMapping("/clear/{userId}")
    public ResponseEntity<String> clearCart(@PathVariable Long userId) {

        cartService.clearCart(userId);

        log.debug("Cart cleared sucessfully");
        return ResponseEntity.ok("Cart cleared");
    }

    @PostMapping("/checkout/{userId}")
    public ResponseEntity<OrderResponse> checkout(@PathVariable Long userId) {
        log.debug("Cart checkout method started");
        OrderResponse order = orderService.placeOrder(userId);
        log.debug("Order has been placed {}", order.orderId());
        return ResponseEntity.ok(order);
    }
}
