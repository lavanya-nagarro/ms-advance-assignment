package com.training.microservices.order.dto;
import com.training.microservices.order.model.OrderItem;
import com.training.microservices.order.model.UserDetails;

import java.util.List;

public record OrderResponse (
     Long userId,
     Long orderId,
     List<OrderItem> items,
     UserDetails userDetails,
     double totalAmount){
}
