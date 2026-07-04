package com.chanflow.service.impl;

import com.chanflow.common.ApiResponse;
import com.chanflow.common.ResponseCode;
import com.chanflow.common.ResponseMessage;
import com.chanflow.exception.BusinessException;
import com.chanflow.model.dto.request.DepositRequest;
import com.chanflow.model.dto.response.DepositResponse;
import com.chanflow.model.dto.response.TransactionHistoryResponse;
import com.chanflow.model.entity.Account;
import com.chanflow.model.entity.Transaction;
import com.chanflow.model.enums.TransactionType;
import com.chanflow.repository.AccountRepository;
import com.chanflow.repository.TransactionRepository;
import com.chanflow.service.AccountService;
import com.chanflow.service.SequenceService;
import com.chanflow.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final AccountService accountService;
    private final SequenceService service;

    @Override
    public ApiResponse<DepositResponse> deposit(DepositRequest request) {

        Account account = accountService.getAccountByNumber(
                request.getAccountNumber()
        );

        BigDecimal beforeBalance = account.getBalance();

        account.setBalance(beforeBalance.add(request.getAmount()));

        accountRepository.save(account);

        Transaction transaction = Transaction.builder()
                .referenceNumber(service.generateReferenceNumber())
                .account(account)
                .transactionType(TransactionType.DEPOSIT)
                .amount(request.getAmount())
                .balanceBefore(beforeBalance)
                .balanceAfter(account.getBalance())
                .description("Deposit Balance")
                .build();

        transactionRepository.save(transaction);

        DepositResponse response = DepositResponse.builder()
                .accountNumber(account.getAccountNumber())
                .depositAmount(request.getAmount())
                .currentBalance(account.getBalance())
                .build();

        return ApiResponse.<DepositResponse>builder()
                .error(false)
                .errorNum(ResponseCode.SUCCESS)
                .message(ResponseMessage.DEPOSIT_SUCCESS)
                .data(response)
                .build();
    }

    @Override
    public ApiResponse<Page<TransactionHistoryResponse>> history(
            String accountNumber,
            int page,
            int size) {

        Pageable pageable = PageRequest.of(page, size);

        Page<TransactionHistoryResponse> responses =
                transactionRepository.findHistoryNative(accountNumber, pageable)
                        .map(tx -> TransactionHistoryResponse.builder()
                                .referenceNumber(tx.getReferenceNumber())
                                .transactionType(tx.getTransactionType())
                                .amount(tx.getAmount())
                                .balanceBefore(tx.getBalanceBefore())
                                .balanceAfter(tx.getBalanceAfter())
                                .description(tx.getDescription())
                                .transactionDate(tx.getTransactionDate())
                                .build());

        return ApiResponse.<Page<TransactionHistoryResponse>>builder()
                .error(false)
                .errorNum(ResponseCode.SUCCESS)
                .message(ResponseMessage.SUCCESS)
                .data(responses)
                .build();
    }
}