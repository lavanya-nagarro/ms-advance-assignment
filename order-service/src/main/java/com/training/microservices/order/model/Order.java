package com.training.microservices.order.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@Builder
@Data
@AllArgsConstructor
public class Order {

    private Long id;
    private Long userId;
    private UserDetails userDetails;
    private Double totalAmount;
    private List<OrderItem> items;
}
