package com.training.microservices.price.controller;

import com.training.microservices.price.dto.ProductPriceRequest;
import com.training.microservices.price.model.Price;
import com.training.microservices.price.service.PriceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/prices")
@RequiredArgsConstructor
public class PriceController {
    private final PriceService priceService;


    @GetMapping("/{productId}")
    public Price getPrice(@PathVariable Long productId) {
        return priceService.getPriceByProductId(productId);
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Price createPrice(@RequestBody ProductPriceRequest productPriceRequest) {
        return priceService.createPriceForProduct(productPriceRequest);
    }
}
