package ru.tbank.interview.vova.service;

import ru.tbank.interview.vova.dto.CreateOrderRequest;
import ru.tbank.interview.vova.dto.OrderResponse;

public interface OrderService {
    OrderResponse create(CreateOrderRequest request);
    OrderResponse getOrder(Long id);
}
