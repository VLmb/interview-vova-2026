package ru.tbank.interview.vova.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.tbank.interview.vova.model.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
