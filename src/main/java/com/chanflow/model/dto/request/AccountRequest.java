package com.chanflow.model.dto.request;

import com.chanflow.model.enums.AccountType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AccountRequest {
    @NotNull(message = "Account type is required")
    private AccountType accountType;
}
