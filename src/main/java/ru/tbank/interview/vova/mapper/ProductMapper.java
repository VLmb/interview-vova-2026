package ru.tbank.interview.vova.mapper;

import org.springframework.stereotype.Component;
import ru.tbank.interview.vova.dto.CreateProductRequest;
import ru.tbank.interview.vova.dto.ProductResponse;
import ru.tbank.interview.vova.model.Product;

@Component
public class ProductMapper {

    public Product toEntity(CreateProductRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setSku(request.getSku());
        product.setQuantity(request.getQuantity());
        product.setPrice(request.getPrice());
        product.setCategory(request.getCategory());
        return product;
    }

    public ProductResponse toResponse(Product product) {
        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .sku(product.getSku())
                .quantity(product.getQuantity())
                .price(product.getPrice())
                .category(product.getCategory())
                .createdAt(product.getCreatedAt())
                .updatedAt(product.getUpdatedAt())
                .build();
    }
}
