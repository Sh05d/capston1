package org.example.capstone1.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class User {
    @NotEmpty(message = "User ID can't be empty")
    private String id;
    @NotEmpty(message = "Username can't be empty")
    @Size(min = 6, message = "Username should be more than 5 characters")
    private String userName;
    @NotEmpty(message = "Password can't be empty")
    @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-zA-Z])(?=\\S+$).{7,}$", message = "Password must be more than 6 length long and have characters and digits")
    private String password;
    @NotEmpty(message = "Email can't be empty")
    @Email
    private String email;
    @NotEmpty(message = "Role can't be empty")
    @Pattern(regexp = "(?i)^(Admin|Customer)", message = "Role should be either Admin or customer")
    private String role;
    @NotNull(message = "Balance can't be empty")
    @PositiveOrZero(message = "Balance should be positive")
    private double balance;
}
