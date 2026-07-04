package com.chanflow.service;

import com.chanflow.common.ApiResponse;
import com.chanflow.model.dto.request.DepositRequest;
import com.chanflow.model.dto.response.DepositResponse;
import com.chanflow.model.dto.response.TransactionHistoryResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface TransactionService {
    ApiResponse<DepositResponse> deposit(DepositRequest request);
    ApiResponse<Page<TransactionHistoryResponse>> history(String accountNumber, int page, int size);
}
