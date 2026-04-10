package ru.tbank.interview.vova.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateProductRequest {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "SKU is required")
    private String sku;

    @NotNull
    @Min(value = 0, message = "Quantity must be >= 0")
    private Integer quantity;

    @NotNull
    @DecimalMin(value = "0.01", message = "Price must be > 0")
    private BigDecimal price;

    @NotBlank(message = "Category is required")
    private String category;
}
