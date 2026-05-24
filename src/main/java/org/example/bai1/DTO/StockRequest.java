package org.example.bai1.DTO;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StockRequest {
    @NotBlank(message = "SKU không được để trống")
    private String sku;

    @Positive(message = "Số lượng phải lớn hơn 0")
    private Integer quantity;

    // Getters & Setters
}
