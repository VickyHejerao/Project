package com.eazybytes.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@Schema(name="Accounts", description="Schema to hold account details")
public class AccountsDTO {

    @Schema(description = "Customer's account number")
    @NotEmpty(message = "Mobile number cannot be empty or null")
    @Pattern(regexp = "^[0-9]{12}$", message = "Mobile number should be valid")
    private Long accountNumber;

    @Schema(description = "Customer's account type")
    @NotEmpty(message = "Account type cannot be empty or null")
    private String accountType;

    @Schema(description = "Customer's branch address")
    @NotEmpty(message = "Branch address cannot be empty or null")
    private String branchAddress;

}
