package ru.tbank.interview.vova.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

@Entity
@Table(name = "stock_operations")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StockOperation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Enumerated(EnumType.STRING)
    @Column(name = "operation", nullable = false)
    private OperationType operationType;

    @Column(name = "amount", nullable = false)
    private Integer amount;

    @Column(name = "quantityBefore", nullable = false)
    private Integer quantityBefore;

    @Column(name = "quantityAfter", nullable = false)
    private Integer quantityAfter;

    @Column(name = "createdAt", nullable = false)
    private OffsetDateTime createdAt;
}
