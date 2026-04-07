package com.training.microservices.order.client;

import com.training.microservices.order.dto.ProductResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@FeignClient(name="product-service")
public interface ProductClient {

    @RequestMapping(method= RequestMethod.GET, value="/api/products/{productId}")
    ProductResponse getProduct(@PathVariable("productId") Long ProductId);
}
