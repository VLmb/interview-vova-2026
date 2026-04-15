package ru.tbank.interview.vova.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.tbank.interview.vova.dto.CreateOrderRequest;
import ru.tbank.interview.vova.dto.OrderResponse;
import ru.tbank.interview.vova.exception.DuplicateProductInOrderException;
import ru.tbank.interview.vova.exception.InsufficientStockException;
import ru.tbank.interview.vova.exception.ResourceNotFoundException;
import ru.tbank.interview.vova.exception.dto.InsufficientStockErrorResponse;
import ru.tbank.interview.vova.mapper.CreateOrderMapper;
import ru.tbank.interview.vova.model.Order;
import ru.tbank.interview.vova.model.OrderItem;
import ru.tbank.interview.vova.model.OrderStatus;
import ru.tbank.interview.vova.model.Product;
import ru.tbank.interview.vova.repository.OrderRepository;
import ru.tbank.interview.vova.repository.ProductRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final CreateOrderMapper orderMapper;

    private static final int PRICE_SCALE = 2;

    @Override
    @Transactional
    public OrderResponse create(CreateOrderRequest request) {

        BigDecimal totalOrderPrice = BigDecimal.ZERO;
        List<InsufficientStockErrorResponse.Item> insufficientItems = new ArrayList<>();
        List<OrderItem> orderItems = new ArrayList<>();
        Order newOrder = new Order();

        if (haveDuplicates(request.items())) {
            throw new DuplicateProductInOrderException("There are duplicate products in the request");
        }

        for (var item: request.items()) {
            Product product = productRepository.findById(item.productId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + item.productId()));

            if (product.getQuantity() < item.quantity()) {
                insufficientItems.add(
                        new InsufficientStockErrorResponse.Item(
                                product.getId(),
                                product.getName(),
                                item.quantity(),
                                product.getQuantity()
                        )
                );
            } else {
                BigDecimal totalOrderItemsPrice = calculateTotalPrice(product.getPrice(), item.quantity());
                OrderItem orderItem = OrderItem.builder()
                        .quantity(item.quantity())
                        .product(product)
                        .pricePerUnit(product.getPrice())
                        .totalPrice(totalOrderItemsPrice)
                        .order(newOrder)
                        .build();

                orderItems.add(orderItem);
                totalOrderPrice = totalOrderPrice.add(totalOrderItemsPrice);

                Integer newProductQuantity = product.getQuantity() - item.quantity();
                product.setQuantity(newProductQuantity);
                productRepository.save(product);
            }
        }

        if (insufficientItems.isEmpty()) {
            newOrder.setItems(orderItems);
            newOrder.setCreatedAt(OffsetDateTime.now());
            newOrder.setTotalPrice(totalOrderPrice);
            newOrder.setStatus(OrderStatus.CREATED);
            orderRepository.save(newOrder);
        } else {
            throw new InsufficientStockException(insufficientItems);
        }

        return orderMapper.toResponse(newOrder);
    }

    @Override
    @Transactional(readOnly = true)
    public OrderResponse getOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found: " + id));

        return orderMapper.toResponse(order);
    }

    private BigDecimal calculateTotalPrice(BigDecimal pricePerUnit, Integer quantity) {
        return pricePerUnit
                .multiply(BigDecimal.valueOf(quantity))
                .setScale(PRICE_SCALE, RoundingMode.HALF_UP);
    }

    private boolean haveDuplicates(List<CreateOrderRequest.Item> items) {
        Set<Long> ids = new HashSet<>();
        for (var item: items) {
            if (ids.contains(item.productId())) {
                return true;
            }
            ids.add(item.productId());
        }
        return false;
    }
}
