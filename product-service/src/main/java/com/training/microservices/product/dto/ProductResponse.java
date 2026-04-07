package com.training.microservices.product.dto;

import java.math.BigDecimal;

public record ProductResponse(Long id, String name, String description,String design, String size, Double price) {
}
