package ru.tbank.interview.vova.mapper;

import org.springframework.stereotype.Component;
import ru.tbank.interview.vova.dto.OperationResponse;
import ru.tbank.interview.vova.model.StockOperation;

@Component
public class StockOperationMapper {

    public OperationResponse toResponse(StockOperation operation) {
        return OperationResponse.builder()
                .id(operation.getId())
                .productId(operation.getProduct().getId())
                .operation(operation.getOperationType())
                .amount(operation.getAmount())
                .quantityAfter(operation.getQuantityAfter())
                .quantityBefore(operation.getQuantityBefore())
                .createdAt(operation.getCreatedAt())
                .build();

    }

}
