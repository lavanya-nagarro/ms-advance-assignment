package com.training.microservices.price.service;

import com.training.microservices.price.dto.ProductPriceRequest;
import com.training.microservices.price.model.Price;
import com.training.microservices.price.repository.PriceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PriceService {

    private final PriceRepository priceRepository;

    public Price getPriceByProductId(Long productId) {
        return Optional.ofNullable(priceRepository.findByProductId(productId))
                .orElseThrow(() -> new RuntimeException("Price is fund for product"+ productId));
    }

    public Price createPriceForProduct(ProductPriceRequest productPriceRequest){
        Price price = Price.builder().productId(productPriceRequest.productId())
                .price(productPriceRequest.price()).build();
        priceRepository.save(price);
        return price;
    }
}