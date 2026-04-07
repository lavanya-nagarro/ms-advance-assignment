package com.training.microservices.product.client;

import com.training.microservices.product.model.PriceResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@FeignClient(name = "price-service")
public interface PriceClient {

    @RequestMapping(method= RequestMethod.GET, value="/api/prices/{productId}")
    PriceResponse getPriceByProductId(@PathVariable Long productId);
}