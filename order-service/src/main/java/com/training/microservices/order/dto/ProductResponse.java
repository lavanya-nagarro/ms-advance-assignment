package com.training.microservices.order.dto;

public record ProductResponse(Long id, String name, String description, String design, String size, Double price) {
}
