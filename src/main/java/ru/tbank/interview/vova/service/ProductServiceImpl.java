package ru.tbank.interview.vova.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.tbank.interview.vova.dto.*;
import ru.tbank.interview.vova.exception.IncorrectSellQuantityException;
import ru.tbank.interview.vova.exception.ResourceNotFoundException;
import ru.tbank.interview.vova.mapper.ProductMapper;
import ru.tbank.interview.vova.mapper.StockOperationMapper;
import ru.tbank.interview.vova.model.OperationType;
import ru.tbank.interview.vova.model.Product;
import ru.tbank.interview.vova.model.StockOperation;
import ru.tbank.interview.vova.repository.ProductRepository;
import ru.tbank.interview.vova.repository.StockOperationRepository;

import java.time.OffsetDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final StockOperationRepository operationRepository;
    private final ProductMapper productMapper;
    private final StockOperationMapper operationMapper;

    @Override
    @Transactional
    public ProductResponse create(CreateProductRequest request) {
        Product product = productMapper.toEntity(request);
        Product saved = productRepository.save(product);
        return productMapper.toResponse(saved);
    }

    @Override
    public ProductResponse getById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));
        return productMapper.toResponse(product);
    }

    @Override
    public Page<ProductResponse> getAll(Pageable pageable) {
        return productRepository.findAll(pageable)
                .map(productMapper::toResponse);
    }

    @Override
    @Transactional
    public ProductResponse update(Long id, UpdateProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));

        if (request.getName() != null) {
            product.setName(request.getName());
        }
        if (request.getPrice() != null) {
            product.setPrice(request.getPrice());
        }
        if (request.getCategory() != null) {
            product.setCategory(request.getCategory());
        }

        Product saved = productRepository.save(product);
        return productMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product not found: " + id);
        }
        productRepository.deleteById(id);
    }

    @Override
    @Transactional
    public ProductResponse restock(Long id, RestockRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));

        Integer diffQuantity = request.amount();
        Integer quantityBefore = product.getQuantity();
        Integer quantityAfter = quantityBefore + diffQuantity;

        StockOperation newOperation = StockOperation.builder()
                .product(product)
                .quantityBefore(quantityBefore)
                .quantityAfter(quantityAfter)
                .amount(diffQuantity)
                .createdAt(OffsetDateTime.now())
                .operationType(OperationType.RESTOCK)
                .build();

        product.setQuantity(quantityAfter);
        Product savedProduct = productRepository.save(product);

        operationRepository.save(newOperation);

        return productMapper.toResponse(savedProduct);
    }

    @Override
    @Transactional
    public ProductResponse sell(Long id, SellRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));

        Integer diffQuantity = request.amount();
        Integer quantityBefore = product.getQuantity();
        Integer quantityAfter = quantityBefore - diffQuantity;
        product.setQuantity(quantityAfter);

        if (quantityAfter < 0) {
            throw new IncorrectSellQuantityException("Product quantity: %s less than sell quantity: %s.".formatted(quantityBefore, request.amount()));
        }

        StockOperation newOperation = StockOperation.builder()
                .product(product)
                .quantityBefore(quantityBefore)
                .quantityAfter(quantityAfter)
                .amount(diffQuantity)
                .createdAt(OffsetDateTime.now())
                .operationType(OperationType.SELL)
                .build();

        product.setQuantity(quantityAfter);
        Product savedProduct = productRepository.save(product);

        operationRepository.save(newOperation);

        return productMapper.toResponse(savedProduct);
    }

    @Override
    @Transactional
    public List<OperationResponse> history(Long productId, int size, int page) {
        if (!productRepository.existsById(productId)) {
            throw new ResourceNotFoundException("Product with id: " + productId + " doesnt exist");
        }

        Pageable pageable = PageRequest.of(page, size);

        Page<OperationResponse> result = operationRepository.findByProductIdOrderByCreatedAtDesc(productId, pageable)
                .map(operationMapper::toResponse);

        return result.getContent();
    }

}
