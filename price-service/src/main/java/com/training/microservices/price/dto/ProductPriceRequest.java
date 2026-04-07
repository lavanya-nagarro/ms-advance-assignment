package com.training.microservices.price.dto;

public record ProductPriceRequest( Long productId,
                                   Double price) {
}
