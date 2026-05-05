package org.example.capstone1.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Merchant {
    @NotEmpty(message = "Merchant ID can't be empty")
    private String id;
    @NotEmpty(message = "Merchant name can't be empty")
    @Size(min = 4, message = "Name length should be more than 3 characters")
    private String name;
}
