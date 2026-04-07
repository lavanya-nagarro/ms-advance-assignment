package com.training.microservices.product.service;

import com.training.microservices.product.client.PriceClient;
import com.training.microservices.product.dto.ProductRequest;
import com.training.microservices.product.dto.ProductResponse;
import com.training.microservices.product.exception.DuplicateProductException;
import com.training.microservices.product.exception.ProductNotFoundException;
import com.training.microservices.product.model.PriceResponse;
import com.training.microservices.product.model.Product;
import com.training.microservices.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;

import java.util.List;


@Slf4j
@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final PriceClient priceClient;


    public ProductResponse createProduct(ProductRequest productRequest){
        if (productRepository.existsByName(productRequest.name())){
            throw new DuplicateProductException(
                    "Product already exists with name: " + productRequest.name()
            );
        }

        Product product = Product.builder()
                .name(productRequest.name())
                .description(productRequest.description())
                .design(productRequest.design())
                .size(productRequest.size())
                .build();
        productRepository.save(product);
        log.info("Product Created Successfully {}", product.getId());
        return new ProductResponse(product.getId(),product.getName(), product.getDescription(),
                product.getDesign(), product.getSize(),getPriceSafely(product.getId()));
    }

    public List<ProductResponse> getProducts() {
       return productRepository.findAll().stream()
                .map(product -> new ProductResponse(product.getId(),product.getName(), product.getDescription(),
                        product.getDesign(), product.getSize(),
                        getPriceSafely(product.getId())))
                .toList();
    }

    public ProductResponse getProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException("Product not found with id: " + id)
                );

        log.info("get the productwith {}",product.getId() );
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getDesign(),
                product.getSize(),
                getPriceSafely(product.getId())
        );
    }

    private Double getPriceSafely(Long productId) {
        try {

            log.info("Product requested for price from price-service {}",productId);
            PriceResponse response = priceClient.getPriceByProductId(productId);
            log.info("Product price is loaded from price-service {}",productId);

            return response != null ? response.getPrice() : null;
        } catch (HttpClientErrorException.NotFound ex) {
            log.warn("Price not found for productId: {}", productId);
            return 0.0; // or return 0.0 if required
        } catch (Exception ex) {
            log.error("Error fetching price for productId: {}", productId, ex);
            return 0.0;
        }
    }

    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));
        productRepository.delete(product);
        log.error("product has been deleted successfully {}", id);
    }

}
