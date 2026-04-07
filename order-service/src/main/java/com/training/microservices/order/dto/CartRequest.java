package com.training.microservices.order.dto;

public record CartRequest(Long userId, Long productId, int quantity, String email, String userName) {
}
