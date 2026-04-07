package com.training.microservices.order.dto;

import com.training.microservices.order.model.UserDetails;

public record CartResponse (
     Long productId,
     Long userId,
     String productName,
     UserDetails userDetails,
     double price,
     int quantity,
     double total){
}
