package com.chanflow.controller;

import com.chanflow.common.ApiResponse;
import com.chanflow.model.dto.request.DepositRequest;
import com.chanflow.model.dto.response.DepositResponse;
import com.chanflow.model.dto.response.TransactionHistoryResponse;
import com.chanflow.service.TransactionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Tag(name = "Transaction")
@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {
    private final TransactionService transactionService;
    @Operation(
            summary = "Deposit",
            description = "Deposit money into account")
    @PostMapping("/deposit")
    public ApiResponse<DepositResponse>deposit(@Valid @RequestBody DepositRequest request){
        return transactionService.deposit(request);
    }
    @Operation(
            summary = "Transaction History")
    @GetMapping("/history/{accountNumber}")
    public ApiResponse<Page<TransactionHistoryResponse>> history(
            @PathVariable String accountNumber,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size){

        return transactionService.history(accountNumber, page, size);
    }

}
