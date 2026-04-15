package ru.tbank.interview.vova.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record SellRequest(
        @NotNull @Positive Integer amount
) {
}
