package ru.tbank.interview.vova.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.tbank.interview.vova.dto.CreateProductRequest;
import ru.tbank.interview.vova.dto.ProductResponse;
import ru.tbank.interview.vova.exception.ResourceNotFoundException;
import ru.tbank.interview.vova.mapper.ProductMapper;
import ru.tbank.interview.vova.model.Product;
import ru.tbank.interview.vova.repository.ProductRepository;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

  @Mock
  private ProductRepository productRepository;

  @Mock
  private ProductMapper productMapper;

  @InjectMocks
  private ProductServiceImpl productService;

  @Test
  void shouldThrowWhenProductNotFound() {
    when(productRepository.findById(999L)).thenReturn(Optional.empty());

    assertThrows(ResourceNotFoundException.class,
        () -> productService.getById(999L));
  }

  @Test
  void shouldReturnProduct() {
    Product product = new Product();
    product.setId(1L);
    product.setName("Test Product");
    product.setSku("TEST-001");
    product.setQuantity(10);
    product.setPrice(BigDecimal.TEN);
    product.setCategory("test");

    ProductResponse response = ProductResponse.builder()
        .id(1L)
        .name("Test Product")
        .sku("TEST-001")
        .quantity(10)
        .price(BigDecimal.TEN)
        .category("test")
        .build();

    when(productRepository.findById(1L)).thenReturn(Optional.of(product));
    when(productMapper.toResponse(product)).thenReturn(response);

    ProductResponse result = productService.getById(1L);
    assertEquals("Test Product", result.getName());
    assertEquals(Long.valueOf(1L), result.getId());
  }

  @Test
  void shouldCreateProduct() {
    CreateProductRequest request = new CreateProductRequest();
    request.setName("New Product");
    request.setSku("NEW-001");
    request.setQuantity(50);
    request.setPrice(new BigDecimal("29.99"));
    request.setCategory("test");

    Product product = new Product();
    product.setId(100L);
    product.setName("New Product");

    ProductResponse response = ProductResponse.builder()
        .id(100L)
        .name("New Product")
        .build();

    when(productMapper.toEntity(request)).thenReturn(product);
    when(productRepository.save(product)).thenReturn(product);
    when(productMapper.toResponse(product)).thenReturn(response);

    ProductResponse result = productService.create(request);

    assertNotNull(result);
    assertEquals(Long.valueOf(100L), result.getId());
    verify(productRepository).save(product);
  }

  @Test
  void shouldDeleteProduct() {
    Long productId = 1L;
    when(productRepository.existsById(productId)).thenReturn(true);

    productService.delete(productId);

    verify(productRepository).deleteById(productId);
  }

  @Test
  void shouldThrowWhenDeleteUnknownProduct() {
    Long productId = 999L;
    when(productRepository.existsById(productId)).thenReturn(false);

    assertThrows(ResourceNotFoundException.class,
        () -> productService.delete(productId));
  }
}
