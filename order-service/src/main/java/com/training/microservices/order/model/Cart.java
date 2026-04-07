package com.training.microservices.order.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class Cart {

    private Long userId;
    private UserDetails userDetails;
    private List<CartItem> items = new ArrayList<>();
}
