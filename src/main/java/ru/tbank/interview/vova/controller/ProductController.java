package ru.tbank.interview.vova.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.tbank.interview.vova.dto.*;
import ru.tbank.interview.vova.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ProductResponse> create(
            @Valid @RequestBody CreateProductRequest request) {
        ProductResponse response = productService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getById(id));
    }

    @GetMapping
    public ResponseEntity<Page<ProductResponse>> getAll(Pageable pageable) {
        return ResponseEntity.ok(productService.getAll(pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateProductRequest request) {
        return ResponseEntity.ok(productService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/restock")
    public ResponseEntity<ProductResponse> restock(
            @PathVariable Long id,
            @Valid @RequestBody RestockRequest request
    ) {
        ProductResponse response = productService.restock(id, request);
        return ResponseEntity.ok().body(response);
    }

    @PostMapping("/{id}/sell")
    public ResponseEntity<ProductResponse> sell(
            @PathVariable Long id,
            @Valid @RequestBody SellRequest request
    ) {
        ProductResponse response = productService.sell(id, request);
        return ResponseEntity.ok().body(response);
    }

    @GetMapping("/{id}/history")
    public ResponseEntity<List<OperationResponse>> history(
            @PathVariable Long id,
            @RequestParam int page,
            @RequestParam int size
    ) {
        List<OperationResponse> response = productService.history(id, size, page);
        return ResponseEntity.ok().body(response);
    }
}
