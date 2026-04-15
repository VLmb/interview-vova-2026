package ru.tbank.interview.vova.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.util.List;

public record CreateOrderRequest (
        @NotNull @Size(min = 1, max = 100) List<Item> items
) {

    public record Item(
            @NotNull @Positive Long productId,
            @NotNull @Positive Integer quantity
    ) {}
}
