package com.chanflow.controller;

import com.chanflow.common.ApiResponse;
import com.chanflow.model.dto.request.TransferRequest;
import com.chanflow.model.dto.response.TransferResponse;
import com.chanflow.service.TransferService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@Tag(name = "Transaction")
@RestController
@RequestMapping("/api/v1/transfers")
@RequiredArgsConstructor
public class TransferController {
    private final TransferService transferService;
    @Operation(
            summary = "Transfer",
            description = "Transfer money between accounts")
    @PostMapping
    public ApiResponse<TransferResponse> transfer(@Valid @RequestBody TransferRequest request, Authentication authentication) {
        return transferService.transfer(
                authentication.getName(),
                request);
    }

}
