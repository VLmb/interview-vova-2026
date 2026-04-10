package ru.tbank.interview.vova.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ru.tbank.interview.vova.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}
