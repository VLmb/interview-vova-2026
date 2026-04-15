package ru.tbank.interview.vova.exception;

import lombok.Getter;
import ru.tbank.interview.vova.exception.dto.InsufficientStockErrorResponse;

import java.util.List;

@Getter
public class InsufficientStockException extends RuntimeException {
    private final List<InsufficientStockErrorResponse.Item> items;

    public InsufficientStockException(
            List<InsufficientStockErrorResponse.Item> items
    ) {
        super("Insufficient stock");
        this.items = items;
    }

}
