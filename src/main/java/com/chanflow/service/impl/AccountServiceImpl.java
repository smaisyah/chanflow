package com.chanflow.service.impl;

import com.chanflow.common.ApiResponse;
import com.chanflow.common.ResponseCode;
import com.chanflow.common.ResponseMessage;
import com.chanflow.exception.BusinessException;
import com.chanflow.model.dto.request.AccountRequest;
import com.chanflow.model.dto.response.AccountResponse;
import com.chanflow.model.entity.Account;
import com.chanflow.model.entity.User;
import com.chanflow.repository.AccountRepository;
import com.chanflow.repository.UserRepository;
import com.chanflow.service.AccountService;
import com.chanflow.service.SequenceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepository;
    private final UserRepository userRepository;
    private final SequenceService service;
    @Override
    public ApiResponse<AccountResponse> createAccount(
            String username,
            AccountRequest request) {

        // Cari user berdasarkan username dari JWT
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new BusinessException(
                        ResponseCode.USER_NOT_FOUND,
                        ResponseMessage.USER_NOT_FOUND));

        // Generate nomor rekening
        String accountNumber = service.generateAccountNumber();

        // Simpan rekening
        Account account = Account.builder()
                .accountNumber(accountNumber)
                .user(user)
                .accountType(request.getAccountType())
                .balance(BigDecimal.ZERO)
                .active(true)
                .build();

        account = accountRepository.save(account);

        // Mapping response
        AccountResponse response = AccountResponse.builder()
                .id(account.getId())
                .accountNumber(account.getAccountNumber())
                .accountType(account.getAccountType().name())
                .balance(account.getBalance())
                .active(account.getActive())
                .build();

        return ApiResponse.<AccountResponse>builder()
                .error(false)
                .errorNum(ResponseCode.ACCOUNT_CREATED)
                .message(ResponseMessage.ACCOUNT_CREATED)
                .data(response)
                .build();
    }
    @Override
    public ApiResponse<AccountResponse> getAccount(String accountNumber) {
        Account account = getAccountByNumber(accountNumber);

        AccountResponse response = AccountResponse.builder()
                .id((account.getId()))
                .accountNumber(account.getAccountNumber())
                .fullName(account.getUser().getFullName())
                .accountType(account.getAccountType().name())
                .balance(account.getBalance())
                .active(account.getActive())
                .build();

        return ApiResponse.<AccountResponse>builder()
                .error(false)
                .errorNum(ResponseCode.SUCCESS)
                .message(ResponseMessage.SUCCESS)
                .data(response)
                .build();
    }

    @Override
    public Account getAccountByNumber(String accountNumber) {
        return accountRepository
                .findByAccountNumber(accountNumber)
                .orElseThrow(() ->
                        new BusinessException(
                                ResponseCode.ACCOUNT_NOT_FOUND,
                                ResponseMessage.ACCOUNT_NOT_FOUND));
    }

    @Override
    public ApiResponse<BigDecimal> getBalance(String accountNumber) {
        Account account = getAccountByNumber(accountNumber);

        return ApiResponse.<BigDecimal>builder()
                .error(false)
                .errorNum(ResponseCode.SUCCESS)
                .message(ResponseMessage.SUCCESS)
                .data(account.getBalance())
                .build();
    }
}
