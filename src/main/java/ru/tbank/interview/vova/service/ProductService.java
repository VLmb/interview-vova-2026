package ru.tbank.interview.vova.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import ru.tbank.interview.vova.dto.CreateProductRequest;
import ru.tbank.interview.vova.dto.ProductResponse;
import ru.tbank.interview.vova.dto.UpdateProductRequest;

public interface ProductService {
    ProductResponse create(CreateProductRequest request);
    ProductResponse getById(Long id);
    Page<ProductResponse> getAll(Pageable pageable);
    ProductResponse update(Long id, UpdateProductRequest request);
    void delete(Long id);
}
