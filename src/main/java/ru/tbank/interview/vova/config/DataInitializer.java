package ru.tbank.interview.vova.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import ru.tbank.interview.vova.model.Product;
import ru.tbank.interview.vova.repository.ProductRepository;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final ProductRepository productRepository;

    @Override
    public void run(String... args) {
        if (productRepository.count() == 0) {
            log.info("Database is empty. Initializing with 10 sample products...");
            
            productRepository.save(Product.builder()
                    .name("iPhone 15")
                    .sku("PHONE-001")
                    .quantity(50)
                    .price(new BigDecimal("999.99"))
                    .category("electronics")
                    .build());

            productRepository.save(Product.builder()
                    .name("MacBook Pro 16")
                    .sku("LAPTOP-001")
                    .quantity(30)
                    .price(new BigDecimal("2499.99"))
                    .category("electronics")
                    .build());

            productRepository.save(Product.builder()
                    .name("Office Chair Ergonomic")
                    .sku("FURN-001")
                    .quantity(100)
                    .price(new BigDecimal("299.99"))
                    .category("furniture")
                    .build());

            productRepository.save(Product.builder()
                    .name("USB-C Cable 2m")
                    .sku("ACC-001")
                    .quantity(500)
                    .price(new BigDecimal("12.99"))
                    .category("accessories")
                    .build());

            productRepository.save(Product.builder()
                    .name("Standing Desk Pro")
                    .sku("FURN-002")
                    .quantity(25)
                    .price(new BigDecimal("599.99"))
                    .category("furniture")
                    .build());

            productRepository.save(Product.builder()
                    .name("Wireless Mouse")
                    .sku("ACC-002")
                    .quantity(200)
                    .price(new BigDecimal("49.99"))
                    .category("accessories")
                    .build());

            productRepository.save(Product.builder()
                    .name("Mechanical Keyboard")
                    .sku("ACC-003")
                    .quantity(150)
                    .price(new BigDecimal("129.99"))
                    .category("accessories")
                    .build());

            productRepository.save(Product.builder()
                    .name("Monitor 27 inch 4K")
                    .sku("MON-001")
                    .quantity(40)
                    .price(new BigDecimal("449.99"))
                    .category("electronics")
                    .build());

            productRepository.save(Product.builder()
                    .name("Desk Lamp LED")
                    .sku("LIGHT-001")
                    .quantity(80)
                    .price(new BigDecimal("39.99"))
                    .category("furniture")
                    .build());

            productRepository.save(Product.builder()
                    .name("Webcam HD 1080p")
                    .sku("CAM-001")
                    .quantity(60)
                    .price(new BigDecimal("79.99"))
                    .category("electronics")
                    .build());

            log.info("Successfully initialized 10 sample products.");
        }
    }
}
