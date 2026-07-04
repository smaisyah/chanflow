package com.chanflow.service;

import com.chanflow.common.ApiResponse;
import com.chanflow.model.dto.request.AccountRequest;
import com.chanflow.model.dto.response.AccountResponse;
import com.chanflow.model.entity.Account;

import java.math.BigDecimal;

public interface AccountService {
    ApiResponse<AccountResponse> createAccount(String username, AccountRequest request);
    ApiResponse<AccountResponse> getAccount(String accountNumber);

    Account getAccountByNumber(String accountNumber);

    ApiResponse<BigDecimal> getBalance(String accountNumber);
}
