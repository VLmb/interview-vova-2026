package ru.tbank.interview.vova.dto;

import lombok.Builder;
import ru.tbank.interview.vova.model.OperationType;

import java.time.OffsetDateTime;

@Builder
public record OperationResponse(
        Long id,
        Long productId,
        OperationType operation,
        Integer amount,
        Integer quantityBefore,
        Integer quantityAfter,
        OffsetDateTime createdAt
) {
}
