package com.training.microservices.price.repository;



import com.training.microservices.price.model.Price;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class PriceRepository  {

    private final Map<Long, Price> storeProductPrices = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public PriceRepository() {
        storeProductPrices.put(idGenerator.getAndIncrement(), new Price(1L, 120.0));
        storeProductPrices.put(idGenerator.getAndIncrement(), new Price(2L, 60.0));
        storeProductPrices.put(idGenerator.getAndIncrement(), new Price(3L, 200.0));
        storeProductPrices.put(idGenerator.getAndIncrement(), new Price(4L, 45.0));
    }

    public Price findByProductId(Long productId) {
        return storeProductPrices.get(productId);
    }

    public void save(Price price){
        storeProductPrices.put(idGenerator.getAndIncrement(), price);
    }
}
