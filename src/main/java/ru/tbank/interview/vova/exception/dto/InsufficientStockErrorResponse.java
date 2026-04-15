package ru.tbank.interview.vova.exception.dto;

import java.util.List;

public record InsufficientStockErrorResponse(
        String error,
        List<Item> items
) {
    public record Item(
            Long productId,
            String productName,
            Integer requested,
            Integer available
    ) {}
}
