package ru.tbank.interview.vova.dto;

import lombok.Builder;
import ru.tbank.interview.vova.model.OrderStatus;

import java.time.OffsetDateTime;
import java.util.List;

@Builder
public record OrderResponse(
        Long id,
        OrderStatus status,
        List<Item> items,
        Double totalPrice,
        OffsetDateTime createdAt
) {
    @Builder
    public record Item (
            Long productId,
            String productName,
            Integer quantity,
            Double pricePerUnit,
            Double totalPrice
    ) { }
}
