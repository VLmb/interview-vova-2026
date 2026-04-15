package ru.tbank.interview.vova.mapper;

import org.springframework.stereotype.Component;
import ru.tbank.interview.vova.dto.OrderResponse;
import ru.tbank.interview.vova.model.Order;
import ru.tbank.interview.vova.model.OrderItem;

import java.math.RoundingMode;

@Component
public class CreateOrderMapper {

    private static final int PRICE_SCALE = 2;

    public OrderResponse toResponse(Order order) {
        return OrderResponse.builder()
                .id(order.getId())
                .status(order.getStatus())
                .items(
                        order.getItems().stream()
                                .map(this::toItem)
                                .toList()
                )
                .totalPrice(order.getTotalPrice().setScale(PRICE_SCALE, RoundingMode.HALF_UP).doubleValue())
                .createdAt(order.getCreatedAt())
                .build();
    }

    private OrderResponse.Item toItem(OrderItem item) {
        return OrderResponse.Item.builder()
                .productId(item.getProduct().getId())
                .productName(item.getProduct().getName())
                .quantity(item.getQuantity())
                .pricePerUnit(item.getPricePerUnit().setScale(PRICE_SCALE, RoundingMode.HALF_UP).doubleValue())
                .totalPrice(item.getTotalPrice().setScale(PRICE_SCALE, RoundingMode.HALF_UP).doubleValue())
                .build();
    }
}
