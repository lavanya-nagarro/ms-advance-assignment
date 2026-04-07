package com.training.microservices.order.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class OrderItem {

    private Long itemId;
    private String itemName;
    private int Quantity;
    private Double price;
    private Double totalAmount;

}
