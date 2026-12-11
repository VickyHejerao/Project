package com.eazybytes.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(name="Customer", description="Schema to hold customer and accounts details")
public class CustomerDTO {

    @Schema(description = "Customer's name", example = "Rocky Balboa")
    @NotEmpty(message = "Name cannot be empty or null")
    @Size(min = 5, max=20, message = "Name should be between 5 and 20 characters")
    private String name;

    @Schema(description = "Customer's email", example = "rocky.balboa@example.com")
    @NotEmpty(message = "Email cannot be empty or null")
    @Email(message = "Email should be valid")
    private String email;

    @Schema(description = "Customer's mobile number", example = "1234567890")
    @NotEmpty(message = "Mobile number cannot be empty or null")
    @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number should be valid")
    private String mobileNumber;

    @Schema(description = "Customer's accounts details")
    private AccountsDTO accountsDTO;
}
