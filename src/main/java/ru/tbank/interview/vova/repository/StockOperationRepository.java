package ru.tbank.interview.vova.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.tbank.interview.vova.model.StockOperation;

@Repository
public interface StockOperationRepository extends JpaRepository<StockOperation, Long> {
    Page<StockOperation> findByProductIdOrderByCreatedAtDesc(Long productId, Pageable pageable);
}
