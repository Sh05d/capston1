package org.example.capstone1.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MerchantStock {
    @NotEmpty(message = "Merchant Stock ID can't be empty")
    private String id;
    @NotEmpty(message = "Product ID can't be empty")
    private String productId;
    @NotEmpty(message = "Merchant ID can't be empty")
    private String merchantId;
    @NotNull(message = "Stock can't be empty")
    @PositiveOrZero(message = "stock should be positive")
    private int stock;
}
