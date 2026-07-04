package com.chanflow.controller;

import com.chanflow.common.ApiResponse;
import com.chanflow.model.dto.request.AccountRequest;
import com.chanflow.model.dto.response.AccountResponse;
import com.chanflow.service.AccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
@Tag(name = "Account")
@RestController
@RequestMapping("api/v1/accounts")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService accountService;
    @Operation(
            summary = "Create Account",
            description = "Create bank account for authenticated user")
    @PostMapping
    public ApiResponse<AccountResponse> createAccount(@Valid @RequestBody AccountRequest request, Authentication authentication) {

        return accountService.createAccount(authentication.getName(), request);
    }
    @Operation(summary = "Get Account Detail")
    @GetMapping("/{accountNumber}")
    public ApiResponse<AccountResponse> getAccount(
            @PathVariable String accountNumber) {

        return accountService.getAccount(accountNumber);
    }
    @Operation(summary = "Get Account Balance")
    @GetMapping("/{accountNumber}/balance")
    public ApiResponse<BigDecimal> getBalance(
            @PathVariable String accountNumber) {

        return accountService.getBalance(accountNumber);
    }
}
