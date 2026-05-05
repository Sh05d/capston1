package org.example.capstone1.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Product {
    @NotEmpty(message = "Product ID can't be empty")
    private String id;
    @NotEmpty(message = "Name of product can't be empty")
    @Size(min = 4, message = "Name length should be more than 3 characters")
    private String name;
    @NotNull(message = "Price of product can't be empty")
    @Positive(message = "Price should be positive and more than zero")
    private double price;
    @NotEmpty(message = "Category ID can't be empty")
    private String categoryId;

}
