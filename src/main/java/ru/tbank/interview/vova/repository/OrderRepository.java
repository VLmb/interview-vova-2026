package ru.tbank.interview.vova.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.tbank.interview.vova.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
