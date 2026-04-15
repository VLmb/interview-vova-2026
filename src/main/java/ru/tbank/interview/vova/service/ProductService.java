package ru.tbank.interview.vova.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import ru.tbank.interview.vova.dto.*;

import java.util.List;

public interface ProductService {
    ProductResponse create(CreateProductRequest request);
    ProductResponse getById(Long id);
    Page<ProductResponse> getAll(Pageable pageable);
    ProductResponse update(Long id, UpdateProductRequest request);
    void delete(Long id);
    ProductResponse restock(Long id, RestockRequest request);
    ProductResponse sell(Long id, SellRequest request);
    List<OperationResponse> history(Long productId, int size, int page);
}
